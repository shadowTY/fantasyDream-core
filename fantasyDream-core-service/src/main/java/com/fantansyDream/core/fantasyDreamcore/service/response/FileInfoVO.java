package com.fantansyDream.core.fantasyDreamcore.service.response;

import com.fantansyDream.core.fantasyDreamcore.entity.FileInfoEntity;
import lombok.Data;

import java.util.Objects;

@Data
public class FileInfoVO {

    private Integer id;

    private String fileId;

    private String fileName;

    private String fileType;

    public static FileInfoVO convertFromFileInfoEntity(FileInfoEntity entity) {
        FileInfoVO fileInfoVO = new FileInfoVO();
        if (Objects.nonNull(entity)){
            fileInfoVO.setId(entity.getId());
            fileInfoVO.setFileId(entity.getFileId());
            fileInfoVO.setFileName(entity.getFileName());
            fileInfoVO.setFileType(entity.getFileType());
        }
        return fileInfoVO;
    }
}
