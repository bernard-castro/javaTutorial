package enumex;


public class EnumTest {

    public static void main(String[] args) {
        AccountStatus status = AccountStatus.CLOSED;
        if (AccountStatus.CLOSED == status) {
            System.out.println("CLOSED");
        }
    }
}
