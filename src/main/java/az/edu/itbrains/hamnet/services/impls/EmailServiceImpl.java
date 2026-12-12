package az.edu.itbrains.hamnet.services.impls;

import az.edu.itbrains.hamnet.dtos.email.OrderEmailItemDto;
import az.edu.itbrains.hamnet.services.EmailService;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;

import org.thymeleaf.context.Context;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    @Override
    public boolean getConfirmationEmail(String token, String email) {
        try {
            Context context = new Context();
            String confirmationLink = "http://localhost:8080/auth/confirm?token=" + token;
            context.setVariable("confirmationLink", confirmationLink);

            String htmlContent = templateEngine.process("email", context);

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setTo(email);
            helper.setFrom("asimanrustemov33@gmail.com");
            helper.setSubject("Hamnet - Qeydiyyatınızı Təsdiqləyin");
            helper.setText(htmlContent, true);
            mailSender.send(message);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean sendOrderConfirmationEmail(String toEmail, String customerName, List<OrderEmailItemDto> items, BigDecimal totalAmount) {
        try {
            Context context = new Context();
            context.setVariable("name", customerName);
            context.setVariable("items", items);
            context.setVariable("totalAmount", totalAmount);

            String htmlContent = templateEngine.process("order-confirmation-email", context);

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setTo(toEmail);
            helper.setFrom("asimanrustemov33@gmail.com");
            helper.setSubject("HAMNET - Sifarişiniz təsdiqləndi");
            helper.setText(htmlContent, true);
            mailSender.send(message);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}