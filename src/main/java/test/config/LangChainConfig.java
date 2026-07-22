package test.config;


import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class LangChainConfig {


    @Bean
    public ChatModel chatModel(){


        return OpenAiChatModel.builder()
                .apiKey("XXXXX")
                .baseUrl("XXXXX")
                .modelName("XXXXX")
                .build();

    }

}