package de.fhms.sweng.contactlist.inbound.externalApi.Consumer;

import java.util.function.Consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import de.fhms.sweng.contactlist.inbound.externalApi.Consumer.MessageCounterEventDTO;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.ChatApi.CounterService;

@Component
public class EventConsumerCounter {

    @Autowired
    private CounterService counterservice;

    private final Logger LOG = LoggerFactory.getLogger(getClass());

    public void accept(MessageCounterEventDTO event) {
        counterservice.process(event);
    }
    

}