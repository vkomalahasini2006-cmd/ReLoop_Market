
package com.reloop.service;
import java.security.MessageDigest;
import java.util.List;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.HexFormat;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.reloop.entity.EmailOtp;
import com.reloop.repository.EmailOtpRepository;

@Service
public class EmailOtpService {

    private final EmailOtpRepository emailOtpRepository;
    private final JavaMailSender mailSender;
    private final SecureRandom secureRandom = new SecureRandom();

    @Value("${app.otp.secret}")
    private String otpSecret;

    @Value("${app.otp.expiration-minutes:5}")
    private int expirationMinutes;

    @Value("${app.otp.max-attempts:5}")
    private int maxAttempts;

    @Value("${spring.mail.username}")
    private String senderEmail;

    public EmailOtpService(
            EmailOtpRepository emailOtpRepository,
            JavaMailSender mailSender) {
        this.emailOtpRepository = emailOtpRepository;
        this.mailSender = mailSender;
    }

    @Transactional
    public void generateAndSendOtp(String email) {

        // Invalidate previous unused OTPs for this email.
        var previousOtps =
                emailOtpRepository.findByEmailAndIsUsedFalse(email);

        for (EmailOtp previousOtp : previousOtps) {
            previousOtp.setIsUsed(true);
        }

        emailOtpRepository.saveAll(previousOtps);

        // Generate a secure six-digit OTP.
        String otp = String.valueOf(
                100000 + secureRandom.nextInt(900000)
        );

        // Store only the HMAC hash.
        EmailOtp emailOtp = new EmailOtp();
        emailOtp.setEmail(email);
        emailOtp.setOtpHash(hashOtp(otp));
        emailOtp.setExpiresAt(
                LocalDateTime.now().plusMinutes(expirationMinutes)
        );
        emailOtp.setAttempts(0);
        emailOtp.setIsUsed(false);

        emailOtpRepository.save(emailOtp);

        // Send OTP to the user's email.
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(senderEmail);
        message.setTo(email);
        message.setSubject("Your ReLoop Market Login OTP");
        message.setText(
                "Your ReLoop Market verification code is: " + otp
                + "\n\nThis code expires in " + expirationMinutes
                + " minutes."
                + "\nDo not share this code with anyone."
        );

        mailSender.send(message);
    }
    @Transactional
    public boolean verifyOtp(String email, String submittedOtp) {

        List<EmailOtp> otps =
                emailOtpRepository.findActiveOtpsForUpdate(email);

        if (otps.isEmpty()) {
            return false;
        }

        // Only the newest active OTP is valid.
        EmailOtp otpRecord = otps.get(0);

        // Invalidate older active OTPs.
        for (int i = 1; i < otps.size(); i++) {
            otps.get(i).setIsUsed(true);
        }

        if (otpRecord.getExpiresAt().isBefore(LocalDateTime.now())) {
            otpRecord.setIsUsed(true);
            emailOtpRepository.saveAll(otps);
            return false;
        }

        if (otpRecord.getAttempts() >= maxAttempts) {
            otpRecord.setIsUsed(true);
            emailOtpRepository.saveAll(otps);
            return false;
        }

        String submittedHash = hashOtp(submittedOtp);

        boolean matches = MessageDigest.isEqual(
                otpRecord.getOtpHash().getBytes(StandardCharsets.UTF_8),
                submittedHash.getBytes(StandardCharsets.UTF_8)
        );

        if (!matches) {
            otpRecord.setAttempts(otpRecord.getAttempts() + 1);

            if (otpRecord.getAttempts() >= maxAttempts) {
                otpRecord.setIsUsed(true);
            }

            emailOtpRepository.saveAll(otps);
            return false;
        }

        // Successful OTP: invalidate it permanently.
        otpRecord.setIsUsed(true);
        emailOtpRepository.saveAll(otps);

        return true;
    }
    private String hashOtp(String otp) {

        try {
            byte[] keyBytes =
                    Base64.getDecoder().decode(otpSecret);

            SecretKeySpec key = new SecretKeySpec(
                    keyBytes, "HmacSHA256"
            );

            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(key);

            byte[] hash = mac.doFinal(
                    otp.getBytes(StandardCharsets.UTF_8)
            );

            return HexFormat.of().formatHex(hash);

        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Could not securely hash OTP", exception
            );
        }
    }
}
