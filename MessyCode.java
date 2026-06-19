import java.util.*;
import java.io.*;

public class MessyCode
{
    private String UserName; // 변수명이 대문자로 시작
    private int age,height,weight; // 한 줄에 여러 변수 선언
    
    public void DoSomething(){ // 메서드명이 대문자로 시작
        if(age>18) // 괄호 앞뒤 공백 없음
        {
            System.out.println("성인입니다");
        }
        
        for(int i=0;i<10;i++) { System.out.println(i); } // 한 줄에 너무 많은 코드
    }
}
