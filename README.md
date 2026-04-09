# Desafio UML iPhone

Este projeto implementa um desafio de modelagem UML e programação orientada a objetos em Java, baseado no lançamento do iPhone. O objetivo é representar os papéis do iPhone como Reprodutor Musical, Aparelho Telefônico e Navegador na Internet através de interfaces e uma classe que as implementa.

## Diagrama UML

O diagrama UML foi criado utilizando Mermaid e representa as interfaces e a classe IPhone:

```mermaid
classDiagram
    class IPhone {
        +play()
        +pause()
        +stop()
        +nextTrack()
        +previousTrack()
        +call(String number)
        +answer()
        +hangUp()
        +voiceMail()
        +openUrl(String url)
        +refresh()
        +back()
        +forward()
    }
    class MusicPlayer {
        <<interface>>
        +play()
        +pause()
        +stop()
        +nextTrack()
        +previousTrack()
    }
    class Telephone {
        <<interface>>
        +call(String number)
        +answer()
        +hangUp()
        +voiceMail()
    }
    class InternetBrowser {
        <<interface>>
        +openUrl(String url)
        +refresh()
        +back()
        +forward()
    }
    IPhone ..|> MusicPlayer
    IPhone ..|> Telephone
    IPhone ..|> InternetBrowser
```

## Estrutura do Projeto

- `src/`: Pasta contendo os arquivos fonte Java
  - `MusicPlayer.java`: Interface para funcionalidades de reprodutor musical
  - `Telephone.java`: Interface para funcionalidades de aparelho telefônico
  - `InternetBrowser.java`: Interface para funcionalidades de navegador de internet
  - `IPhone.java`: Classe que implementa todas as três interfaces
  - `App.java`: Classe principal para demonstração das funcionalidades

## Como Executar

1. Certifique-se de ter o Java JDK instalado
2. Compile os arquivos: `javac src/*.java`
3. Execute o programa: `java -cp src App`

## Funcionalidades Implementadas

### Reprodutor Musical
- Tocar música
- Pausar música
- Parar música
- Próxima faixa
- Faixa anterior

### Aparelho Telefônico
- Fazer ligação
- Atender chamada
- Desligar chamada
- Correio de voz

### Navegador na Internet
- Abrir URL
- Atualizar página
- Voltar
- Avançar

## Conceitos Aplicados

- Programação Orientada a Objetos (POO)
- Interfaces em Java
- Implementação múltipla de interfaces
- Modelagem UML
- Diagrama de classes
