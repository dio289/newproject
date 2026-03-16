package com.manufacture.ops.modules.spare.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.manufacture.ops.modules.spare.entity.SpareStock;
import org.apache.ibatis.annotations.Select;

public interface SpareStockMapper extends BaseMapper<SpareStock> {

    @Select("select * from spare_stock where part_id = #{partId} limit 1")
    SpareStock selectByPartId(Long partId);
}
