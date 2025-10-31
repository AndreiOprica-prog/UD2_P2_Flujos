import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) throws Exception {
        leer("Modulo.txt");
    }

    public static List<Modulo> leer(String fichero) {

        List<Modulo> lista = new ArrayList();

        try (BufferedReader br = new BufferedReader(new FileReader("Modulos.txt"))) {

            while((br.readLine()) != null) {

                String atributos[] = br.readLine().split("\\|");

                Modulo mod = new Modulo(atributos[0], Integer.parseInt(atributos[1]), atributos[2], atributos[3]);

                lista.add(mod);

            }

            for (Modulo x: lista) {
                System.out.println(x);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return lista;

    }
}
