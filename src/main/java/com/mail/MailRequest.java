package com.mail;

public record MailRequest(String to, String subject, String body) {}
