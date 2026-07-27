package test.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import test.entity.UserProfile;

@Mapper
public interface UserProfileMapper
        extends BaseMapper<UserProfile> {


}