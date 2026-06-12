package com.others.versioncomparison.version16.sealedandpermits;

public class SealedAndPermitsEx {
    static void main() {
        JungleAnimal j = new Monkey();
        //JungleAnimal j = new Snake();

        if (j instanceof Monkey m) {
            // do logic
        } else if (j instanceof Snake s) {
            // do logic
        }
        // We don’t need an else block as the sealed classes only allow the two possible subtypes of Monkey and Snake.
        
    }
}
