# Loterial - Gerador de Palpites para Loterias

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=android&logoColor=white)
![Room Database](https://img.shields.io/badge/Room_Database-0081CB?style=for-the-badge&logo=sqlite&logoColor=white)

O **Loterial** é um aplicativo Android nativo desenvolvido para gerar palpites aleatórios e otimizados para os principais jogos lotéricos do Brasil (Mega-Sena, Quina, Lotofácil e Timemania). 

## Objetivo do Projeto

Este aplicativo foi criado com dois propósitos principais:
1. **Utilidade Prática:** Ajudar os usuários a gerarem jogos de forma rápida, respeitando as regras matemáticas de cada loteria (como limites de números por aposta e impedimento de números repetidos).
2. **Evolução Técnica:** Servir como um laboratório prático para consolidar conhecimentos em **Desenvolvimento Android**. O projeto evoluiu de uma tela simples para uma aplicação robusta, aplicando conceitos avançados de arquitetura de software, componentização de UI e persistência de dados offline.

## Funcionalidades

* **Múltiplas Loterias:** Suporte para Mega-Sena, Quina, Lotofácil e Timemania.
* **Geração de Múltiplas Apostas:** O usuário pode escolher quantos jogos quer gerar de uma só vez e quantos números deseja em cada jogo.
* **Algoritmo Inteligente:** Utilização da estrutura de dados `Set` para garantir matematicamente que nenhum número se repita no mesmo palpite.
* **Histórico Offline:** Salvamento automático das apostas geradas no banco de dados local do dispositivo.
* **Listagem de Jogos:** Tela dedicada para visualizar os palpites salvos anteriormente, organizados e formatados.

## Tecnologias e Arquitetura

O app foi construído utilizando o que há de mais moderno no ecossistema Android:

* **Linguagem:** [Kotlin](https://kotlinlang.org/)
* **Interface de Usuário (UI):** [Jetpack Compose](https://developer.android.com/jetpack/compose) - UI 100% declarativa, focada na criação de **componentes reutilizáveis** para evitar repetição de código.
* **Navegação:** [Navigation Compose](https://developer.android.com/jetpack/compose/navigation) - Gerenciamento de rotas e fluxo entre as múltiplas telas do aplicativo.
* **Arquitetura MVVM:** - Separação clara entre a lógica de negócio, acesso a dados e interface visual.
* **Gerenciamento de Estado:** Uso de `StateFlow`, `LiveData` e `remember` para garantir que a interface reaja instantaneamente às mudanças de dados.
* **Banco de Dados (Local):** [Room Database](https://developer.android.com/training/data-storage/room) - Implementação de banco de dados SQLite com padrão *Repository* e consultas otimizadas usando *Data Access Objects (DAOs)*.
* **Assincronismo:** [Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) - Para garantir que o acesso ao banco de dados ocorra em *background*, sem travar a interface do usuário.

## Como executar o projeto

1. Clone este repositório:
   git clone https://github.com/ogabrielfagundes/Loterial.git

## Imagens das telas

<p align="center">
  <img src="https://github.com/user-attachments/assets/8ec00128-d949-400f-a40c-1d431add1d85" width="30%" />
  <img src="https://github.com/user-attachments/assets/c0bd2efb-c65e-43da-97df-e0f530514d6c" width="30%" />
  <img src="https://github.com/user-attachments/assets/630c56f6-1dac-40cd-bccc-4ac4849c4669" width="30%" />
</p>   
