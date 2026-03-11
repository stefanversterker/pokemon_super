public static void main(String[] args) {


    PokemonType fire = new PokemonType("fire");
    PokemonType water = new PokemonType("Water");
    PokemonType grass = new PokemonType("Grass");
    PokemonType electric = new PokemonType("Electric");
    PokemonType poison = new PokemonType("Poison");


    Pokemon elekid = new Pokemon("Japan", "Elekid", 1, 3, 1, "Batteries", "Buzz", new PokemonType[]{electric});
    Pokemon poliwag = new Pokemon("Japan", "Poliwag", 2, 3, 1, "Krakens", "Gurgle", new PokemonType[]{water});
    Pokemon torchic = new Pokemon("Japan", "Torchic", 3, 3, 1, "Cobra6", "Crackle", new PokemonType[]{fire});
    Pokemon bayleef = new Pokemon("Japan", "Bayleef", 4, 4, 1, "Turnips", "Chomp", new PokemonType[]{grass});
    Pokemon bulbasaur = new Pokemon("Japan", "Bulbasaur", 2, 3, 1, "Flies", "Belch", new PokemonType[]{grass, poison});

    Pokemon[] catchEmAll = {elekid, poliwag, torchic, bayleef, bulbasaur};

//Deze methodes waren bedoeld voor aparte pokemon-type subclasses. Nu ik aggregatie heb gebruikt voor de pokemontypes werken ze niet meer.
    /*elekid.attack();
    poliwag.attack();
    torchic.attack();
    bayleef.attack();*/


    /*bayleef.eats(bayleef.getFood(), bayleef.name, bayleef.getSound());
    torchic.pyroball(torchic.getHp());
    poliwag.surf(poliwag.name);
    elekid.voltTackle(elekid.name, elekid.getSpecial());*/

    for (int i = 0; i < catchEmAll.length; i++) {
        System.out.println(catchEmAll[i].displayInfo());

    }

}
