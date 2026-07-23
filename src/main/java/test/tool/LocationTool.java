package test.tool;

import dev.langchain4j.agent.tool.Tool;

public class LocationTool {


    @Tool("获取用户当前位置")
    public String getUserLocation(){

        // 调用IP定位接口

        return """
        {
          city:"苏州",
          province:"江苏"
        }
        """;
    }


    @Tool("根据出发地和目的地推荐交通方式")
    public String recommendTransport(
            String from,
            String destination
    ){

        return "...";
    }

}