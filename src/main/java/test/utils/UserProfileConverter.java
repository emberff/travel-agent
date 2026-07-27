package test.utils;

import org.springframework.stereotype.Component;
import test.dto.UserProfilePatchDTO;
import test.entity.UserProfile;

@Component
public class UserProfileConverter {


    public UserProfile convert(
            String userId,
            UserProfilePatchDTO dto
    ){

        UserProfile profile =
                new UserProfile();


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


        return profile;

    }

}