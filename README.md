#  FipeTable — Consulta de Veículos via Tabela FIPE

Sistema em **Java (Spring Boot)** para consulta de preços de veículos com base na Tabela FIPE, permitindo buscar marca, modelo, ano e valor de mercado a partir do código do modelo informado pelo usuário.

##  Sobre o Projeto

Este projeto consome a API da Tabela FIPE para consultar informações de veículos. O usuário informa o código do modelo pelo console, e o sistema retorna os dados do veículo (modelo, marca, ano e preço). A aplicação é construída com Spring Boot e utiliza `CommandLineRunner` para executar a interação via terminal assim que a aplicação é iniciada.

##  Funcionalidades

-  Consulta de veículos por código do modelo
-  Integração com API externa (Tabela FIPE)
-  Conversão dos dados retornados pela API para objetos do domínio
-  Interação via menu no console
-  Exibição formatada dos dados: modelo, marca, ano e preço

##  Estrutura do Projeto

```
fipetable/
└── src/main/java/br/com/fipetable/
    ├── Model/
    │   ├── BrandData.java          # Representa os dados da marca do veículo
    │   ├── ModelData.java          # Representa os dados do modelo do veículo
    │   └── VehicleData.java        # Representa os dados de valores/preço do veículo
    ├── Service/
    │   ├── ApiConsumption.java     # Responsável por consumir a API da Tabela FIPE
    │   ├── DataConvert.java        # Converte os dados da API para os objetos do domínio
    │   └── IDataConvert.java       # Interface do contrato de conversão de dados
    ├── UserInteraction/
    │   └── Menu.java                # Menu de interação com o usuário via console
    └── FipetableApplication.java   # Classe principal (Spring Boot)
```

### Classes

| Classe | Responsabilidade |
|---|---|
| `FipetableApplication` | Ponto de entrada da aplicação Spring Boot; inicia o menu via `CommandLineRunner` |
| `Menu` | Interface via console (entrada de dados e exibição dos resultados) |
| `ApiConsumption` | Realiza as requisições à API da Tabela FIPE |
| `DataConvert` | Converte a resposta da API nos objetos `ModelData`, `BrandData` e `VehicleData` |
| `IDataConvert` | Interface que define o contrato de conversão de dados |
| `ModelData` | Modela as informações do modelo do veículo |
| `BrandData` | Modela as informações da marca do veículo |
| `VehicleData` | Modela as informações do veículo |

##  Como Executar

### Pré-requisitos

- [JDK 17+](https://www.oracle.com/java/technologies/downloads/) instalado
- [Maven](https://maven.apache.org/download.cgi) instalado (ou uso do Maven Wrapper incluso no projeto)
- Terminal ou IDE de sua preferência (IntelliJ, Eclipse, VS Code)

### Passos

```bash
# Clone o repositório
git clone https://github.com/seu-usuario/fipetable.git
cd fipetable

# Compile o projeto
./mvnw clean install

# Execute o programa
./mvnw spring-boot:run
```

##  Exemplo de Uso

```
Digite o veículo que deseja buscar: Carro, moto, caminhão
Digite o código da marca do veículo escolhido: 56
Digite o nome do veículo que deseja buscar: corolla
Digite o código do modelo para consultar valores: 2232

Modelo: Corolla XLi 1.6 16V 110cv Mec.
Marca: Toyota
Ano do modelo: 2007
Preço: R$ 37.140,00

Modelo: Corolla XLi 1.6 16V 110cv Mec.
Marca: Toyota
Ano do modelo: 2006
Preço: R$ 36.234,00
```

##  Tecnologias Utilizadas

- **Java** (Spring Boot, POO, Streams, Lambda)
- **Maven** (gerenciamento de dependências e build)
- **API REST** (consumo da Tabela FIPE)

##  Licença

Este projeto está sob a licença MIT. Sinta-se livre para usar, modificar e distribuir.

---

Desenvolvido como projeto de estudo em Java
