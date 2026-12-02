package com.sravanth.service.impl;

import org.springframework.stereotype.Service;

import com.sravanth.dto.MailDTO;
import com.sravanth.producers.MailProducer;
import com.sravanth.service.MailService;

import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
@Service
public class MailServiceImpl implements MailService {

	private final MailProducer mailProducer;

	@Override
	public String sendEmail(MailDTO mailDTO) {
		return mailProducer.publishEvent(mailDTO);
	}

}
