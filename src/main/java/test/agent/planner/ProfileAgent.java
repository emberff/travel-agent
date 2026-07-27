package test.agent.planner;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import test.dto.UserProfilePatchDTO;

public interface ProfileAgent {


    @SystemMessage(
        fromResource =
        "prompts/profile-extractor.txt"
    )
    UserProfilePatchDTO extract(
            @UserMessage String message
    );

}