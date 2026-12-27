package tn.essat.smartstock.client.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.essat.smartstock.client.service.ChatService;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    public record ChatRequest(
            String message,
            String conversationId
    ) {}

    public record ChatResponse(
            String conversationId,
            String reply
    ) {}

    @PostMapping
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) {
        if (request == null || request.message() == null || request.message().isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        String effectiveId = (request.conversationId() == null || request.conversationId().isBlank())
                ? "default"
                : request.conversationId().trim();

        String reply = chatService.ask(effectiveId, request.message());
        return ResponseEntity.ok(new ChatResponse(effectiveId, reply));
    }
}