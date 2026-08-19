package com.others.versioncomparison.version16.sealedandpermits.animals;

public class AnimalsEx {
    static void main() {
        AnimalInterfaceSealed j = new MonkeyFinal();
        //JungleAnimal j = new Snake();

        if (j instanceof MonkeyFinal m) {
            // do logic
        } else if (j instanceof SnakeNonSealed s) {
            // do logic
        }
        // We don’t need an else block as the sealed classes only allow the two possible subtypes of Monkey and Snake.

    }
}
