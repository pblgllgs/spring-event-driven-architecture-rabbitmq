package com.pblgllgs.emailservice.service.impl;

import com.pblgllgs.emailservice.consumer.OrderConsumer;
import com.pblgllgs.emailservice.dto.EmailDto;
import com.pblgllgs.emailservice.service.EmailSender;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Objects;


@Service
@RequiredArgsConstructor
public class EmailSenderImpl implements EmailSender {

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderConsumer.class);

    private final JavaMailSender javaMailSender;
    @Value("${spring.mail.username}")
    private String from;

    @Override
    public String sendEmail(MultipartFile[] file, EmailDto emailDto) throws MessagingException, IOException {
        try {
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
            mimeMessageHelper.setFrom(from);
            mimeMessageHelper.setTo(emailDto.getTo());
            mimeMessageHelper.setCc(emailDto.getCc());
            mimeMessageHelper.setSubject(emailDto.getSubject());
            mimeMessageHelper.setText(emailDto.getText());
            javaMailSender.send(mimeMessage);
            for (MultipartFile multipartFile : file) {
                mimeMessageHelper.addAttachment(
                        Objects.requireNonNull(multipartFile.getOriginalFilename()),
                        new ByteArrayResource(multipartFile.getBytes()));
            }
            return "Email sent";
        } catch (Exception ex) {
            LOGGER.info(String.valueOf(ex));
            throw new RuntimeException(ex);
        }
    }

    @Override
    public String sendEmail(EmailDto emailDto) throws MessagingException {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
        mimeMessageHelper.setFrom(from);
        mimeMessageHelper.setTo(emailDto.getTo());
        mimeMessageHelper.setCc(emailDto.getCc());
        mimeMessageHelper.setSubject(emailDto.getSubject());
        mimeMessageHelper.setText(emailDto.getText());
        javaMailSender.send(mimeMessage);
        return "Email sent";
    }
}
