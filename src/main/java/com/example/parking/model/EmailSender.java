package com.example.parking.model;

import com.example.parking.dao.AdminDAO;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class EmailSender {

    private static final String senderEmail = "yassermoudrik065@gmail.com"; // change this
    private static final String appPassword = "zdsw qokp tnea yzvk"; // use an App Password

    private static Session createEmailSession() {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        return Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, appPassword);
            }
        });
    }

    // Send code with more flexibility
    public static boolean sendVerificationCode(String recipientEmail, String code) {
        try {
            Session session = createEmailSession();
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(senderEmail));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(recipientEmail));
            message.setSubject("Parking System - Password Reset Verification");
            message.setText("Hello,\n\nYour password reset verification code is: " + code + "\n\nDo not share this code with anyone.\n\nBest regards,\nParking Management System");

            Transport.send(message);
            return true;
        } catch (MessagingException e) {
            e.printStackTrace(); // Log the error or notify admin
            return false;
        }
    }

    // Password update method - connects with DAO
    public static boolean updatePassword(String email, String newPassword) {
        AdminDAO dao = new AdminDAO();
        return dao.updateAdminPassword(email, newPassword); // You must implement this in AdminDAO
    }
}
