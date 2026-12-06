package com.jeremy;

public class Elf extends Hero{
    public Elf(String name, int hp, int armor, War war) {
        super(name, hp, armor, war);
    }

    public void attack(Char character, int value) {
        //Check if the defender is an Ork and add 10 points into attack
        if (character instanceof Ork){
            value = value + 10;
        }

        super.attack(character, value);
    }
}
