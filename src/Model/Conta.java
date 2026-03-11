package Model;
import Banco.MainBanco;
public class Conta {
    private String nome;
    private String cpf;
    private String senha;

    public Conta(String nome, String senha, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.senha = senha;}
        public String getNome() {
            return nome;
        }
        public void setNome (String nome){
            this.nome = nome;
        }
        public String getCpf () {
            return cpf;
        }
        public void setCpf (String cpf){
            this.cpf = cpf;
        }
        public String getSenha (){
            return senha;
        }
        public void setSenha (String senha){
            this.senha = senha;
        }}

