package com.research.assistant_extension;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.ObjectMapper;

import java.lang.ref.PhantomReference;
import java.util.Map;

@Service
public class ResearchService {
    @Value("${gemini.api.url}")
    private String geminiApiUrl;

    @Value("${gemini.api.key}")
    private String geminiApiKey;

    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    public ResearchService(WebClient.Builder webCLientBuilder,ObjectMapper objectMapper) {
        this.webClient = webCLientBuilder.build();
        this.objectMapper = objectMapper;
    }

    public String processContent(ResearchRequest request) {

        //1. build the prompt
       String prompt = buildPrompt(request);
        //2. Query the AI Model API
        Map<String,Object> requestBody = Map.of(
                "contents", new Object[]{
                        Map.of("parts", new Object[]{
                                Map.of("text",prompt)
                        })
                }
        );

String response = webClient.post()
        .uri(geminiApiUrl + geminiApiKey)
        .bodyValue(requestBody)
        .retrieve()
        .bodyToMono(String.class)
        .block();

        //3. parse the response and return it
        return extractTextFromResponse(response);

    }

    private String extractTextFromResponse(String response) {
        try{
GeminiResponse geminiResponse = objectMapper.readValue(response, GeminiResponse.class);
if(geminiResponse.getCandidates() != null && !geminiResponse.getCandidates().isEmpty()){
    GeminiResponse.Candidate firstCandidate = geminiResponse.getCandidates().getFirst();
    if(firstCandidate.getContent() != null &&
    firstCandidate.getContent().getParts() != null
    && !firstCandidate.getContent().getParts().isEmpty()){
        return firstCandidate.getContent().getParts().getFirst().getText();
    }
}
return "No content found in the response";
        } catch (Exception e){
            return "Error Parsing : " + e.getMessage();
        }
    }

    private String buildPrompt(ResearchRequest request){
        StringBuilder prompt = new StringBuilder();
        //global instruction
        prompt.append("System: Act as a concise research assistant. ")
                .append("IMPORTANT: Do not use bold text (**) or any markdown headers. ")
                .append("Return plain text only.\n\n");

        switch (request.getOperation()) {
            case "summarize":
                prompt.append("Task: Briefly summarize the text below.\n")
                        .append("Constraints: Max 5 sentences. No fluff.\n")
                        .append("Format: Use simple bullet points (-) for key points.\n\n");
                break;
            case "suggest":
                prompt.append("Task: Suggest 3 related research topics.\n")
                        .append("Format: Single line per suggestion: Topic - Rationale.\n\n");
                break;
            case "critique":
                prompt.append("Task: Identify 2 major logical gaps or biases in this text.\n")
                        .append("Constraints: Be extremely brief.\n\n");
                break;
            default:
throw new IllegalArgumentException("Unknown operation: " + request.getOperation());
        }
        prompt.append(request.getContent());
        return prompt.toString();
    }
}
