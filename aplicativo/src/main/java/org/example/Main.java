package org.example;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        Scanner leia = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = leia.nextLine();

        double limiteCartao = 1000.00;

        System.out.println(nome + ", Seja bem-vindo!");

        ArrayList<DadosProduto> listaProdutos = new ArrayList<>();

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("******** Lista de produtos no estoque e valores ********");
            System.out.println("1 - Tenis Brancos = 35.00");
            System.out.println("2 - Tenis Pretos = 45.00");
            System.out.println("3 - Bolsa Zara = 20.00");
            System.out.println("4 - Calça Jeans Thifannyt = 80.00");
            System.out.println("5 - Boné Boss = 90.00");
            System.out.println("6 - Vestido Ritz = 225.50");
            System.out.println("0 - Sair");
            System.out.println("Digite a opção desejada: ");

            try {
                opcao = leia.nextInt();
                leia.nextLine();
            } catch(InputMismatchException e) {
                opcao = -1;
                System.out.println("Digite um número entre 0 e 9");
                leia.nextLine();
            }

            switch(opcao) {
                case 0:
                    System.out.println("Volte sempre!");
                    break;
                case 1 : {
                    System.out.println("Deseja comprar um tenis brancos? (Sim ou Não) ");
                    String resposta = leia.nextLine();
                    if (resposta.equalsIgnoreCase("Sim"))  {
                        if (limiteCartao >= 35.00) {
                            limiteCartao = limiteCartao - 35.00;

                            listaProdutos.add(new DadosProduto("Tenis Brancos", 35.00));

                            System.out.println(nome + ", após a compra dos Tenis seu cartão tem um limite de:" + limiteCartao);
                        } else {
                            System.out.println("Saldo insuficiente!");
                            opcao = 0;
                        }
                    }else if(resposta.equals("Não")) {
                        System.out.println("Volte sempre!");
                        break;
                    }
                    System.out.println("Deseja continuar comprando? (Sim ou Não)");
                    String continuar = leia.nextLine();

                    if (continuar.equalsIgnoreCase("Não")) {
                        opcao = 0;

                        System.out.println("===== RESUMO DAS COMPRAS =====");

                        for (DadosProduto produto : listaProdutos) {
                            System.out.println("Produto: " + produto.getNome()
                                    + " - Preço: R$ " + String.format("%.2f", produto.getValor()));
                        }

                        System.out.println("Obrigado pela preferência, " + nome);
                    }
                }
                break;
                case 2 : {
                        System.out.println("Deseja comprar um tenis pretos? (Sim ou Não) ");
                        String resposta = leia.nextLine();
                        if (resposta.equalsIgnoreCase("Sim"))  {
                            if (limiteCartao >= 45.00) {
                                limiteCartao = limiteCartao - 45.00;

                                listaProdutos.add(new DadosProduto("Tenis Pretos", 45.00));

                                System.out.println(nome + ", após a compra dos Tenis seu cartão tem um limite de:" + limiteCartao);
                            } else {
                                System.out.println("Saldo insuficiente!");
                                opcao = 0;
                            }
                        }else if(resposta.equals("Não")) {
                            System.out.println("Volte sempre!");
                            break;
                        }
                        System.out.println("Deseja continuar comprando? (Sim ou Não)");
                        String continuar = leia.nextLine();

                        if (continuar.equalsIgnoreCase("Não")) {
                            opcao = 0;

                            System.out.println("===== RESUMO DAS COMPRAS =====");

                            for (DadosProduto produto : listaProdutos) {
                                System.out.println("Produto: " + produto.getNome()
                                        + " - Preço: R$ " + String.format("%.2f", produto.getValor()));
                            }

                            System.out.println("Obrigado pela preferência, " + nome);
                        }
                }
                break;
                case 3 : {
                    System.out.println("Deseja comprar uma Bolsa Zara? (Sim ou Não) ");
                    String resposta = leia.nextLine();
                    if (resposta.equalsIgnoreCase("Sim"))  {
                        if (limiteCartao >= 20.00) {
                            limiteCartao = limiteCartao - 20.00;

                            listaProdutos.add(new DadosProduto("Tenis Pretos", 20.00));

                            System.out.println(nome + ", após a compra da Bolsa Zara seu cartão tem um limite de:" + limiteCartao);
                        } else {
                            System.out.println("Saldo insuficiente!");
                            opcao = 0;
                        }
                    }else if(resposta.equals("Não")) {
                        System.out.println("Volte sempre!");
                        break;
                    }
                    System.out.println("Deseja continuar comprando? (Sim ou Não)");
                    String continuar = leia.nextLine();

                    if (continuar.equalsIgnoreCase("Não")) {
                        opcao = 0;

                        System.out.println("===== RESUMO DAS COMPRAS =====");

                        for (DadosProduto produto : listaProdutos) {
                            System.out.println("Produto: " + produto.getNome()
                                    + " - Preço: R$ " + String.format("%.2f", produto.getValor()));
                        }

                        System.out.println("Obrigado pela preferência, " + nome);
                    }
                }
                break;
                case 4 : {
                    System.out.println("Deseja comprar uma Calça Jeans Thifannyt? (Sim ou Não) ");
                    String resposta = leia.nextLine();
                    if (resposta.equalsIgnoreCase("Sim"))  {
                        if (limiteCartao >= 80.00) {
                            limiteCartao = limiteCartao - 80.00;

                            listaProdutos.add(new DadosProduto("Calça Jeans Thifannyt", 80.00));

                            System.out.println(nome + ", após a compra da Calça Jeans Thifannyt seu cartão tem um limite de:" + limiteCartao);
                        } else {
                            System.out.println("Saldo insuficiente!");
                            opcao = 0;
                        }
                    }else if(resposta.equals("Não")) {
                        System.out.println("Volte sempre!");
                        break;
                    }
                    System.out.println("Deseja continuar comprando? (Sim ou Não)");
                    String continuar = leia.nextLine();

                    if (continuar.equalsIgnoreCase("Não")) {
                        opcao = 0;

                        System.out.println("===== RESUMO DAS COMPRAS =====");

                        for (DadosProduto produto : listaProdutos) {
                            System.out.println("Produto: " + produto.getNome()
                                    + " - Preço: R$ " + String.format("%.2f", produto.getValor()));
                        }

                        System.out.println("Obrigado pela preferência, " + nome);
                    }
                }
                break;
                case 5 : {
                    System.out.println("Deseja comprar um Boné Bosst? (Sim ou Não) ");
                    String resposta = leia.nextLine();
                    if (resposta.equalsIgnoreCase("Sim"))  {
                        if (limiteCartao >= 90.00) {
                            limiteCartao = limiteCartao - 90.00;

                            listaProdutos.add(new DadosProduto("Boné Boss", 90.00));

                            System.out.println(nome + ", após a compra do Boné Boss seu cartão tem um limite de:" + limiteCartao);
                        } else {
                            System.out.println("Saldo insuficiente!");
                            opcao = 0;
                        }
                    }else if(resposta.equals("Não")) {
                        System.out.println("Volte sempre!");
                        break;
                    }
                    System.out.println("Deseja continuar comprando? (Sim ou Não)");
                    String continuar = leia.nextLine();

                    if (continuar.equalsIgnoreCase("Não")) {
                        opcao = 0;

                        System.out.println("===== RESUMO DAS COMPRAS =====");

                        for (DadosProduto produto : listaProdutos) {
                            System.out.println("Produto: " + produto.getNome()
                                    + " - Preço: R$ " + String.format("%.2f", produto.getValor()));
                        }

                        System.out.println("Obrigado pela preferência, " + nome);
                    }
                }
                break;
                case 6 : {
                    System.out.println("Deseja comprar um Vestido Ritz? (Sim ou Não) ");
                    String resposta = leia.nextLine();
                    if (resposta.equalsIgnoreCase("Sim"))  {
                        if (limiteCartao >= 225.50) {
                            limiteCartao = limiteCartao - 225.50;

                            listaProdutos.add(new DadosProduto("Vestido Ritz", 225.50));

                            System.out.println(nome + ", após a compra do Vestido Ritz seu cartão tem um limite de:" + limiteCartao);
                        } else {
                            System.out.println("Saldo insuficiente!");
                            opcao = 0;
                        }
                    }else if(resposta.equals("Não")) {
                        System.out.println("Volte sempre!");
                        break;
                    }
                    System.out.println("Deseja continuar comprando? (Sim ou Não)");
                    String continuar = leia.nextLine();

                    if (continuar.equalsIgnoreCase("Não")) {
                        opcao = 0;

                        System.out.println("===== RESUMO DAS COMPRAS =====");

                        for (DadosProduto produto : listaProdutos) {
                            System.out.println("Produto: " + produto.getNome()
                                    + " - Preço: R$ " + String.format("%.2f", produto.getValor()));
                        }

                        System.out.println("Obrigado pela preferência, " + nome);
                    }
                }
                break;
                }
            }
        leia.close();

    }
}
