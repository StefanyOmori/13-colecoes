import java.lang.reflect.Array;
import java.util.*;

public class Teste1 {
    public static void main(String[] args) {
        List<Aluno> lista = new LinkedList<>();
        lista.add(new Aluno(55896,"Ana Maria","SI"));
        lista.add(new Aluno(10000,"Pedro Henrique","ADM"));
        lista.add(new Aluno(20000,"Beatriz","Engenharia"));
        lista.add(new Aluno(35560,"Ana Maria","ADM"));

        lista.forEach(a -> {
            System.out.println(a);
        });
        System.out.println("");

        //ordenação da lista pelo critério do nome
        //lista.sort(Comparator.comparing(Aluno::getNome).reversed());
        lista.sort(Comparator.comparing(Aluno::getNome).thenComparing(Aluno::getRm).thenComparing(Aluno::getCurso));


        lista.forEach(a -> {
            System.out.println(a);
        });

    }
}
