import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<String> alumnos = new ArrayList<>();
        alumnos.add("Pepe");
        alumnos.add("Julia");
        alumnos.add("Pedro");
        alumnos.add("Ernesto");
        alumnos.add("Alberto");
        alumnos.add("Maria");
        for (String e: alumnos){
            System.out.println(e);
        }
    }
}
