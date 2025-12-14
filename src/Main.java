import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {

        ArrayList<String> employees = new ArrayList<>();

        try (BufferedReader br =
                     new BufferedReader(new FileReader("src/employes.txt"))) {

            String line;
            while ((line = br.readLine()) != null) {
                employees.add(line);
            }

        } catch (IOException e) {
            System.out.println("Error reading file");
            return;
        }

        Collections.sort(employees);

        for (String employee : employees) {
            System.out.println(employee);
        }

        System.out.println();

        Collections.sort(employees, Collections.reverseOrder());

        for (String employee : employees) {
            System.out.println(employee);
        }
    }
}
