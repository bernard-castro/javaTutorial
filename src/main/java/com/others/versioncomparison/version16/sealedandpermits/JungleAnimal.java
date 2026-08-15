package com.others.versioncomparison.version16.sealedandpermits;

public sealed interface JungleAnimal permits Monkey, Snake {
    /*
        sealed – meaning they must define what classes are permitted to inherit from it using the permits keyword.
        final – preventing any further subclasses
        non-sealed – allowing any class to be able to inherit from it.
     */
}