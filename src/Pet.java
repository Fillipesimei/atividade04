//Fillipe Símei Souza Ribeiro
//1261940446



public class Pet {
    String nome;
    String especie;
    String raca;
    int idade;
    double peso;

    public void apresentar() {
        System.out.println("Olá! Meu nome é " + this.nome + ", sou um " + this.especie + " da raça " + this.raca + ".");
        System.out.println("Tenho " + this.idade + " anos e peso " + this.peso + " kg.");
    }

    public void aniversario() {
        this.idade++;
        System.out.println("Parabéns, " + this.nome + "! Feliz aniversário de " + this.idade + " anos!");
    }

    public void avaliarPeso(double pesoIdeal) {
        if (this.peso < pesoIdeal) {
            System.out.println(this.nome + " está abaixo do peso ideal (" + pesoIdeal + " kg).");
        } else if (this.peso > pesoIdeal) {
            System.out.println(this.nome + " está acima do peso ideal (" + pesoIdeal + " kg).");
        } else {
            System.out.println(this.nome + " está no peso ideal (" + pesoIdeal + " kg).");
        }
    }
}