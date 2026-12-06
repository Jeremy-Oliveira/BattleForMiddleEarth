package com.jeremy;

public class Hobbit extends Hero{
    public Hobbit(String name, int hp, int armor, War war) {
        super(name, hp, armor, war);
    }

    @Override
    public int getArmorForAttacker(Char charactor) {
        if (charactor instanceof Troll){
            return super.getArmor() - 5;
        }
        return super.getArmor();
    }
}
