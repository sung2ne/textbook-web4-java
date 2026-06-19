public class BuggyCode {
    private String name;
    
    public void processData(String input) {
        // 버그 1: 널 체크 없이 사용
        int length = input.length();
        
        // 버그 2: 필드를 초기화하지 않고 사용
        System.out.println(name.toUpperCase());
        
        // 버그 3: 리소스를 닫지 않음
        java.io.FileInputStream fis = null;
        try {
            fis = new java.io.FileInputStream("data.txt");
            // 파일 처리
        } catch (Exception e) {
            e.printStackTrace();
        }
        // fis.close()를 호출하지 않음
    }
    
    // 버그 4: equals 재정의 시 hashCode 미구현
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof BuggyCode)) return false;
        BuggyCode other = (BuggyCode) obj;
        return this.name.equals(other.name);
    }
}
