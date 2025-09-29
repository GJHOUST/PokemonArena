package org.example;

public class PokemonType extends Pokemon {
    private Type type;

    public Type getType() {
        return type;
    }

    public PokemonType(String name, int HP, int attack, Type type){
        super(name, HP, attack);
        this.type = type;
    }

    @Override
    public void attack(Pokemon opponent){
        if (!(opponent instanceof PokemonType)) {
            System.out.println("Nelze útočit na nepodporovaného soupeře!");
            return;
        }

        PokemonType enemy = (PokemonType) opponent;
        Type opponentType = enemy.getType();


        double multiplier = this.type.getEffectivenessAgainst(opponentType);


        int bonus = (int) (Math.random() * 6) + 1;


        int damage = (int) ((this.getAttack() + bonus) * multiplier);


        opponent.takeDamage(damage);


        String effectivenessText;
        if (multiplier == 2.0) {
            effectivenessText = "super efektivní!";
        } else if (multiplier == 0.5) {
            effectivenessText = "neúčinné...";
        } else {
            effectivenessText = "";
        }

        System.out.println(this.getName() + " útočí na " + opponent.getName() + "! "
                + effectivenessText + " Bonus z kostky: " + bonus
                + ". Poškození: " + damage);
    }
}
