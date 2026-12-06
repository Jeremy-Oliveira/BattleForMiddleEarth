package com.jeremy;

import java.util.ArrayList;

public class War {

    private ArrayList<Hero> heroes = new ArrayList<Hero>();
    private ArrayList<Beast> beasts = new ArrayList<Beast>();
    private ArrayList<String> eventMsgs = new ArrayList<String>();

    public War(){
        heroes.add(new Elf("Legolas", 150, 30, this));
        heroes.add(new Human("Aragon", 150, 50, this));
        heroes.add(new Hobbit("Boromir", 100, 60, this));
        heroes.add(new Hobbit("Gandalf", 300, 30, this));
        heroes.add(new Hobbit("Frodo", 20, 10, this));

        beasts.add(new Ork("Lurtz", 200 , 60, this));
        beasts.add(new Troll("Shagrat", 220 , 50, this));
        beasts.add(new Troll("Uglúk", 120 , 30, this));
        beasts.add(new Troll("Mauhúr", 100 , 30, this));
    }

    public void addEventMsg(String msg){eventMsgs.add(msg);}
    public ArrayList<String> getEventMsgs(){
        return eventMsgs;
    }

    public void beginWar(){
        int i = 0;
        int turn = 1;

        System.out.println("Turn " + turn);

        while(!heroes.isEmpty() && !beasts.isEmpty()){
            heroes.get(i).attack(beasts.get(i), 0);
            beasts.get(i).attack(heroes.get(i), 0);

            if (i + 1 >= heroes.size() || i + 1 >= beasts.size()){
                checkDeads();
                i = 0;
                turn++;
                if (!heroes.isEmpty() && !beasts.isEmpty()){
                    System.out.println("Turn " + turn);
                    addEventMsg("Turn " + turn);
                }
                continue;
            }

            i++;
        }

        if (!heroes.isEmpty()){
            System.out.println("Heroes won!");
            addEventMsg("Heroes won!");
        } else {
            System.out.println("Beasts won!");
            addEventMsg("Beasts won!");
        }
    }

    public void checkDeads(){
        for (int i = 0; i < heroes.size(); i++){
            if (heroes.get(i).getHp() < 1) {
                System.out.println(heroes.get(i).getName() + " died!");
                heroes.remove(i);
            }
        }
        for (int i = 0; i < beasts.size(); i++){
            if (beasts.get(i).getHp() < 1) {
                System.out.println(beasts.get(i).getName() + " died!");
                beasts.remove(i);
            }
        }
    }

    public void addChar(String name, int hp, int armor, String race){
        if (name.isEmpty()){
            throw new IllegalArgumentException("Name is invalid!");
        }
        if (hp < 1 || hp > 1000){
            throw new IllegalArgumentException("HP is invalid!");
        }
        if (armor < 1 || armor > 1000){
            throw new IllegalArgumentException("HP is invalid!");
        }

        switch (race){
            case "Human":
                heroes.add(new Human(name, hp, armor, this));
                break;
            case "Elf":
                heroes.add(new Elf(name, hp, armor, this));
                break;
            case "Hobbit":
                heroes.add(new Hobbit(name, hp, armor, this));
                break;

            case "Ork":
                beasts.add(new Ork(name, hp, armor, this));
                break;

            case "Troll":
                beasts.add(new Troll(name, hp, armor, this));
                break;
        }
        System.out.println(heroes.toString());
    }

    public void removeHero(int id){
        heroes.remove(id);
    }
    public void removeBeast(int id){
        beasts.remove(id);
    }

    public void changeUpHero(int id){
        if (id < 1){
            throw new ArrayIndexOutOfBoundsException("Index out of bound!");
        }
        Hero temp = heroes.get(id);

        heroes.set(id, heroes.get(id - 1));
        heroes.set(id - 1, temp);
    }
    public void changeUpBeast(int id){
        if (id < 1){
            throw new ArrayIndexOutOfBoundsException("Index out of bound!");
        }
        Beast temp = beasts.get(id);

        beasts.set(id, beasts.get(id - 1));
        beasts.set(id - 1, temp);
    }

    public void changeDownHero(int id){
        if (id > heroes.size() - 2){
            throw new ArrayIndexOutOfBoundsException("Index out of bound!");
        }
        Hero temp = heroes.get(id);

        heroes.set(id, heroes.get(id + 1));
        heroes.set(id + 1, temp);
    }
    public void changeDownBeast(int id){
        if (id > beasts.size() - 2){
            throw new ArrayIndexOutOfBoundsException("Index out of bound!");
        }
        Beast temp = beasts.get(id);

        beasts.set(id, beasts.get(id + 1));
        beasts.set(id + 1, temp);
    }

    public String[] getHeroesList(){
        return heroes.stream().map(Char::getName).toArray(String[]::new);
    }
    public String[] getBeastsList(){
        return beasts.stream().map(Char::getName).toArray(String[]::new);
    }
}
