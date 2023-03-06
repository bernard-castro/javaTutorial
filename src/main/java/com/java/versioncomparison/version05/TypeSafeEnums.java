package com.java.versioncomparison.version05;

public enum TypeSafeEnums {

    PHYSICAL("PHYSICAL", "Physical"), 
    DIGITAL("DIGITAL", "Digital");

    private String code;
    private String description;

    private static final TypeSafeEnums[] values = values();

    private TypeSafeEnums(String code, String description) {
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
