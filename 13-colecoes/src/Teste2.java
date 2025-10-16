import java.util.HashSet;
import java.util.Set;

public class Teste2 {
    public static void main(String[] args) {
        Set<Aluno> lista = new HashSet<>();
        lista.add(new Aluno(55896,"Ana Maria","SI"));
        lista.add(new Aluno(10000,"Pedro Henrique","ADM"));
        lista.add(new Aluno(20000,"Beatriz","Engenharia"));
        lista.add(new Aluno(35560,"Ana Maria","ADM"));
        lista.add(new Aluno(45000,"Selmini","SI"));

        lista.forEach(a -> {
            System.out.println(a);
        });



    }
}
