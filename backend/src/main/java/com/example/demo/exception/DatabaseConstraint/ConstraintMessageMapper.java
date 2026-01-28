package com.example.demo.exception.DatabaseConstraint;

import java.util.Map;

public class ConstraintMessageMapper {
    private static final Map<String, String> MESSAGES = Map.of(
        "uk_user_email", "อีเมลนี้มีผู้ใช้งานแล้วในระบบ",
        "uk_product_code", "รหัสสินค้านี้ถูกใช้ไปแล้ว",
        "fk_order_user", "ไม่สามารถลบผู้ใช้ได้ เนื่องจากยังมีรายการคำสั่งซื้อค้างอยู่",
        "chk_user_age", "อายุผู้ใช้งานต้องมากกว่า 18 ปี"
    );

    public static String getMessage(String constraintName) {
        System.out.println(constraintName);
        return MESSAGES.getOrDefault(constraintName, "ข้อมูลไม่ถูกต้องหรือซ้ำกับที่มีอยู่ในระบบ");
    }
}