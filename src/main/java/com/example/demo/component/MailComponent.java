package com.example.demo.component;

import java.io.IOException;
import java.util.HashMap;
import java.util.Properties;
import java.util.Random;
import java.util.Scanner;

import javax.annotation.PostConstruct;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

@Component
public class MailComponent {

    private final String host = "smtp.naver.com";
    private final int port = 465;

    @Value("${mail.id}")
    private String serverID;
    
    @Value("${mail.pw}")
    private String serverPW;

    private Properties props;

    @Value("classpath:mailForm.html") 
    private Resource mailForm;

    @Value("classpath:newPw.html") 
    private Resource newPw;

    public MailComponent() throws IOException {
        props = new Properties();
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", port);
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.ssl.enable", "true");
        props.put("mail.smtp.ssl.trust", host);
    }
    
    @PostConstruct
    public void checkMailConfig() {
        System.out.println("✅ 메일 ID: " + serverID);
        System.out.println("✅ 메일 PW: " + serverPW);
    }


    public int sendMimeMessage(HashMap<String, String> param) {
    	System.out.println(">> [DEBUG] sendMimeMessage called");
        Session mailSession = Session.getDefaultInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                System.out.println(">> serverID: " + serverID);
                System.out.println(">> serverPW: " + serverPW);
                return new PasswordAuthentication(serverID, serverPW);
            }
        });

        mailSession.setDebug(true);

        try {
            Message message = new MimeMessage(mailSession);
            String tag = "";
            System.out.println(">> [DEBUG] try block entered");
            Scanner sc = new Scanner(mailForm.getFile());
            while (sc.hasNextLine()) {
                tag += sc.nextLine();
            }
            sc.close();
            message.setFrom(new InternetAddress(serverID));
            System.out.println("MailComponent serverID : " + serverID);
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(param.get("receiver")));
            message.setSubject(param.get("subject"));
            message.setContent(String.format(tag, param.get("content")), "text/html; charset=utf-8");
            Transport.send(message);
            return 1;
        } catch (MessagingException | IOException e) {
        	System.out.println(">> [ERROR] Exception occurred in sendMimeMessage");
            e.printStackTrace();
            return 0;
        }
    }
    
	 // MailComponent.java 안에 추가
	    public String createVerificationCode(int length) {
	        Random random = new Random();
	        StringBuilder sb = new StringBuilder();
	        for (int i = 0; i < length; i++) {
	            sb.append(random.nextInt(10)); // 0 ~ 9
	        }
	        return sb.toString();
	    }

    public int sendPwMessage(HashMap<String, String> param) {
        Session mailSession = Session.getDefaultInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(serverID, serverPW);
            }
        });

        mailSession.setDebug(true);

        try {
            Message message = new MimeMessage(mailSession);
            String tag = "";

            Scanner sc = new Scanner(newPw.getFile());
            while (sc.hasNextLine()) {
                tag += sc.nextLine();
            }
            sc.close();

            message.setFrom(new InternetAddress(serverID));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(param.get("email")));
            message.setSubject(param.get("subject"));
            message.setContent(String.format(tag, param.get("userpw")), "text/html; charset=utf-8");

            Transport.send(message);
            return 1;

        } catch (MessagingException | IOException e) {
            e.printStackTrace();
            return 0;
        }
    }
}
