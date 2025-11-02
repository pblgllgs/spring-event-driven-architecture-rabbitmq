package com.pblgllgs.emailservice.controller;

import com.pblgllgs.emailservice.dto.EmailDto;
import com.pblgllgs.emailservice.service.EmailSender;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class EmailSenderController {

    private final EmailSender emailSender;

    @PostMapping("/send")
    public String sendEmail(
            @RequestParam(value = "file", required = false) MultipartFile[] file,
            @RequestBody EmailDto emailDto
    ) throws MessagingException, IOException {
        if (file == null){
            return emailSender.sendEmail(emailDto);
        }
        return emailSender.sendEmail(file,emailDto);
    }
}
