package deco;

// 데코레이터 : 티셔츠를 겹쳐 입기
public class 티셔츠 implements 옷 {

    private 옷 안에입은옷;

    public 티셔츠(옷 안에입은옷) {
        this.안에입은옷 = 안에입은옷;
    }

    public String 설명() {
        return 안에입은옷.설명() + " + 티셔츠";
    }

    public int 따뜻함() {
        return 안에입은옷.따뜻함() + 2;
    }
}
