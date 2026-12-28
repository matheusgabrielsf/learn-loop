# Learn Loop 🔁

Plataforma de flashcards para aprender inglês de forma contínua, com palavras, frases e dicas organizadas em níveis. O projeto também é um laboratório para praticar Java do zero.

> Projeto em desenvolvimento. O site é, por enquanto, um protótipo visual, e a parte em Java é o modelo de dados e um programa de terminal.

## Ideia

- Flashcards de **palavras**, **frases** e **dicas**
- Três níveis: **iniciante**, **intermediário** e **avançado**
- Estudo curto e diário: vire o card, tente lembrar e marque o que já aprendeu
- Conquistas para acompanhar o progresso

## Tecnologias

- Java (JDK) para o modelo e a lógica
- HTML, CSS e JavaScript para o protótipo do site
- Git e GitHub para versionamento

## Estrutura

```
learn-loop/
├── src/
│   ├── App.java
│   ├── Card.java
│   ├── CardType.java
│   ├── Level.java
│   ├── Playground.java
│   ├── Vocabulary.java
│   └── Word.java
├── web/
│   └── index.html
├── lib/
├── .gitignore
└── README.md
```

| Arquivo | O que faz |
|---|---|
| `Card` | Modelo de um flashcard: frente, verso, tipo e nível |
| `CardType` | Tipos de card: `WORD`, `PHRASE` e `TIP` |
| `Level` | Níveis: `BEGINNER`, `INTERMEDIATE` e `ADVANCED` |
| `Word` e `Vocabulary` | Primeira versão do vocabulário, que será migrada para `Card` |
| `App` | Menu interativo no terminal para cadastrar, listar e traduzir palavras |
| `Playground` | Arquivo de testes rápidos do modelo |
| `web/index.html` | Protótipo do site, com tema escuro, abas por nível, cards virando e conquistas |

## Como rodar

### Programa em Java

Pré-requisito: JDK instalado (confira com `java -version` e `javac -version`).

No VS Code, abra `src/App.java` e clique em **Run** acima do método `main`.

Ou pelo terminal, na raiz do projeto (PowerShell):

```powershell
javac -d bin (Get-ChildItem src -Filter *.java).FullName
java -cp bin App
```

### Site

Abra o arquivo `web/index.html` no navegador:

```powershell
start web\index.html
```

## Roadmap

- [x] Ambiente configurado e repositório criado
- [x] Menu interativo no terminal
- [x] Modelo `Card` com `CardType` e `Level`
- [x] Protótipo visual do site
- [ ] Gerenciador de cards com filtro por nível e tipo
- [ ] Modo estudo no terminal
- [ ] Salvar os cards em arquivo
- [ ] Repetição espaçada
- [ ] Back end com Spring Boot, banco de dados e API
- [ ] Conectar o site ao back end

## Autor

Matheus Gabriel ([@matheusgabrielsf](https://github.com/matheusgabrielsf))
