package com.fantansyDream.core.fantasyDreamcore.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fantansyDream.core.fantasyDreamcore.DO.FileInfoDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface FileCoreMapper extends BaseMapper<FileInfoDO> {
}
