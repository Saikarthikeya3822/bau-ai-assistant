package com.baubot.bau.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AiChatController {

    private final ChatClient chatClient;

    public AiChatController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @PostMapping("/chat")
    public ResponseEntity<AiChatResponse> chat(@RequestBody AiChatRequest request) {
        String userMessage = request.getMessage();

        String aiResponse = chatClient.prompt()
                .user(userMessage)
                .call()
                .content();

        return ResponseEntity.ok(new AiChatResponse(aiResponse));
    }

    @PostMapping("/analyze")
    public ResponseEntity<BauAnalysisResponse> analyze(
            @RequestBody AiChatRequest request) {

        String systemPrompt = """
        You are an expert BAU system analyst and troubleshooter.

        Analyze the user's BAU issue.

        Provide:
        1. A concise summary of the issue.
        2. The most likely possible cause.
        3. Recommended checks.
        4. Suggested SQL queries when SQL would help diagnose the issue.
        5. The recommended immediate next action.

        Important:
        - Do not invent database table names or column names.
        - If the available information is insufficient to write a safe SQL query,
          explain what information is required instead.
        - Suggested SQL is for diagnostic purposes only.
        - Do not execute any SQL.
        """;

        BauAnalysisResponse analysis = chatClient.prompt()
                .system(systemPrompt)
                .user(request.getMessage())
                .call()
                .entity(BauAnalysisResponse.class);

        return ResponseEntity.ok(analysis);
    }

}
