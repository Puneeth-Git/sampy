package com.hotel.hotelbooking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hotel.hotelbooking.dto.CardRequestDTO;
import com.hotel.hotelbooking.entity.PaymentCard;
import com.hotel.hotelbooking.repository.PaymentCardRepository;
import com.hotel.hotelbooking.util.EncryptionUtil;

@Service
public class PaymentCardService {

    @Autowired
    private PaymentCardRepository paymentCardRepository;

    public PaymentCard saveCard(CardRequestDTO dto) {

        PaymentCard card = new PaymentCard();

        card.setUserName(dto.getUserName());

        // Encrypt card number
        card.setEncryptedCardNumber(
                EncryptionUtil.encrypt(dto.getCardNumber())
        );

        // Store only last 4 digits
        card.setLastFourDigits(
                dto.getCardNumber()
                   .substring(dto.getCardNumber().length() - 4)
        );

        card.setExpiryMonth(dto.getExpiryMonth());
        card.setExpiryYear(dto.getExpiryYear());

        return paymentCardRepository.save(card);
    }
}
