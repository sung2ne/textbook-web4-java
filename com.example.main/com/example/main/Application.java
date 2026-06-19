package com.example.main;

import com.example.utils.StringHelper;

public class Application {
    public static void main(String[] args) {
        String name = "kim gaebbal";
        String result = StringHelper.capitalize(name);
        System.out.println("결과: " + result);
        
        // 다음 코드는 컴파일 에러 발생
        // StringHelper.internalMethod(); // 접근 불가!
    }
}
