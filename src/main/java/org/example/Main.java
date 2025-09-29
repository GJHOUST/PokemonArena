package org.example;

 class Main {
    public static void main(String[] args) {
        PokemonType charmander = new PokemonType("Charmander", 50, 5, Type.FIRE);
        PokemonType bulbasaur = new PokemonType("Bulbasaur", 50, 4, Type.GRASS);


        Arena arena = new Arena(charmander, bulbasaur);
        arena.startBattle();

    }
}