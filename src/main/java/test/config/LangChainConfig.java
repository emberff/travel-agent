package test.config;


import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import test.dto.LlmProperties;

import java.time.Duration;


@Configuration
public class LangChainConfig {

    private final LlmProperties llmProperties;


    public LangChainConfig(
            LlmProperties llmProperties
    ){
        this.llmProperties = llmProperties;
    }


    @Bean
    public ChatModel chatModel(){


        return OpenAiChatModel.builder()
                .apiKey(llmProperties.getApiKey())
                .baseUrl(llmProperties.getBaseUrl())
                .modelName(llmProperties.getModel())
                .timeout(Duration.ofSeconds(120))
                .temperature(0.7)
                .build();

    }

}