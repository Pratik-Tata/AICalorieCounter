package com.example.AiBackendDemo.service;

import com.example.AiBackendDemo.util.Template;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.store.embedding.EmbeddingMatch;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class AiSummaryService {

    @Autowired
    ChatLanguageModel model;
    private final EmbeddingStore<TextSegment> store = new InMemoryEmbeddingStore<>();
    @Autowired
    EmbeddingModel embeddingModel;


    public String summaryService(String question) {

        // 1. Embed user question
        Embedding questionEmbedding = embeddingModel.embed(question).content();

        System.out.println(questionEmbedding.toString());
        System.out.println(embeddingModel.toString());

        // 2. Search similar docs
        List<EmbeddingMatch<TextSegment>> matches =
                store.findRelevant(questionEmbedding, 2);

        System.out.println(matches);

        matches.forEach(m -> System.out.println(m.score()));

        // 3. Build context
        StringBuilder context = new StringBuilder();

        for (EmbeddingMatch<TextSegment> match : matches) {
            context.append(match.embedded().text()).append("\n");

        }

        // 4. Inject into prompt
        String prompt = """
        Use the following information to answer:

        %s

        Question: %s
        """.formatted(context.toString(), question);

        // 5. Call AI
        return model.generate(prompt);
    }


    @PostConstruct
    public void loadDocs() {

        List<String> docs = List.of(
                "A cheeseburger typically contains around 250 to 300 calories depending on size.",
                "An apple has approximately 90 to 100 calories.",
                "A salad with lettuce and carrots usually has about 50 to 80 calories.",
                "Fast food meals can range between 800 and 1500 calories."
        );

        for (String doc : docs) {

            Embedding embedding = embeddingModel.embed(doc).content();
            System.out.println(Arrays.toString(embedding.vector()));

            store.add(embedding, TextSegment.from(doc));
        }
    }



}
