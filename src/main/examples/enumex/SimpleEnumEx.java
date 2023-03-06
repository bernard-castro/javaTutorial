package enumex;


public class SimpleEnumEx {

    public static void main(String[] args) {
        SimpleEnum se1 = null;
        SimpleEnum se2 = null;
        System.out.println(se1 == se2);
        se1 = SimpleEnum.NEW;
        se2 = SimpleEnum.OLD;
        System.out.println(se1 == se2);
        se1 = SimpleEnum.NEW;
        se2 = SimpleEnum.NEW;
        System.out.println(se1 == se2);
        se1 = null;
        se2 = SimpleEnum.OLD;
        System.out.println(se1 == se2);
        se1 = SimpleEnum.NEW;
        se2 = null;
        System.out.println(se1 == se2);
    }

}
