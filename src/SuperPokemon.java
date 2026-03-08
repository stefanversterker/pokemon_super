public abstract class SuperPokemon {
    String name;
    private int hp;
    private int xp;


    public SuperPokemon(String name, int hp, int xp){
        this.name = name;
        this.hp = hp;
        this.xp = xp;
    }

    public abstract void attack();

    int getHp() {
        return this.hp;
    }

    int getXp() {
        return this.xp;
    }

    void setHp(int hp) {
        this.hp = hp;
    }

    void setXp(int xp) {
        this.xp = xp;
    }
}
