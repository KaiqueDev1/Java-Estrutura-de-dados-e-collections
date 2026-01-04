import java.util.*;

public class Main {
    public static void main(String[] args) {

        // List
        Usuario objeto1 = new Usuario("Kaique", 20);
        Usuario objeto2 = new Usuario("Kamylle", 19);
        Usuario objeto3 = new Usuario("Neide", 48);
        Usuario objeto4 = new Usuario("Sergio", 51);

        // ArrayList os objetos serão exibidos na ordem como foram adicionados
        List<Usuario> listaDeObjetos1 = new ArrayList<Usuario>();
        listaDeObjetos1.add(objeto1);
        listaDeObjetos1.add(objeto2);
        listaDeObjetos1.add(objeto3);
        listaDeObjetos1.add(objeto4);

        // LinkedList os objetos serão exibidos na ordem como foram adicionados
        List<Usuario> listaDeObjetos2 = new LinkedList<Usuario>();
        listaDeObjetos2.add(objeto1);
        listaDeObjetos2.add(objeto3);
        listaDeObjetos2.add(objeto2);
        listaDeObjetos2.add(objeto4);

        // set
        Set<Usuario> conjunto = new HashSet<Usuario>();
        conjunto.add(objeto1);
        conjunto.add(objeto2);
        conjunto.add(objeto3);
        conjunto.add(objeto4);


        // map - Necessario passar o objeto que ele vai receber e o identificador dele (Integer)
        //  Diferente do list ele vai direto no objeto que esta pesquisando, sem precisar percorrer outros objetos
        Map<Usuario, Integer> mapa = new HashMap<>();
        // Necessario passar o objeto que será armazenado e seu identificador (posição de exibição)
        mapa.put(objeto1, 1);
        mapa.put(objeto2, 2);
        mapa.put(objeto3, 3);
        mapa.put(objeto4, 4);

        System.out.println("ArrayList:");
        System.out.println(listaDeObjetos1);

        System.out.println("\nLinkedList:");
        System.out.println(listaDeObjetos2);

        System.out.println("\nHashMap");
        System.out.println(mapa);

        System.out.println("\nHashSet:");
        System.out.println(conjunto);

    }
}
