# Estrutura de Dados e Collections em Java
Este projeto tem como objetivo demonstrar, na prática, o uso das principais estruturas de dados da Java Collections Framework, utilizando objetos personalizados e explorando diferenças de comportamento entre List, Set e Map.

O foco do projeto é aprendizado conceitual, não performance ou aplicação real.

### Objetivos do Projeto

- Entender o funcionamento das principais Collections do Java

- Trabalhar com objetos personalizados dentro das estruturas

- Visualizar diferenças de:

    * Ordem de armazenamento

    - Forma de acesso

    - Comportamento interno

- Aplicar conceitos de:

    - Orientação a Objetos

    - Encapsulamento

    - Construtores

    - Sobrescrita de métodos (toString())

### Estrutura do Projeto \

src/ \
├── Main.java \
└── Usuario.java

---

## Classe < Usuario >

A classe Usuario representa a entidade base do projeto. \
Ela é utilizada como tipo genérico em todas as collections.

### Código

    String nome;
    int idade;

    public Usuario(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    @Override
    public String toString() {
        return "Usuario: { \n --- Nome: '" + nome +
               "' \n --- Idade: '" + idade + "' anos\n";
    }


### Conceitos aplicados

- Construtor com parâmetros \
  Garante que o objeto já nasça com dados válidos.

- Encapsulamento parcial \
  Os atributos são acessados por métodos (getNome, getIdade).

- Sobrescrita de toString() \
  Permite visualizar corretamente os objetos quando impressos ou exibidos em collections.

## Classe < Main >

A classe Main é responsável por instanciar os objetos e demonstrar o uso das collections.


Criação dos Objetos

    Usuario objeto1 = new Usuario("Kaique", 20); 
    Usuario objeto2 = new Usuario("Kamylle", 19); 
    Usuario objeto3 = new Usuario("Neide", 48); 
    Usuario objeto4 = new Usuario("Sergio", 51); 


Cada objeto representa um usuário distinto que será reutilizado nas diferentes estruturas.

## Uso de List
### ArrayList

    List<Usuario> listaDeObjetos1 = new ArrayList<>(); 
    listaDeObjetos1.add(objeto1); 
    listaDeObjetos1.add(objeto2); 
    listaDeObjetos1.add(objeto3); 
    listaDeObjetos1.add(objeto4);


#### Características:

- Mantém a ordem de inserção

- Acesso sequencial

- Boa performance para leitura

### LinkedList

    List<Usuario> listaDeObjetos2 = new LinkedList<>(); 
    listaDeObjetos2.add(objeto1); 
    listaDeObjetos2.add(objeto3); 
    listaDeObjetos2.add(objeto2); 
    listaDeObjetos2.add(objeto4);


#### Características:

- Também mantém a ordem de inserção

- Estrutura baseada em nós encadeados

- Difere internamente do ArrayList

## Uso de Set
### HashSet

    Set<Usuario> conjunto = new HashSet<>(); 
    conjunto.add(objeto1); 
    conjunto.add(objeto2); 
    conjunto.add(objeto3); 
    conjunto.add(objeto4);


#### Características:

- Não garante ordem

- Não permite elementos duplicados

- Baseado em hashCode()

- Acesso rápido aos elementos

## Uso de Map
### HashMap

    Map<Usuario, Integer> mapa = new HashMap<>(); 
    mapa.put(objeto1, 1); 
    mapa.put(objeto2, 2); 
    mapa.put(objeto3, 3); 
    mapa.put(objeto4, 4);


#### Características:

- Estrutura de chave → valor

- Não garante ordem de inserção

- Acesso direto pela chave

- Baseado em hashing

## Neste projeto:

- Chave: objeto Usuario

- Valor: identificador (Integer)

Impressão dos Dados \

    System.out.println("ArrayList:"); 
    System.out.println(listaDeObjetos1);

    System.out.println("\nLinkedList:"); 
    System.out.println(listaDeObjetos2);

    System.out.println("\nHashMap"); 
    System.out.println(mapa);

    System.out.println("\nHashSet:"); 
    System.out.println(conjunto);


A sobrescrita do método toString() na classe Usuario permite que os dados sejam exibidos de forma legível.

### Diferenças Observadas
Estrutura  - 	Ordem	 -  Duplicados -	Forma de Acesso \
ArrayList	- Mantém  -	Permite	Sequencial \
LinkedList	-  Mantém  -	Permite	Sequencial \
HashSet	Não -  mantém  -	Não permite	Por hash \
HashMap	Não -  mantém  -	Chave única	Direto pela chave

## Observação Importante

Este projeto não implementa equals() e hashCode() na classe Usuario.
Isso foi proposital para estudo inicial.

Em projetos reais, esses métodos são obrigatórios quando se utiliza Set e Map com objetos personalizados.
-
# Conclusão

Este projeto consolida os fundamentos de:

- Estruturas de dados

- Java Collections Framework

- Orientação a Objetos

- Comportamento interno de List, Set e Map

Ele serve como base sólida para avançar em:

- Comparators

- Collections ordenadas

- Performance



## Autores

- [@KaiqueDev1](https://www.github.com/KaiqueDev1)


## Stack utilizada


Java

