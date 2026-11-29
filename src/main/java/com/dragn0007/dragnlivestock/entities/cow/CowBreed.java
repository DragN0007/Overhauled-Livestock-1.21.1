package com.dragn0007.dragnlivestock.entities.cow;

public class CowBreed {
    public enum Breed {
        ANGUS,
        LONGHORN,
        BRAHMAN,
        MINI,
        WATUSI,
        CORRIENTE,
        HOLSTEIN,
        JERSEY,
        HEREFORD,
        HIGHLAND,
        OX,
        SPANISH_FIGHTING;
        public static Breed breedFromOrdinal(int ordinal) {return Breed.values()[ordinal % Breed.values().length];}
        public Breed next() {return Breed.values()[(this.ordinal() + 1) % Breed.values().length];}
    }
}
