package org.example.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.example.entity.NiuSanConnect;
import org.example.entity.TrackBean;

import java.util.List;

@Mapper
public interface TrackMapper {
    // 批量插入
    int batchInsert(@Param("trackList") List<TrackBean> trackList);

}
