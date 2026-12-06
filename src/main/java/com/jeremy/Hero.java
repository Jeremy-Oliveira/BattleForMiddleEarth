package com.jeremy;

public class Hero extends Char{
    public Hero(String name, int hp, int armor, War war) {
        super(name, hp, armor, war);
    }

    public void attack(Char character, int value) {
        int randomNumber = (int) (Math.random() * 101);
        int randomNumber2 = (int) (Math.random() * 101);

        value = Math.max(randomNumber, randomNumber2) + value;

       super.attack(character, value);
    }
}
