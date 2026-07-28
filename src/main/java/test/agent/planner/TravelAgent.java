package test.agent.planner;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.UserMessage;

public interface TravelAgent {

    String travelChat(@MemoryId String userId, @UserMessage String userMessage);

}
