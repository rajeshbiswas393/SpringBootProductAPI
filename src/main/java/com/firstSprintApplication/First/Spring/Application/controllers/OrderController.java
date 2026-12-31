package com.firstSprintApplication.First.Spring.Application.controllers;


import com.firstSprintApplication.First.Spring.Application.dtos.OrderRequest;
import com.firstSprintApplication.First.Spring.Application.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    OrderService orderService;

    @PostMapping("/process")
    public Map<String,Object> sendEmail(@RequestBody OrderRequest orderRequest) {
        orderService.processing(orderRequest);
        Map<String,Object> res = new HashMap<>();
        res.put("status","SUCCESS");
        res.put("order",orderRequest);
        return res;
    }


}
