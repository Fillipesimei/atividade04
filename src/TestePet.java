//Fillipe Símei Souza Ribeiro
//1261940446


public class TestePet {
    public static void main(String[] args) {
        Pet pet = new Pet();
        pet.nome = "Kratos";
        pet.especie = "cachorro";
        pet.raca = "Rottweiler";
        pet.idade = 3;
        pet.peso = 35.7;

        pet.apresentar();
        pet.avaliarPeso(35.0);
    }
}