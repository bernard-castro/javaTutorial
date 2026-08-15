package string.tostringbuilder.reflectiontostring;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

class MyQNA {
    private String qtnId;
    private String answer;

    public String getQtnId() {
        return qtnId;
    }

    public void setQtnId(String qtnId) {
        this.qtnId = qtnId;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String toString() {
        return ToStringBuilder.reflectionToString(this,
                ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
