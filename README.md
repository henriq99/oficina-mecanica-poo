# Oficina Mecânica (POO)

Projeto pra praticar orientação a objetos em Java. É um sistema simples de
gestão de uma oficina mecânica: cadastro de clientes e veículos, controle de
estoque de peças e abertura/fechamento de ordens de serviço com cálculo
automático do valor total (com desconto pra cliente VIP).

Não tem banco de dados nem interface gráfica — os dados vivem só em memória
enquanto o programa roda. A ideia aqui era focar mesmo na modelagem das
classes.

## O que dá pra ver no código

- **Herança e polimorfismo**: `Servico` é abstrata e tem três subclasses
  (`TrocaOleo`, `Revisao`, `Reparo`), cada uma calculando o próprio custo e
  tempo estimado do seu jeito.
- **Interface**: `Orcavel` é implementada tanto por `Peca` quanto por
  `Servico`, então a `OrdemServico` consegue somar o valor total de uma lista
  mista de itens sem precisar saber o tipo concreto de cada um.
- **Composição**: `OrdemServico` tem um `Cliente`, um `Veiculo` e uma lista de
  `Orcavel`; `Oficina` junta tudo (clientes, estoque, ordens).
- **Encapsulamento**: os atributos são privados, com validação nos
  construtores (não dá pra criar uma peça com preço negativo, por exemplo).
- **Exceções customizadas**: `EstoqueInsuficienteException` (checked, porque
  quem chama precisa lidar com isso) e `OrdemNaoEncontradaException`;
  `OperacaoInvalidaException` pra regras de estado da ordem (não dá pra
  finalizar uma ordem sem itens, nem editar uma que já foi cancelada).
- Uma politica de desconto (`PoliticaDesconto`) escolhida de acordo com o tipo
  do cliente, pra não ficar um monte de `if` espalhado pela `OrdemServico`.

## Estrutura

```
src/main/java/com/oficina/
├── Main.java
├── Oficina.java
├── desconto/       -> PoliticaDesconto, SemDesconto, DescontoVip
├── estoque/        -> Estoque
├── exception/       -> exceções customizadas
├── model/          -> Cliente, Veiculo, Peca, Orcavel, TipoCliente
├── model/servico/  -> Servico (abstrata) e as implementações
└── ordem/          -> OrdemServico, StatusOrdem
```

## Como rodar

Precisa de Java 17+ e Maven.

```bash
mvn compile exec:java -Dexec.mainClass="com.oficina.Main"
```

ou, se preferir gerar o jar:

```bash
mvn package
java -jar target/oficina-mecanica-poo.jar
```

## Rodando os testes

```bash
mvn test
```

Tem testes de unidade pro `Estoque` (retirar peça com/sem quantidade
suficiente) e pra `OrdemServico` (cálculo de desconto, regras de finalização
e cancelamento).

## Exemplo de saída

```
===== Ordem de serviço #1 =====
Cliente : Maria Ferreira (111.222.333-44)
Veículo : Honda Civic (ABC1D23, 2019)
Status  : FINALIZADA
Itens:
  - Troca de óleo (sintético)                       R$ 305,00
  - 1x Filtro de óleo                                R$ 35,00
  - Revisão completa                                R$ 225,00
---------------------------------------------
Valor bruto: R$ 565,00
Valor final: R$ 508,50
```

O cliente Maria é VIP, por isso o valor final sai com 10% de desconto em cima
do bruto.

## Possíveis melhorias

Coisas que ainda dava pra fazer, mas deixei de fora pra não estourar o
escopo: persistência em arquivo/banco, uma camada de API REST por cima
(Spring Boot), histórico de ordens por cliente com filtro por período.
