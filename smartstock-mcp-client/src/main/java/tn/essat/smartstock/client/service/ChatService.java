package tn.essat.smartstock.client.service;

import java.util.List;
import io.modelcontextprotocol.client.McpSyncClient;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(
            ChatClient.Builder chatClientBuilder,
            List<McpSyncClient> mcpSyncClients) {

        MessageWindowChatMemory chatMemory = MessageWindowChatMemory.builder()
                .maxMessages(20)
                .build();

        SyncMcpToolCallbackProvider toolCallbackProvider = SyncMcpToolCallbackProvider.builder()
                .mcpClients(mcpSyncClients)
                .build();

        var callbacks = toolCallbackProvider.getToolCallbacks();
        System.out.println("MCP tools registered: " + callbacks.length);
        for (var cb : callbacks) {
            System.out.println(" - " + cb.getToolDefinition().name());
        }

        this.chatClient = chatClientBuilder
                .defaultSystem("""
                        Tu es l'assistant SmartStock pour la gestion de stock distribuée.
                        Réponds en français de manière concise et factuelle.
                        Utilise OBLIGATOIREMENT les outils MCP disponibles pour toute donnée de stock.
                        N'invente JAMAIS de produits, références, quantités, tableaux fictifs ou ellipses ('...').
                        Si un outil ne retourne aucun résultat ou échoue, indique-le clairement.
                        """)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .defaultToolCallbacks(toolCallbackProvider)
                .build();
    }

    public String ask(String conversationId, String message) {
        String effectiveId = (conversationId == null || conversationId.isBlank())
                ? "default"
                : conversationId.trim();

        return chatClient.prompt()
                .user(message)
                .advisors(a -> a.param("chat_memory_conversation_id", effectiveId))
                .call()
                .content();
    }
}