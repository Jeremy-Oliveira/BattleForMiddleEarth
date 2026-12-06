package com.jeremy;

public class Char {
    private String name;
    private int hp;
    private int armor;
    private War war;

    public Char(String name, int hp, int armor, War war){
        setName(name);
        setHp(hp);
        setArmor(armor);
        this.war = war;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getArmor() {
        return armor;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    public int getArmorForAttacker(Char charactor){
        return armor;
    }

    @Override
    public String toString() {
        return "Char{" +
                "armor=" + armor +
                ", hp=" + hp +
                ", name='" + name + '\'' +
                '}';
    }

    public void attack(Char character, int value){
        System.out.println(this.getName() + " attacked " + character.getName());
        war.addEventMsg(this.getName() + " attacked " + character.getName());

        int defenderArmor = character.getArmorForAttacker(this);

        //Check the attacker is an ork and takes out 10% armor
        if (this instanceof Ork){
            defenderArmor = (int) Math.round(defenderArmor * 0.9);
        }

        if (value > defenderArmor){
            character.receiveDamage(value - defenderArmor);
            System.out.println(this.getName() + " did " + (value - defenderArmor) + " points of damage!");
            war.addEventMsg(this.getName() + " did " + (value - defenderArmor) + " points of damage!");
        } else {
            System.out.println(character.getName() + " blocked!");
            war.addEventMsg(character.getName() + " blocked!");
        }
    }

    public void receiveDamage(int value){
        this.hp = this.hp - value;
    }
}
