package com.firstSprintApplication.First.Spring.Application.controllers;

import com.firstSprintApplication.First.Spring.Application.dtos.OrderRequest;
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
    public Map<String,Object> sendEmail(OrderRequest orderRequest) {
        kafkaProducerService.sendEmailMessage(orderRequest);
        Map<String,Object> res = new HashMap<>();
        res.put("status","SUCCESS");
        res.put("message",orderRequest);
        return res;
    }

    @GetMapping("/sendSMS")
    public Map<String,Object> sendSMS(OrderRequest orderRequest) {
        kafkaProducerService.sendSMSMessage(orderRequest);
        Map<String,Object> res = new HashMap<>();
        res.put("status","SUCCESS");
        res.put("message",orderRequest);
        return res;
    }
}
