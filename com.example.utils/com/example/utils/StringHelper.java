package com.example.utils;

public class StringHelper {
    // 외부에 공개할 메서드
    public static String capitalize(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }
    
    // 내부에서만 사용할 메서드 (모듈 외부에서 접근 불가)
    static String internalMethod() {
        return "This is internal";
    }
}
