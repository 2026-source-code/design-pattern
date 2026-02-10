package deco;

// 데코레이터 : 패딩을 겹쳐 입기
public class 패딩 implements 옷 {

    private 옷 안에입은옷;

    public 패딩(옷 안에입은옷) {
        this.안에입은옷 = 안에입은옷;
    }

    public String 설명() {
        return 안에입은옷.설명() + " + 패딩";
    }

    public int 따뜻함() {
        return 안에입은옷.따뜻함() + 5;
    }
}
