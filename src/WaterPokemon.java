public class WaterPokemon extends SuperPokemon{
    private int defence;
    private int attack;

    public WaterPokemon(String name, int hp, int xp, int defence, int attack){
        super(name, hp, xp);
        this.defence = defence;
        this.attack = attack;
    }

    @Override
    public void attack() {
        System.out.println(name + " SPLASH!");
    }

    public void surf(String name){
        System.out.println(name + " is surfing");
    }

    //getters
    int getDefence() {
        return this.defence;
    }

    int getAttack() {
        return this.attack;
    }

    //setters
    void setDefence(int defence){
        this.defence = defence;
    }

    void setAttack(int attack){
        this.attack = attack;
    }
}
