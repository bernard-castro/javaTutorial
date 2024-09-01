package state;


public enum ItemStatusEnum {

    DRAFT(0),
    ERROR(1),
    ENRICHED(2),
    APPROVED(3),
    CONFIGURED(4),
    READY_FOR_FULFILLMENT(5),
    PACKAGING(6),
    SENT_TO_FULFILLMENT(7),
    IN_FULFILLMENT(8),
    SHIPPED(9),
    CANCELLED(10),
    REJECTED(11);

    private int index;
    
    public int getIndex() {
        return this.index;
    }

    ItemStatusEnum(int index) {
        this.index = index;
    }

    private static final ItemStatusEnum[] values = values();

    public static ItemStatusEnum getEnumType(String type) {
        ItemStatusEnum enumValue = null;
        if (type != null) {
            for (ItemStatusEnum value : values) {
                if (value.toString().equalsIgnoreCase(type)) {
                    enumValue = value;
                    break;
                }
            }
        }
        return enumValue;
    }

}
