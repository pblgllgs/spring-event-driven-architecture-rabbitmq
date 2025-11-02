package com.pblgllgs.emailservice.service;

import com.pblgllgs.emailservice.dto.EmailDto;
import jakarta.mail.MessagingException;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface EmailSender {
    String sendEmail(MultipartFile[] file,EmailDto emailDto) throws MessagingException, IOException;
    String sendEmail(EmailDto emailDto) throws MessagingException;
}
