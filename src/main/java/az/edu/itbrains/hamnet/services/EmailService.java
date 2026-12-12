package az.edu.itbrains.hamnet.services;

import az.edu.itbrains.hamnet.dtos.email.OrderEmailItemDto;

import java.math.BigDecimal;
import java.util.List;

public interface EmailService {

    boolean getConfirmationEmail(String token, String email);

    boolean sendOrderConfirmationEmail(String toEmail, String customerName, List<OrderEmailItemDto> items, BigDecimal totalAmount);

}
