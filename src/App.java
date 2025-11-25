import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        String nome;
        String sexo;
        
        char option;

        List<Pessoa> grupoMasculino = new ArrayList<>();
        List<Pessoa> grupoFeminino = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("Nome: ");
            nome = scanner.nextLine();
            System.out.println("Sexo (M/F): ");
            sexo = scanner.nextLine();
            

            Pessoa pessoa = new Pessoa(nome, sexo);

            if (sexo.equalsIgnoreCase("M")) {
                grupoMasculino.add(pessoa);
            } else if (sexo.equalsIgnoreCase("F")) {
                grupoFeminino.add(pessoa);
            } else {
                System.out.println("Sexo inválido. Pessoa não adicionada a nenhum grupo.");
            }

            System.out.println("Deseja continuar? (S/N): ");
            option = scanner.nextLine().charAt(0);
            
        } while (option == 'S' || option == 's');
        
        scanner.close();

        System.out.println("\n=== GRUPOS ===");

        System.out.println("Grupo Masculino:");
        for (Pessoa p : grupoMasculino) {
            System.out.println("- " + p.getNome());
        }

        System.out.println("Grupo Feminino:");
        for (Pessoa p : grupoFeminino) {
            System.out.println("- " + p.getNome());
        }
    }
}
