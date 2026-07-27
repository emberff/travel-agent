package test.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import test.entity.TravelPlan;

@Mapper
public interface TravelPlanMapper
        extends BaseMapper<TravelPlan> {


}