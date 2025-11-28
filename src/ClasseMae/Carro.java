package ClasseMae;

public class Carro {
    private String nome;
    private double precoAno1;
    private double precoAno2;
    private double precoAno3;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPrecoAno1() {
        return precoAno1;
    }

    public void setPrecoAno1(double precoAno1) {
        this.precoAno1 = precoAno1;
    }

    public double getPrecoAno2() {
        return precoAno2;
    }

    public void setPrecoAno2(double precoAno2) {
        this.precoAno2 = precoAno2;
    }

    public double getPrecoAno3() {
        return precoAno3;
    }

    public void setPrecoAno3(double precoAno3) {
        this.precoAno3 = precoAno3;
    }

    public void exibirPrecos(){
        System.out.println(precoAno1);
        System.out.println(precoAno2);
        System.out.println(precoAno3);
    }

    public void maiorPreco(){
        if(precoAno1 > precoAno2 && precoAno1 > precoAno3){
            System.out.println("O maior preço é: " + precoAno1);
        }

        else if(precoAno2 > precoAno1 && precoAno2 > precoAno3){
            System.out.println("O maior preço é: " + precoAno2);
        }

        else if(precoAno3 > precoAno2 && precoAno3 > precoAno1){
            System.out.println("O maior preço é: " + precoAno3);
        }

        else{
            System.out.println("Algo deu errado, não tem como o carro ter o mesmo preço com anos diferentes.");
        }
    }

    public void menorPreco(){
        if(precoAno1 < precoAno2 && precoAno1 < precoAno3){
            System.out.println("O menor preço é: " + precoAno1);
        }

        else if(precoAno2 < precoAno1 && precoAno2 < precoAno3){
            System.out.println("O menor preço é: " + precoAno2);
        }

        else if(precoAno3 < precoAno2 && precoAno3 < precoAno1){
            System.out.println("O maior preço é: " + precoAno3);
        }

        else{
            System.out.println("Algo deu errado, não tem como o carro ter o mesmo preço com anos diferentes.");
        }
    }

    public void exibir(){
        System.out.println("\nModelo: " + nome);
        System.out.println("Preço 2023: " + precoAno1);
        System.out.println("Preço 2024: " + precoAno2);
        System.out.println("Preço 2025: " + precoAno3);
    }
}
