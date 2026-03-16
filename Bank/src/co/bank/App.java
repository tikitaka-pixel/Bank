package co.bank;

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank santander = new Bank("0001");
        while (true) {
            System.out.println("C=Criar Conta, S=Sair do programa");
            String op = sc.nextLine();

            if (op.equals("C")) {
                System.out.println("digite o seu nome");
                String name = sc.nextLine();
                Account account = santander.generateAccount(name);
                santander.insertAccount(account);
                operateAccount(account);

            } else if (op.equals("S")) {
                break;

            } else {
                System.out.println("Comando Invalido");
            }


        }


        List<Account> accountList = santander.getAccounts();
        for(Account cc : accountList){
            System.out.println(cc);
        }

        santander.outputTotal();

    }

    static void operateAccount(Account account){
        while (true) {
            Scanner sc = new Scanner(System.in);

            System.out.println("O que deseja? D=Deposito, L=Levantamento S=Sair");
            String op = sc.nextLine();

            if (op.equals("D")) {

                System.out.println("qual valor a depositar?");
                double value = sc.nextDouble();
                account.deposit(value);

            } else if (op.equals("L")) {

                System.out.println("Qual o valor que deseja levantar?");
                double value = sc.nextDouble();

                if (!account.withDraw(value)) {
                    System.out.println("não é possivel levantar");


                }

            } else if (op.equals("S")) {

                break;

            } else {

                System.out.println("Comando Invalido");
            }


        }
    }

}