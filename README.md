
# EvoluTreino

O EvoluTreino é um aplicativo Android desenvolvido para auxiliar no acompanhamento da evolução dos treinos de musculação.

O aplicativo permite cadastrar exercícios, registrar cargas, séries e repetições, consultar o histórico de treinos e acompanhar a evolução do desempenho ao longo do tempo.

Este projeto foi desenvolvido como trabalho final da disciplina de Programação para Dispositivos Móveis (PDM), do curso de Sistemas de Informação da Universidade Federal de Uberlândia (UFU) — Campus Monte Carmelo.

## Funcionalidades

- Organização dos exercícios por grupos musculares;
- Cadastro, edição e exclusão de exercícios;
- Cadastro, edição e exclusão de registros de treino;
- Consulta ao histórico de treinos;
- Cálculo do volume de treino;
- Cálculo da evolução percentual da carga e do volume;
- Armazenamento local dos dados;
- Suporte aos temas claro e escuro.

## Tecnologias utilizadas

- Kotlin;
- Jetpack Compose;
- Material Design 3;
- Room (SQLite);
- Navigation 3;
- ViewModel;
- Flow e StateFlow;
- Corrotinas;
- Git e GitHub.

## Arquitetura

O projeto utiliza a arquitetura MVVM (Model-View-ViewModel), buscando separar a interface gráfica, o gerenciamento de estados e o acesso aos dados.

A estrutura do projeto está organizada nos seguintes pacotes:

```text
com.example.evolutreino
├── data
│   ├── dao
│   ├── database
│   ├── entity
│   └── repository
├── navigation
├── ui
│   ├── screens
│   └── theme
├── util
└── viewmodel
```

- **Data:** entidades, banco de dados, DAOs e Repository.
- **Navigation:** gerenciamento das rotas e navegação entre telas.
- **UI:** telas e identidade visual do aplicativo.
- **Util:** funções responsáveis pelos cálculos de desempenho.
- **ViewModel:** gerenciamento dos estados e comunicação entre a interface e o Repository.

## Cálculos de desempenho

### Volume de treino

O volume de treino é calculado multiplicando a carga pela quantidade de séries e repetições.

```
Volume = Carga × Séries × Repetições
```

Por exemplo, um exercício realizado com 40 kg, 3 séries e 10 repetições possui um volume total de 1.200 kg.

### Evolução percentual

A evolução percentual é calculada comparando o registro mais recente com o registro anterior.

```
Evolução (%) = ((Valor atual - Valor anterior) / Valor anterior) × 100
```

Por exemplo, ao aumentar a carga de 40 kg para 50 kg, o usuário apresenta uma evolução de 25%.

Quando não existe um registro anterior ou o valor anterior é zero, a comparação não é realizada.

## Interface

O aplicativo possui uma identidade visual própria, utilizando tons de verde e suporte aos temas claro e escuro.

As principais telas são:

- Tela inicial;
- Lista de exercícios;
- Cadastro e edição de exercícios;
- Histórico de treinos;
- Cadastro e edição de registros.

## Como executar o projeto

1. Clone este repositório.
2. Abra o projeto no Android Studio.
3. Aguarde a sincronização do Gradle e das dependências.
4. Selecione um emulador ou dispositivo Android.
5. Execute o aplicativo utilizando o botão Run.

Não é necessário configurar um banco de dados externo, pois os dados são armazenados localmente utilizando Room.

## Desenvolvedores

- Gabriel Francisco Silva
- Thomas Gabriel Mota Araújo

## Informações acadêmicas

- **Instituição:** Universidade Federal de Uberlândia (UFU)
- **Campus:** Monte Carmelo
- **Curso:** Sistemas de Informação
- **Disciplina:** Programação para Dispositivos Móveis
- **Ano:** 2026

Projeto desenvolvido para fins acadêmicos.
