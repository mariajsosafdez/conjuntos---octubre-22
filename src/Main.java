import sets.Persona;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<Integer>();
        set.add(1);
        set.add(1);
        set.add(2);
        set.add(2);
        System.out.println(set);

        Persona p = new Persona("Juanita","Cantante",19);
        Persona p1 = new Persona("Sofia","No 42",18);
        Set<Persona> personas = new HashSet<>();
        personas.add(p);
        personas.add(p1);

        System.out.println(personas);
        Persona p2 = new Persona("Juan José","Cantante voz kids",18);
        p2.setId(1);
        personas.add(p2);
        System.out.println(personas);
    }
}
