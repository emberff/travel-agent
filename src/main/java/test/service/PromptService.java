package test.service;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
public class PromptService {


    public String loadTravelPrompt(){

        try {

            Resource resource =
                    new ClassPathResource(
                        "prompts/travel-agent-system.txt"
                    );


            return resource.getContentAsString(
                    StandardCharsets.UTF_8
            );


        } catch (IOException e){

            throw new RuntimeException(e);

        }

    }

}