package com.others.versioncomparison.version17;

import java.util.random.RandomGeneratorFactory;
import java.util.stream.IntStream;

public class RandomGeneratorFactoryEx {
    static void main() {

        RandomGeneratorFactory.all()
                .map(fac -> fac.group() + " : " + fac.name())
                .sorted()
                .forEach(System.out::println);

        RandomGeneratorFactoryEx randomGeneratorFactoryEx = new RandomGeneratorFactoryEx();
        // Algorithm Selection: You can specify algorithms like L64X128MixRandom, Xoshiro256PlusPlus
        IntStream intStream = randomGeneratorFactoryEx.getPseudoInts("Xoshiro256PlusPlus", 10);
        intStream.forEach(System.out::println);

    }

    public IntStream getPseudoInts(String algorithm, int streamSize) {
        // returns an IntStream with size @streamSize of random numbers generated using the @algorithm
        // where the lower bound is 0 and the upper is 100 (exclusive)
        return RandomGeneratorFactory.of(algorithm)
                .create()
                .ints(streamSize, 0, 100);
    }
}
