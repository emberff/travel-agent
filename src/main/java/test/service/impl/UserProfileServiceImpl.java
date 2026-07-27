package test.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import test.entity.UserProfile;
import test.mapper.UserProfileMapper;
import test.service.UserProfileService;


@Service
public class UserProfileServiceImpl
        extends ServiceImpl<UserProfileMapper, UserProfile>
        implements UserProfileService {


    @Override
    public UserProfile getByUserId(
            String userId
    ){

        return lambdaQuery()
                .eq(
                        UserProfile::getUserId,
                        userId
                )
                .one();

    }


    @Override
    public void updateProfile(
            String userId,
            UserProfile profile
    ) {


        UserProfile old =
                lambdaQuery()
                        .eq(
                                UserProfile::getUserId,
                                userId
                        )
                        .one();



        if(old == null){

            profile.setUserId(userId);

            save(profile);

            return;
        }



        BeanUtil.copyProperties(
                profile,
                old,
                CopyOptions.create()
                        .setIgnoreNullValue(true)
        );


        updateById(old);

    }


}