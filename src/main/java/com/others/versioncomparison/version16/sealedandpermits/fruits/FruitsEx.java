package com.others.versioncomparison.version16.sealedandpermits.fruits;

public class FruitsEx {
    static void main(String[] args) {
        AppleNonSealed apple = new AppleNonSealed();
        PearFinal pear = new PearFinal();
        FruitClassSealed fruit = apple;
        //class Avocado extends FruitSealed {};
    }
}
