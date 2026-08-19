package com.others.versioncomparison.version16.sealedandpermits.animals;

public sealed interface AnimalInterfaceSealed permits MonkeyFinal, SnakeNonSealed {
    /*
        sealed – meaning they must define what classes are permitted to inherit from it using the permits keyword.
        final – preventing any further subclasses
        non-sealed – allowing any class to be able to inherit from it.
     */
}