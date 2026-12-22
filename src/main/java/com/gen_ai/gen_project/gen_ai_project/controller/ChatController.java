package com.gen_ai.gen_project.gen_ai_project.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class ChatController {

    private ChatClient openAiChatClient;

    public ChatController(ChatClient openAiChatClient){
        this.openAiChatClient = openAiChatClient;
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value = "q", required = true)String q){
         var resultResponce =  this.openAiChatClient
                 .prompt(q)
                 .call()
                 .content();
        return ResponseEntity.ok(resultResponce);
    }
}

