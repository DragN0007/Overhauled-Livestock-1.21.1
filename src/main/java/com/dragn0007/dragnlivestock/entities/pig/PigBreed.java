package com.dragn0007.dragnlivestock.entities.pig;

public class PigBreed {
    public enum Breed {
        YORKSHIRE,
        POT_BELLY,
        GUINEA_HOG,
        KUNEKUNE,
        POLAND_CHINA,
        BERKSHIRE;
        public static Breed breedFromOrdinal(int ordinal) {return Breed.values()[ordinal % Breed.values().length];}
        public Breed next() {return Breed.values()[(this.ordinal() + 1) % Breed.values().length];}
    }
}
