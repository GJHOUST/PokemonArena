package org.example;

public class Arena {
    private PokemonType pokemon1;
    private PokemonType pokemon2;

    public Arena(PokemonType pokemon1, PokemonType pokemon2) {
        this.pokemon1 = pokemon1;
        this.pokemon2 = pokemon2;
    }

    public void startBattle() {
        System.out.println("Bitva začíná mezi " + pokemon1.getName() + " a " + pokemon2.getName() + "!\n");

        int round = 1;

        while (pokemon1.isAlive() && pokemon2.isAlive()) {
            System.out.println("Kolo " + round + ":");


            pokemon1.attack(pokemon2);
            if (!pokemon2.isAlive()) {
                System.out.println(pokemon2.getName() + " padl!");
                break;
            }


            pokemon2.attack(pokemon1);
            if (!pokemon1.isAlive()) {
                System.out.println(pokemon1.getName() + " padl!");
                break;
            }

            System.out.println(pokemon1.getName() + " HP: " + pokemon1.getHP());
            System.out.println(pokemon2.getName() + " HP: " + pokemon2.getHP());
            System.out.println();
            round++;
        }

      
        if (pokemon1.isAlive()) {
            System.out.println("Vítězem je " + pokemon1.getName() + "!");
        } else {
            System.out.println("Vítězem je " + pokemon2.getName() + "!");
        }
    }
}

