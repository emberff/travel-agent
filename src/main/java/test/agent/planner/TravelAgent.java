package test.agent.planner;

import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;

public interface TravelAgent {

    @SystemMessage("""
            你是一个专业旅游规划助手。
            根据用户需求规划：
            1. 出行时间
            2. 交通方式
            3. 景点路线
            4. 注意事项
            """)
    String chat(String userMessage);

}
