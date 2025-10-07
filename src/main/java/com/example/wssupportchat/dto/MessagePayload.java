package com.example.wssupportchat.dto;

public class MessagePayload {
    private Long ticketId;
    private String from;
    private String content;

    public MessagePayload() { }

    public MessagePayload(Long ticketId, String from, String content) {
        this.ticketId = ticketId;
        this.from = from;
        this.content = content;
    }

    public Long getTicketId() { return ticketId; }
    public void setTicketId(Long ticketId) { this.ticketId = ticketId; }

    public String getFrom() { return from; }
    public void setFrom(String from) { this.from = from; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
