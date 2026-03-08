public class ElectricPokemon extends SuperPokemon{
    private String special;
    private String accuracy;

    public ElectricPokemon(String name, int hp, int xp, String special, String accuracy){
        super(name, hp, xp);
        this.special = special;
        this.accuracy = accuracy;
    }

    @Override
    public void attack() {
        System.out.println(name + " SURGE!");
    }

    public void voltTackle(String name, String special){
        System.out.println(name + " has hidden your phone " + special);
    }

    //getters
    String getSpecial() {
        return this.special;
    }

    String getAccuracy() {
        return this.accuracy;
    }

    //setters
    void setSpecial(String special){
        this.special = special;
    }

    void setAccuracy(String accuracy){
        this.accuracy = accuracy;
    }
}
