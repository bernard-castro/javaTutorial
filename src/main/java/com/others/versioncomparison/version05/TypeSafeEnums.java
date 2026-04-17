package com.others.versioncomparison.version05;

public enum TypeSafeEnums {

    PHYSICAL("PHYSICAL", "Physical"),
    DIGITAL("DIGITAL", "Digital");

    private final String code;
    private final String description;

    private static final TypeSafeEnums[] values = values();

    TypeSafeEnums(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Method to get the enum object for the given type.
     *
     * @param code
     * @return TypeSafeEnums
     */
    public static TypeSafeEnums getType(String code) {
        TypeSafeEnums enumValue = null;
        if (code != null) {
            for (TypeSafeEnums value : values) {
                if (value.getCode().equalsIgnoreCase(code)) {
                    enumValue = value;
                    break;
                }
            }
        }
        return enumValue;
    }
}
