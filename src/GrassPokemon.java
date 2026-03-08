public class GrassPokemon extends SuperPokemon {
    private String food;
    private String sound;

    public GrassPokemon(String name, int hp, int xp, String food, String sound){
        super(name, hp, xp);
        this.food = food;
        this.sound = sound;
    }

    @Override
    public void attack() {
        System.out.println(name + " THRASH!");
    }

    public void eats(String food, String name, String sound){
        System.out.println(name + " likes " + food + ", " + sound + "!");
    }

    //getters
    String getFood() {
        return this.food;
    }

    String getSound() {
        return this.sound;
    }

    //setters
    void setFood(String food){
        this.food = food;
    }

    void setSound(String sound){
        this.sound = sound;
    }
}
