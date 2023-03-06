package com.ge.changer;


public class Coin implements Comparable<Object> {

    int count;
    double denom;

    /**
     * @param count
     * @param denom
     */
    public Coin(int count, double denom) {
        super();
        this.count = count;
        this.denom = denom;
    }
    
    @Override
    public int compareTo(Object o) {
        int result = -1;
        if (o instanceof Coin) {
            Coin input = (Coin) o;
            if (this.denom > input.getDenom()) {
                result = 1;
            } else if (this.denom == input.getDenom()) {
                result = 0;
            }
        }
        return result;
    }

    public int getCount() {
        return count;
    }
    
    public double getDenom() {
        return denom;
    }

    @Override
    public String toString() {
        return "{" + count + ", " + denom + "}";
    }
    
}
