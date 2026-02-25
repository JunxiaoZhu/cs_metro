package com.scaffold.springbootscaffold.websocket;

import lombok.Data;

@Data
public class WebSocketMessage {
    private String from;
    private String to;
    private String content;
    private Long timestamp;
} 