package com.firstSprintApplication.First.Spring.Application.controllers;

import com.firstSprintApplication.First.Spring.Application.services.KafkaProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/kafka")
public class KafkaController {
    @Autowired
    private KafkaProducerService kafkaProducerService;
    @GetMapping("/sendEmail")
    public Map<String,String> sendEmail(String message) {
        kafkaProducerService.sendEmailMessage(message);
        Map<String,String> res = new HashMap<>();
        res.put("status","SUCCESS");
        res.put("message",message);
        return res;
    }

    @GetMapping("/sendSMS")
    public Map<String,String> sendSMS(String message) {
        kafkaProducerService.sendSMSMessage(message);
        Map<String,String> res = new HashMap<>();
        res.put("status","SUCCESS");
        res.put("message",message);
        return res;
    }
}
