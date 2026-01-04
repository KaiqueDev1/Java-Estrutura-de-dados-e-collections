public class Usuario {
    String nome;
    int idade;

    public Usuario(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() { // getNome() = Acessa o atributo;
        return nome;
    }


    public int getIdade() {
        return idade;
    }

    @Override
    public String toString() {
        return "Usuario: { \n --- Nome: '" + nome + "' \n --- Idade: '" + idade + "' anos\n";
    }
}
