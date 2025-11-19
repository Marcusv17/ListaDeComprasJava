package com.mycompany.listadecompras;
import java.util.ArrayList;
import java.util.Scanner;

public class ListaDeCompras {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> lista = new ArrayList<>();
        
        System.out.println("Lista de Compras");
        
        while (true) {
            System.out.println("\nO que você deseja fazer?");
            System.out.println("1 - Ver minha lista");
            System.out.println("2 - Adicionar um item");
            System.out.println("3 - Remover um item");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcao) {
                case 1:
                    System.out.println("\nSua Lista");
                    if (lista.isEmpty()) {
                        System.out.println("Sua Lista está Vazia");
                    } else {
                        for (int i = 0; i < lista.size(); i++) {
                            System.out.println((i + 1) + ". " + lista.get(i));
                        }
                    }
                    break;
                    
                case 2:
                    boolean continuar = true;
                    do {
                        System.out.print("\nDigite o nome do item: ");
                        String item = scanner.nextLine();
                        lista.add(item);
                        System.out.println("'" + item + "' foi adicionado!");
                        
                        System.out.print("Deseja adicionar outro? (sim/nao): ");
                        String resposta = scanner.nextLine();

                        if (resposta.equalsIgnoreCase("nao")) {
                            continuar = false;
                        }
                    } while (continuar);
                    break;
                    
                case 3:
                    if (lista.isEmpty()) {
                        System.out.println("\nSua lista está vazia!");
                    } else {
                        System.out.println("\nSeus itens:");
                        for (int i = 0; i < lista.size(); i++) {
                            System.out.println((i + 1) + ". " + lista.get(i));
                        }
                        
                        System.out.print("Qual número voc~e deseja remover da lista? ");
                        int numero = scanner.nextInt();
                        scanner.nextLine();
                        
                        if (numero >= 1 && numero <= lista.size()) {
                            String removido = lista.remove(numero - 1);
                            System.out.println("'" + removido + "' foi removido!");
                        } else {
                            System.out.println("Este número é inválido!");
                        }
                    }
                    break;
                    
                case 4:
                    System.out.println("\nLista Final");
                    if (lista.isEmpty()) {
                        System.out.println("Sua lista está vazia");
                    } else {
                        for (int i = 0; i < lista.size(); i++) {
                            System.out.println((i + 1) + ". " + lista.get(i));
                        }
                    }
                    System.out.println("\nObrigado por utilizar nosso sistema!");
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("Essa opção é inválida!");
            }
        }
    }
}
