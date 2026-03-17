package com.mail;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mail")
public class MailController {

    private final MailService mailService;

    public MailController(MailService mailService) {
        this.mailService = mailService;
    }

    @PostMapping("/send")
    public ResponseEntity<String> send(@RequestBody MailRequest request) {
        mailService.send(request);
        return ResponseEntity.ok("Email enviado para " + request.to());
    }
}
