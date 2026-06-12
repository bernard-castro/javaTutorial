package string.tostringbuilder.reflectiontostring;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

class MyClass {
    private String name = null;
    private int age = 0;

    public MyClass(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public boolean equals(Object obj) {
        return EqualsBuilder.reflectionEquals(this, obj);
    }

    public String toString() {
        return ToStringBuilder.reflectionToString(this,
                //ToStringStyle.DEFAULT_STYLE);
                //ToStringStyle.MULTI_LINE_STYLE);
                //ToStringStyle.NO_FIELD_NAMES_STYLE);
                ToStringStyle.SHORT_PREFIX_STYLE);
        //ToStringStyle.SIMPLE_STYLE);
    }

    public int hashCode() {
        return HashCodeBuilder.reflectionHashCode(this);
    }
}
