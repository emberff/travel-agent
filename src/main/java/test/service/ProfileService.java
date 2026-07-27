package test.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import test.agent.planner.ProfileAgent;
import test.dto.UserProfilePatchDTO;
import test.entity.UserProfile;
import test.utils.UserProfileConverter;

@Service
@RequiredArgsConstructor
public class ProfileService {


    private final ProfileAgent profileAgent;


    private final UserProfileService userProfileService;


    private final UserProfileConverter converter;



    public void analyzeAndSave(
            String userId,
            String conversation
    ){


        // 1. LLM提取画像
        UserProfilePatchDTO dto =
                profileAgent.extract(
                        conversation
                );



        // 2. DTO转换Entity

        UserProfile profile =
                converter.convert(
                        userId,
                        dto
                );



        // 3. 更新数据库

        userProfileService.updateProfile(
                userId,
                profile
        );


    }

}
// TODO: agent流程组合: 先travelAgent再profileAgent, 调用方法数据持久化, 对于travelAgent调用先查询数据再调用llm