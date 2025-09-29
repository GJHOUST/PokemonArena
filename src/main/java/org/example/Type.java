package org.example;

import java.util.List;

public enum Type {
    FIRE, WATER, GRASS, FAIRY, DARK, BUG, DRAGON, ELECTRIC, FIGHTING, FLYING,
    GHOST, GROUND, ICE, NORMAL, POISON, PSYCHIC, ROCK, STEEL;

    private List<Type> strongAgainst;
    private List<Type> weakAgainst;

    static {
        FIRE.strongAgainst = List.of(BUG, GRASS, ICE, STEEL);
        FIRE.weakAgainst = List.of(GROUND, ROCK, WATER);

        WATER.strongAgainst = List.of(FIRE, GROUND, ROCK);
        WATER.weakAgainst = List.of(ELECTRIC, GRASS);

        GRASS.strongAgainst = List.of(GROUND, ROCK, WATER);
        GRASS.weakAgainst = List.of(BUG, FIRE, FLYING, ICE, POISON);

        FAIRY.strongAgainst = List.of(DARK, DRAGON, FIGHTING);
        FAIRY.weakAgainst = List.of(POISON, STEEL);

        DARK.strongAgainst = List.of(GHOST, PSYCHIC);
        DARK.weakAgainst = List.of(BUG, FAIRY, FIGHTING);

        BUG.strongAgainst = List.of(DARK, GRASS, PSYCHIC);
        BUG.weakAgainst = List.of(FIRE, FLYING, ROCK);

        DRAGON.strongAgainst = List.of(DRAGON);
        DRAGON.weakAgainst = List.of(DRAGON, FAIRY, ICE);

        ELECTRIC.strongAgainst = List.of(FLYING, WATER);
        ELECTRIC.weakAgainst = List.of(GROUND);

        FIGHTING.strongAgainst = List.of(DARK, ICE, NORMAL, ROCK, STEEL);
        FIGHTING.weakAgainst = List.of(FAIRY, FLYING, PSYCHIC);

        FLYING.strongAgainst = List.of(BUG, GRASS, FIGHTING);
        FLYING.weakAgainst = List.of(ELECTRIC, ICE, ROCK);

        GHOST.strongAgainst = List.of(GHOST, PSYCHIC);
        GHOST.weakAgainst = List.of(DARK, GHOST);

        GROUND.strongAgainst = List.of(ELECTRIC, FIRE, POISON, ROCK, STEEL);
        GROUND.weakAgainst = List.of(GRASS, ICE, WATER);

        ICE.strongAgainst = List.of(DRAGON, FLYING, GRASS, GROUND);
        ICE.weakAgainst = List.of(FIGHTING, FIRE, ROCK, STEEL);

        NORMAL.strongAgainst = List.of();
        NORMAL.weakAgainst = List.of(FIGHTING);

        POISON.strongAgainst = List.of(FAIRY, GRASS);
        POISON.weakAgainst = List.of(GROUND, PSYCHIC);

        PSYCHIC.strongAgainst = List.of(FIGHTING, POISON);
        PSYCHIC.weakAgainst = List.of(BUG, DARK, GHOST);

        ROCK.strongAgainst = List.of(BUG, FIRE, FLYING, ICE);
        ROCK.weakAgainst = List.of(FIGHTING, GRASS, GROUND, STEEL, WATER);

        STEEL.strongAgainst = List.of(FAIRY, ICE, ROCK);
        STEEL.weakAgainst = List.of(FIGHTING, FIRE, GROUND);
    }

    public double getEffectivenessAgainst(Type other){
        if(strongAgainst.contains(other)) return 2.0;
        if(weakAgainst.contains(other)) return 0.5;
        return 1.0;
    }
}