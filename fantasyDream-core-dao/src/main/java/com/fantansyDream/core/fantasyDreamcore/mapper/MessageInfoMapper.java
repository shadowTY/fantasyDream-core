package com.fantansyDream.core.fantasyDreamcore.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fantansyDream.core.fantasyDreamcore.DO.MessageInfoDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MessageInfoMapper extends BaseMapper<MessageInfoDO> {

    void insertBatch(List<MessageInfoDO> messageInfoDOS);

    void batchUpdateSendingStatus(@Param("list") List<MessageInfoDO> messageInfoDOS, @Param("status") String status);

    void updateSendingStatus(@Param("id") String id, @Param("status") String code);

    void updateDeadCountById(@Param("id") String id, @Param("deadCount") int deadCount);

    MessageInfoDO selectByMessageGroupIdAndSendingUserId(@Param("messageGroupId") String messageGroupId, @Param("sendingUserId") String userId);
}
