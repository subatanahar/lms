package bd.edu.seu.lms.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class MailService {
    private final JavaMailSender mailSender;

    public MailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendPasswordToMember(String toEmail, String memberName, String password) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Member Portal Password");
        message.setText("Dear " + memberName + ",\n\n"
                + "We are excited to have you with us. Below are your login credentials:\n\n"
                + "Password: " + password + "\n\n"
                + "If you have any questions or need assistance, feel free to contact us.\n\n"
                + "Best regards,\n");

        mailSender.send(message);
    }
}
