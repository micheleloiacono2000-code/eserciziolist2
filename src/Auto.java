public class Auto {
    String nome;
    public Auto(String nome){
        this.nome = nome;
    }
    public String getNome(){
        return nome;
    }

    @Override
    public String toString() {
        return "Auto{" +
                "nome='" + nome + '\'' +
                '}';
    }
}
