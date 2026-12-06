package com.jeremy;

public class Beast extends Char{
    public Beast(String name, int hp, int armor, War war) {
        super(name, hp, armor, war);
    }

    public void attack(Char character, int value) {
        int randomNumber = (int) (Math.random() * 91);

        super.attack(character, randomNumber);
    }
}
