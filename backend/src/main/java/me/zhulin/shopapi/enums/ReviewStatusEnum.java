package me.zhulin.shopapi.enums;

/**
 * Review status enum
 * Created By Zhu Lin on 2025/01/01.
 */
public enum ReviewStatusEnum implements CodeEnum {
    PENDING(0, "Pending Approval"),
    APPROVED(1, "Approved"),
    REJECTED(2, "Rejected")
    ;

    private int code;
    private String msg;

    ReviewStatusEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    @Override
    public Integer getCode() {
        return code;
    }
}
