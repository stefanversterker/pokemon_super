void main(String[] args) {

    ElectricPokemon elekid = new ElectricPokemon("Elekid", 3, 1, "charger", "high");
    WaterPokemon poliwag = new WaterPokemon("Poliwag", 3, 1, 3, 3);
    FirePokemon torchic = new FirePokemon("Torchic", 3, 1, 32, 2);
    GrassPokemon bayleef = new GrassPokemon("Bayleef", 4, 1, "Turnip", "Yech");

    elekid.attack();
    poliwag.attack();
    torchic.attack();
    bayleef.attack();

    bayleef.eats(bayleef.getFood(), bayleef.name, bayleef.getSound());
    torchic.pyroball(torchic.getHp());
    poliwag.surf(poliwag.name);
    elekid.voltTackle(elekid.name, elekid.getSpecial());
}
