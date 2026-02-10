package deco;

// 기본 옷 (가장 안쪽에 입는 옷)
public class 속옷 implements 옷 {

    public String 설명() {
        return "속옷";
    }

    public int 따뜻함() {
        return 1;
    }
}
