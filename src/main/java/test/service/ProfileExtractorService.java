package test.service;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import test.agent.planner.ProfileAgent;
import test.dto.UserProfilePatchDTO;
import test.entity.UserProfile;

@Slf4j
@Service
public class ProfileExtractorService {


    @Resource
    private ProfileAgent profileAgent;


    @Resource
    private UserProfileService userProfileService;



    @Async
    public void extractAndSave(
            String userId,
            String message
    ){


        // 调用LLM提取
        UserProfilePatchDTO dto =
                profileAgent.extract(
                        message
                );

//        log.info(
//                "Profile DTO={}",
//                dto
//        );

        if(dto == null){
            return;
        }



        // DTO转换Entity

        UserProfile profile = new UserProfile();


        profile.setUserId(userId);


        profile.setBudget(
                dto.getBudget()
        );


        profile.setTransport(
                dto.getTransport()
        );


        profile.setPreference(
                dto.getPreference()
        );


        profile.setFavoriteDestination(
                dto.getFavoriteDestination()
        );


        profile.setTravelStyle(
                dto.getTravelStyle()
        );


        profile.setAvoidPlaces(
                dto.getAvoidPlaces()
        );


        profile.setFavoriteFood(
                dto.getFavoriteFood()
        );


        profile.setFamilyType(
                dto.getFamilyType()
        );



        // 保存数据库

        userProfileService.updateProfile(
                userId,
                profile
        );


    }

}