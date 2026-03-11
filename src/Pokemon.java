import java.util.Arrays;

public class Pokemon extends Game{
    String name;
    int level;
    private int hp;
    private int xp;
    String food;
    String sound;
    PokemonType[] pokeType;


    public Pokemon(String origin, String name, int level, int hp, int xp, String food, String sound, PokemonType[] pokeType){
        super(origin);
        this.name = name;
        this.level = level;
        this.hp = hp;
        this.xp = xp;
        this.food = food;
        this.sound = sound;
        this.pokeType = pokeType;
    }

    public void attack(){}

    public String displayInfo(){
        return this.name + " is a " + Arrays.toString(pokeType) + " pokemon that eats " + food + " and says " + sound;
    }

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
