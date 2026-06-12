package string.tostringbuilder.reflectiontostring;

import java.util.List;

import org.apache.commons.lang3.builder.ToStringBuilder;


class MyWalletPin {
    List<MyQNA> myQNAs;
    private int walletId;
    private String walletPin;

    public int getWalletId() {
        return walletId;
    }

    public void setWalletId(int walletId) {
        this.walletId = walletId;
    }

    public String getWalletPin() {
        return walletPin;
    }

    public void setWalletPin(String walletPin) {
        this.walletPin = walletPin;
    }

    public List<MyQNA> getMyQNAs() {
        return myQNAs;
    }

    public void setMyQNAs(List<MyQNA> myQNA) {
        this.myQNAs = myQNA;
    }

    public String toString() {
        return new ToStringBuilder(this)
                .append("walletId", walletId)
                .append("myQNA", myQNAs)
                .toString();
    }
}
