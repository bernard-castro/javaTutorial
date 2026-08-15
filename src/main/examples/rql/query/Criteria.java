package rql.query;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class Criteria {

    public static final String E = "e";
    public static final String LT = "lt";
    public static final String LE = "le";
    public static final String GT = "gt";
    public static final String GE = "ge";
    public static final String EQ = "eq";
    public static final String CRITERIA = "criteria=";
    public Object value;
    public String fieldId;
    public String operator;

    public Criteria(Object value, String fieldId, String operator) {
        this.value = value;
        this.fieldId = fieldId;
        this.operator = operator;
    }

    /* (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
//		return ToStringBuilder.reflectionToString(this,
//				ToStringStyle.DEFAULT_STYLE);
//		return ToStringBuilder.reflectionToString(this,
//				ToStringStyle.MULTI_LINE_STYLE);
//		return ToStringBuilder.reflectionToString(this,
//				ToStringStyle.NO_FIELD_NAMES_STYLE);
//		return ToStringBuilder.reflectionToString(this,
//				ToStringStyle.SHORT_PREFIX_STYLE);
        return ToStringBuilder.reflectionToString(this,
                ToStringStyle.SIMPLE_STYLE);
    }

}
