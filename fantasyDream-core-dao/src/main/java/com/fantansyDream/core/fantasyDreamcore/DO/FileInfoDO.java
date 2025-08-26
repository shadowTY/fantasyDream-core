package com.fantansyDream.core.fantasyDreamcore.DO;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@TableName(value = "file_info")
@Data
public class FileInfoDO {
    /**
     *  主键
     */
    private Integer Id;

    /**
     *  文件id
     */
    private String fileId;

    /**
     *  文件名称
     */
    private String fileName;

    /**
     *  文件类型
     */
    private String fileType;

    /**
     *  作者
     */
    private String owner;
}
