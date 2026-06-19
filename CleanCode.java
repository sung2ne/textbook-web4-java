import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 사용자 정보를 관리하는 클래스입니다.
 */
public class CleanCode {
    private String userName; // 변수명은 camelCase
    private int age;
    private int height;
    private int weight;
    
    /**
     * 성인 여부를 확인하고 메시지를 출력합니다.
     */
    public void doSomething() { // 메서드명도 camelCase
        if (age > 18) { // 연산자 앞뒤 공백
            System.out.println("성인입니다");
        }
        
        // 반복문은 여러 줄로 작성
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }
    }
}
