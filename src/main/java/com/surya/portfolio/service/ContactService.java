package com.surya.portfolio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.surya.portfolio.dto.MessageRequest;
import com.surya.portfolio.model.Message;
import com.surya.portfolio.repository.MessageRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ContactService {

    private final MessageRepository messageRepository;
    
    @Autowired(required = false)  // Make email sender optional
    private JavaMailSender mailSender;

    @Value("${spring.mail.username:default@example.com}")  // Provide default value
    private String toEmail;

    public Message saveAndSend(MessageRequest req) {
        // Save to PostgreSQL (this will always work)
        Message msg = new Message();
        msg.setName(req.getName());
        msg.setEmail(req.getEmail());
        msg.setMessage(req.getMessage());
        Message savedMessage = messageRepository.save(msg);

        // Try to send email, but don't fail if it doesn't work
        try {
            if (mailSender != null) {
                sendEmail(req);
                System.out.println("✅ Email sent successfully to: " + toEmail);
            } else {
                System.out.println("⚠️ Email sender not configured - message saved to DB only");
            }
        } catch (Exception e) {
            System.err.println("❌ Email sending failed: " + e.getMessage());
            System.out.println("✅ But message was still saved to database!");
            // Don't throw exception - contact is already saved
        }
        
        return savedMessage;
    }
    
    private void sendEmail(MessageRequest req) {
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(toEmail);
        mail.setSubject("Portfolio contact from " + req.getName());
        mail.setText(
            "From: " + req.getName() + "\n" +
            "Email: " + req.getEmail() + "\n\n" +
            req.getMessage()
        );
        mailSender.send(mail);
    }
}