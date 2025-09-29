package org.example;

abstract class Pokemon {

    private String name;
    private int HP;
    private int attack;

    public Pokemon(String name, int HP, int attack){
        this.name = name;
        this.HP = HP;
        this.attack = attack;
    }

    public String getName() {
        return name;
    }

    public int getHP() {
        return HP;
    }

    public int getAttack() {
        return attack;
    }

    public void takeDamage(int attack){
        HP -= attack;
        if(HP < 0){
            HP = 0;
        }
    }

    public boolean isAlive(){
        return HP > 0;

    }

    abstract void attack(Pokemon opponent);
}
