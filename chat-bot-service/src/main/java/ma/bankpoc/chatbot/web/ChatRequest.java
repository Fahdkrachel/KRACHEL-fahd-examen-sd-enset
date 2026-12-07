package ma.bankpoc.chatbot.web;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Message à adresser à l'assistant bancaire")
public class ChatRequest {
    @Schema(description = "Question de l'utilisateur", example = "Quels sont mes virements en attente ?", requiredMode = Schema.RequiredMode.REQUIRED)
    private String message;

    public ChatRequest() { }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
