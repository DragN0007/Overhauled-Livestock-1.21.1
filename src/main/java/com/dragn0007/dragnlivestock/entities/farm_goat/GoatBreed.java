package com.dragn0007.dragnlivestock.entities.farm_goat;

public class GoatBreed {
    public enum Breed {
        CLASSIC,
        MEAT,
        NUBIAN,
        WARM,
        FIBROUS,
        DAIRY;
        public static Breed breedFromOrdinal(int ordinal) {return Breed.values()[ordinal % Breed.values().length];}
        public Breed next() {return Breed.values()[(this.ordinal() + 1) % Breed.values().length];}
    }
}
