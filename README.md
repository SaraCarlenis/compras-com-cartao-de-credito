Desafio – Aplicação de Compras com Cartão de Crédito
Descrição do exercício
Desenvolver uma aplicação em Java que simule um sistema de compras utilizando um cartão de crédito com limite predefinido.
A aplicação deverá permitir que o usuário informe o limite do cartão e realize compras sucessivas, informando a descrição e o valor de cada compra.
Cada compra deverá ser validada de acordo com o saldo disponível no cartão. Caso exista limite suficiente, a compra será realizada e armazenada. Caso contrário, a aplicação deverá informar que o saldo é insuficiente e finalizar o processo de compras.
Requisitos da aplicação
1. Solicitar ao usuário o limite inicial do cartão de crédito.
2. Permitir o cadastro de compras, informando:
    * Descrição da compra;
    * Valor da compra.
3. Verificar se existe saldo disponível para realizar cada compra.
4. Caso a compra seja aprovada:
    * Registrar a compra;
    * Atualizar o saldo disponível;
    * Perguntar ao usuário se deseja continuar comprando ou finalizar.
5. Caso não exista saldo suficiente:
    * Informar que o saldo é insuficiente;
    * Encerrar o processo de compras.
6. Ao finalizar, apresentar:
    * Lista de compras realizadas;
    * Compras organizadas em ordem crescente de valor;
    * Saldo restante do cartão.
Exemplo de funcionamento
Entrada de dados:
* Limite inicial: R$ 1.000,00
* Compra 1: Sapato – R$ 50,00
* Compra 2: Camisa – R$ 15,00
* Compra 3: Calça – R$ 30,00
Resultado esperado:
As compras deverão ser exibidas em ordem crescente de valor:
1. Camisa – R$ 15,00
2. Calça – R$ 30,00
3. Sapato – R$ 50,00
Saldo restante: R$ 905,00.
Conceitos e recursos a praticar
* Programação orientada a objetos (POO);
* Criação e utilização de classes e objetos;
* Encapsulamento;
* Collections Framework;
* Interface List;
* Implementação ArrayList;
* Ordenação de listas;
* Estruturas condicionais;
* Estruturas de repetição;
* Entrada de dados com Scanner;
* Manipulação de valores numéricos;
* Controle de fluxo da aplicação.
Objetivo do desafio
Praticar a construção de uma aplicação interativa em Java, trabalhando com listas, armazenamento de objetos, validação de compras e ordenação de dados, simulando uma situação real de utilização de cartão de crédito.
