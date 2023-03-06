package enum1;

public class EnumEx {
    public static void main(String[] args) {
        switch(ActionEnum.valueOf("UNASSIGNED")) {
            case READ:
                break;
            case PLACE_VC_ORDER:
                break;
        }
    }
}
