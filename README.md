# delivery-system-java

Sistema de delivery de comida feito em **Java**, rodando no console. Ele simula o fluxo básico de um app de pedidos: cadastro de usuários e restaurantes, cardápio, carrinho de compras e o pedido sendo recebido e aceito pelo restaurante.

> Projeto de estudo para praticar Programação Orientada a Objetos, padrões de projeto e organização em camadas.

---

## Funcionalidades

- **Usuários:** cadastro de clientes (nome e e-mail).
- **Restaurantes:** cadastro com nome, descrição e categoria (`PIZZARIA`, `HAMBUERGUERIA`, `SORVETERIA`, `PASTELARIA`, `GERAL`).
- **Cardápio:** adicionar, remover e listar comidas de cada restaurante.
- **Carrinho:**
  - adicionar comida com quantidade;
  - remover um item inteiro ou apenas uma unidade;
  - limpar o carrinho;
  - calcular o total.
- **Pedidos:**
  - finalizar o pedido a partir do carrinho;
  - o restaurante recebe o pedido e pode **aceitar** ou **cancelar**;
  - status do pedido: `PENDENTE`, `ACEITO` ou `CANCELADO` (um pedido só pode ser respondido uma vez).
- **Notificação:** o restaurante é notificado no console quando chega um novo pedido.

---

## Tecnologias

- Java 21
- Maven
- [Lombok](https://projectlombok.org/) (`@Getter`, `@Setter`, `@Build`, `@RequiredArgsConstructor`, `@AllArgsConstructor`, `@EqualsAndHashCode`)

---

## 🗂️ Estrutura do projeto

```
SystemFood/
├── pom.xml
└── src/main/java/br/com/dio/
    ├── Main.java                      # Ponto de entrada com um exemplo de uso
    ├── domain/
    │   ├── Carrinho.java
    │   ├── Comida.java
    │   ├── ItemCarrinho.java
    │   ├── NotificadorConsole.java    # Implementação de Notificar via console
    │   ├── Pedido.java
    │   ├── Restaurante.java
    │   ├── Usuario.java
    │   ├── enums/
    │   │   ├── Categoria.java
    │   │   └── StatusPedido.java
    │   └── interfaces/
    │       └── Notificar.java
    ├── repostirory/                   # Armazenamento em memória
    │   ├── RestauranteRepository.java
    │   └── UsuarioRepository.java
    └── services/                      # Regras de negócio
        ├── PedidoServices.java
        ├── RestauranteServices.java
        └── UserServices.java
```

### Arquitetura

O projeto é dividido em camadas:

| Camada | Responsabilidade |
|---|---|
| `domain` | Entidades e regras próprias de cada objeto (carrinho, pedido, restaurante...) |
| `repostirory` | Guarda os dados em listas na memória |
| `services` | Orquestra os casos de uso (cadastrar, adicionar comida, finalizar pedido) |

### Conceitos aplicados

- **Builder** em `Restaurante` e `Usuario`, com validação dos campos obrigatórios.
- **Interface e polimorfismo:** `Notificar` permite trocar a forma de notificar (hoje console, amanhã e-mail ou push) sem mexer em `PedidoServices`.
- **Injeção de dependência** pelo construtor nos serviços.
- **Enums** para categoria e status do pedido.
- **Encapsulamento:** listas devolvidas de forma imutável (`List.copyOf`, `Collections.unmodifiableList`).
- **Streams e `Optional`** na busca e agrupamento de restaurantes.

---

## ▶️ Como executar

### Pré-requisitos

- [JDK 21](https://adoptium.net/) ou superior
- [Maven](https://maven.apache.org/) (opcional, caso use uma IDE)

### Pela IDE (recomendado)

1. Clone o repositório:
   ```bash
   git clone https://github.com/DavidDomingos562/SystemFood.git
   ```
2. Abra a pasta no IntelliJ IDEA.
3. Ative o processamento de anotações (*Annotation Processing*) para o Lombok funcionar.
4. Execute a classe `br.com.dio.Main`.

### Pelo terminal

```bash
git clone https://github.com/DavidDomingos562/SystemFood.git
cd SystemFood
mvn compile
java -cp target/classes br.com.dio.Main
```

---

## 💡 Exemplo de uso

O `Main` já traz um fluxo completo de demonstração:

```java
// Cadastra usuários e restaurantes
Usuario marissol = usuarioServices.cadastrarUsuario("Marissol", "marissol12@gmail.com");
Restaurante valPizzaria = restauranteServices.cadastrarRestaurante(
        "Pizzaria do Val", "A melhor pizzaria do cariri", Categoria.PIZZARIA);

// Adiciona comidas ao cardápio (1 = id do restaurante)
Comida calabresa = restauranteServices.adicionarComida(1,
        new Comida("Pizza de Calabresa", "Massa Artesanal com cheddar", 59.99));

// Monta o carrinho e finaliza o pedido
Carrinho carrinho = new Carrinho();
carrinho.adicionarComida(calabresa, 2);
Pedido pedido = pedidoServices.finalizarPedido(marissol, carrinho);

// O restaurante aceita e confere os pedidos recebidos
valPizzaria.aceitar(pedido);
valPizzaria.verPedidosRecebidos();
```

---

## 🚧 Próximos passos

- [ ] Impedir que o carrinho misture comidas de restaurantes diferentes
- [ ] Menu interativo no console (com `Scanner`)
- [ ] Persistência em banco de dados (JDBC ou JPA)
- [ ] Testes unitários com JUnit
- [ ] Novas formas de notificação (e-mail, push)
- [ ] Transformar em API REST com Spring Boot

---

## 👤 Autor

**David Domingos**
[github.com/DavidDomingos562](https://github.com/DavidDomingos562)
