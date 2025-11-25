package me.zhulin.shopapi.enums;

/**
 * Payment status enum
 * Created By Zhu Lin on 2025/01/01.
 */
public enum PaymentStatusEnum implements CodeEnum {
    PENDING(0, "Pending"),
    SUCCESS(1, "Success"),
    FAILED(2, "Failed"),
    REFUNDED(3, "Refunded")
    ;

    private int code;
    private String msg;

    PaymentStatusEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    @Override
    public Integer getCode() {
        return code;
    }
}
