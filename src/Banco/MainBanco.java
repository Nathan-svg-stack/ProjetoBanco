package Banco;
import Model.Conta;
import Model.Saldo;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainBanco{
    public static void main(String[] Args) {
        Scanner sc = new Scanner(System.in);
        int opcao = -1;
        List<Conta> contas = new ArrayList<>();
        while(opcao != 0) {
            System.out.println("++Menu Banco++");
            System.out.println("1 Cadastrar conta");
            System.out.println("2 Entrar em conta ja existente");
            System.out.println("5 esqueci a senha");
            System.out.println("3 Deletar conta");
            System.out.println("4 Sair do sistema");
            System.out.println("Escolha uma opcao");
            opcao = sc.nextInt();
            sc.nextLine();
            switch (opcao){
                case 1:{
                    System.out.println("Digite seu nome");
                    String nome = sc.nextLine();
                    System.out.println("Digite sua senha");
                    String senha = sc.nextLine();
                    System.out.println("Digite seu cpf");
                    String cpf = sc.nextLine();
                    Conta conta = new Conta(nome, senha, cpf);

                    contas.add(conta);
                    System.out.println("Model.Conta cadastrada com sucesso");
                    break;
                }
                case 2:{
                    System.out.println("Digite seu cpf");
                    String cpf = sc.nextLine();
                    System.out.println("Digite sua senha");
                    String senha = sc.nextLine();

                    for (Conta item : contas){
                        if(item.getCpf().equals(cpf) && item.getSenha().equals(senha)){
                            System.out.println("Bem vindo"+ item.getNome()+"");
                        }else{
                            System.out.println("achei nao");
                        }
                    }
                    break;
                }
                case 3:{
                    System.out.println("DELETANDO CONTA CUIDADO");
                    System.out.println("Digite seu cpf");
                    String cpf = sc.nextLine();
                    System.out.println("Digite sua senha");
                    String senha = sc.nextLine();
                    Conta contaparadeletar = null;
                    for (Conta item: contas){
                        if(item.getCpf().equals(cpf) && item.getSenha().equals(senha)){
                            System.out.println("deseja deletar mesmoo sua conta? Y/N");
                            String deletar = sc.nextLine();
                            if(deletar.equals("Y")){
                                System.out.println("sua conta foi deletada");
                                contaparadeletar = item;}
                            else {System.out.println("cancelando...");}
                        }
                    }if (contaparadeletar != null){
                        contas.remove(contaparadeletar);
                    }
                    break;
                }
                case 4:{opcao = 0;

                    break;
                }
                case 5:{
                    System.out.println("Digite seu CPF");
                    String cpf = sc.nextLine();
                    for(Conta item: contas){
                        if(item.getCpf().equals(cpf)){
                            System.out.println("Digite sua nova senha");
                            String novaSenha = sc.nextLine();
                            item.setSenha(novaSenha);
                                System.out.println("senha alterada com sucesso");

                            // vm deixa essa parte pra quando eu for pegar e bota o sql
                        }
                    }
                    break;
                }
            }
        }


    }
}