package test.service;


import com.baomidou.mybatisplus.extension.service.IService;
import test.entity.UserProfile;


public interface UserProfileService 
        extends IService<UserProfile> {


    /**
     * 根据用户ID查询画像
     */
    UserProfile getByUserId(
            String userId
    );



    /**
     * 更新用户画像
     */
    void updateProfile(
            String userId,
            UserProfile profile
    );

}