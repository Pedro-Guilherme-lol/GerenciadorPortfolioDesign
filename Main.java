package projetojava;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PortfolioManager manager = new PortfolioManager();

        while (true) {
            System.out.println("\n=== SIMULADOR DE GERENCIADOR DE PORTFÓLIO PROFISSIONAL ===");
            System.out.println("1 - Adicionar projeto");
            System.out.println("2 - Listar projetos");
            System.out.println("3 - Editar projeto");
            System.out.println("4 - Remover projeto");
            System.out.println("5 - Buscar por categoria");
            System.out.println("6 - Sair");
            System.out.print("Escolha: ");

            int op = Integer.parseInt(sc.nextLine());

            if (op == 1) {
                System.out.print("Título: ");
                String title = sc.nextLine();

                System.out.print("Descrição: ");
                String desc = sc.nextLine();

                System.out.print("Categoria: ");
                String cat = sc.nextLine();

                manager.addProject(new Project(title, desc, cat));
                System.out.println("Projeto adicionado!");

            } 
            else if (op == 2) {
                List<Project> list = manager.getProjects();
                System.out.println("\n--- PROJETOS ---");
                for (Project p : list) {
                    System.out.println(p);
                }

            } 
            else if (op == 3) {
                System.out.print("ID do projeto: ");
                int id = Integer.parseInt(sc.nextLine());

                System.out.print("Novo título: ");
                String t = sc.nextLine();

                System.out.print("Nova descrição: ");
                String d = sc.nextLine();

                System.out.print("Nova categoria: ");
                String c = sc.nextLine();

                manager.editProject(id, t, d, c);
                System.out.println("Projeto atualizado!");

            } 
            else if (op == 4) {
                System.out.print("ID do projeto: ");
                int id = Integer.parseInt(sc.nextLine());

                if (manager.removeProject(id)) {
                    System.out.println("Projeto removido.");
                } else {
                    System.out.println("Projeto não encontrado.");
                }

            } 
            else if (op == 5) {
                System.out.print("Categoria: ");
                String cat = sc.nextLine();

                List<Project> result = manager.searchByCategory(cat);
                for (Project p : result) {
                    System.out.println(p);
                }

            } 
            else if (op == 6) {
                System.out.println("Encerrando sistema...");
                break;
            }
        }

        sc.close();
    }
}
