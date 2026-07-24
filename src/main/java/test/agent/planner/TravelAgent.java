package test.agent.planner;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

public interface TravelAgent {

    @SystemMessage(fromResource = "prompts/travel-agent-system.txt")
    String travelChat(@MemoryId String userId, @UserMessage String userMessage);

}
