package com.example.booksmanagementapp.event;

import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class Listener {

    private final SimpMessagingTemplate msgTmplt;

    public Listener(SimpMessagingTemplate msgTmplt) {
        this.msgTmplt = msgTmplt;
    }

    @EventListener
    public void handleEvent(BookAvailableEvent event) {
        System.out.println("EVENT RECEIVED: " + event.getBookName());

        msgTmplt.convertAndSend("/topic/book-available", event);

    }

}
