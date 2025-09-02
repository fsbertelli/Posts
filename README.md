# Posts App

Bem-vindo ao Posts App!  
Este é um aplicativo Android feito com carinho usando Kotlin e Jetpack Compose, onde você pode navegar por uma lista de posts e ver detalhes de cada um deles.
A API utilizada neste projeto é a https://jsonplaceholder.typicode.com/, que fornece dados fictícios para testes e prototipagem de aplicações.

## O que você encontra aqui

- Lista de posts vinda de uma API REST
- Visualização dos detalhes de cada post
- Estados de carregamento, erro e sucesso bem tratados

## Tecnologias usadas

- Kotlin
- Jetpack Compose
- Retrofit
- StateFlow
- Material 3

## Como rodar

1. Clone este repositório
2. Abra no Android Studio
3. Execute em um emulador ou dispositivo físico

## Estrutura do projeto

- `data/`: Contém os modelos de dados, repositórios e a configuração do Retrofit para comunicação com a API.
  - `model/`: Classes que representam os dados da aplicação.
  - `remote/`: Configuração do Retrofit e serviços de API.
- `domain/`: Define as regras de negócio e casos de uso.
  - `usecase/`: Implementação dos casos de uso da aplicação.
- `presentation/`: Responsável pela interface do usuário e lógica de apresentação.
  - `ui/`: Componentes e telas criados com Jetpack Compose.
  - `viewmodel/`: ViewModels para gerenciar o estado da interface.
---

Feito por [fsbertelli](https://github.com/fsbertelli) 🚀
