import java.io.FileInputStream;
import java.io.IOException;
import java.util.Objects;

public class ImprovedCode {
    private String name;
    
    public void processData(String input) {
        // 수정 1: 널 체크 추가
        if (input == null) {
            throw new IllegalArgumentException("입력값은 null일 수 없습니다");
        }
        int length = input.length();
        
        // 수정 2: 필드 널 체크
        if (name != null) {
            System.out.println(name.toUpperCase());
        }
        
        // 수정 3: try-with-resources 사용
        try (FileInputStream fis = new FileInputStream("data.txt")) {
            // 파일 처리
            // 자동으로 close() 호출됨
        } catch (IOException e) {
            System.err.println("파일 처리 중 오류: " + e.getMessage());
        }
    }
    
    // 수정 4: hashCode 구현
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof ImprovedCode)) return false;
        ImprovedCode other = (ImprovedCode) obj;
        return Objects.equals(this.name, other.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
