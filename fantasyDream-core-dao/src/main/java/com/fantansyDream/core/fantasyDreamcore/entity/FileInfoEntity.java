package com.fantansyDream.core.fantasyDreamcore.entity;

import com.fantansyDream.core.fantasyDreamcore.DO.FileInfoDO;
import lombok.Data;

import java.util.Objects;

@Data
public class FileInfoEntity {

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



    public static FileInfoEntity covertFromFileInfoDO(FileInfoDO fileInfoDO) {
        FileInfoEntity entity = new FileInfoEntity();
        if (Objects.nonNull(fileInfoDO)) {
            entity.setId(fileInfoDO.getId());
            entity.setFileName(fileInfoDO.getFileName());
            entity.setFileId(fileInfoDO.getFileId());
            entity.setFileType(fileInfoDO.getFileType());
            entity.setOwner(fileInfoDO.getOwner());
        }
        return entity;
    }


    public static FileInfoDO convert2FileInfoDO(FileInfoEntity entity) {
        FileInfoDO fileInfoDO = new FileInfoDO();
        if (Objects.nonNull(entity)) {
            fileInfoDO.setFileId(entity.getFileId());
            fileInfoDO.setFileName(entity.getFileName());
            fileInfoDO.setFileType(entity.getFileType());
            fileInfoDO.setId(entity.getId());
            fileInfoDO.setOwner(entity.getOwner());
        }
        return fileInfoDO;
    }

}
