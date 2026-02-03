package com.example.AiBackendDemo.service;

import com.example.AiBackendDemo.domain.PromptBuilder;
import com.example.AiBackendDemo.util.Prompt;
import com.example.AiBackendDemo.util.Template;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class CalorieService {

    ChatLanguageModel chatLanguageModel;
    private final EmbeddingStore<TextSegment> store = new InMemoryEmbeddingStore<>();
    EmbeddingModel embeddingModel;

    @Autowired
    public CalorieService(@Qualifier("gpt-4.1-mini") ChatLanguageModel chatLanguageModel,
                          @Qualifier("forRAG") EmbeddingModel embeddingModel){
        this.embeddingModel = embeddingModel;
        this.chatLanguageModel = chatLanguageModel;
    }

    public String countCalories(String text){
        var prompt = new PromptBuilder(Prompt.COUNT_CALORIES_PROMPT, text, Template.RESPONSE_TEMPLATE);
        System.out.println(prompt.toString());
        return chatLanguageModel.generate(prompt.toString());
    }
}
