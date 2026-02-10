package deco;

// 데코레이터 : 후드티를 겹쳐 입기
public class 후드티 implements 옷 {

    private 옷 안에입은옷;

    public 후드티(옷 안에입은옷) {
        this.안에입은옷 = 안에입은옷;
    }

    public String 설명() {
        return 안에입은옷.설명() + " + 후드티";
    }

    public int 따뜻함() {
        return 안에입은옷.따뜻함() + 3;
    }
}
