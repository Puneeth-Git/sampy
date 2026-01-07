package com.hotel.hotelbooking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hotel.hotelbooking.dto.CardRequestDTO;
import com.hotel.hotelbooking.entity.PaymentCard;
import com.hotel.hotelbooking.service.PaymentCardService;

@RestController
@RequestMapping("/api/cards")
public class PaymentCardController {

    @Autowired
    private PaymentCardService paymentCardService;

    @PostMapping("/save")
    public PaymentCard saveCard(@RequestBody CardRequestDTO dto) {
        return paymentCardService.saveCard(dto);
    }
}
