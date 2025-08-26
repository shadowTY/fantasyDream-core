package com.fantansyDream.core.fantasyDreamcore.service.enums;

public enum MessageSendingStatus {
    READY("0", "准备发送"),
    IN_PROCESS("1", "进行中"),
    OVER("2", "发送完毕"),
    DEAD("3", "无法消费")

    ;

    private String code;

    private String desc;

    MessageSendingStatus(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}
