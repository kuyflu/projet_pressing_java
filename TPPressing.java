/*
 * Lavielle Thibaud
 * Brogné Aël
 * Groupe FB
 * 06/12/2026
 * encapsulation, héritage, polymorphisme, constantes
 */
package tppressing;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class TPPressing {

    public static void main(String[] args) throws IOException {
        double[][] tarifs = {
            {8.0, 12.0, 14.0},   // Lavage
            {4.20, 4.0, 4.40},   // Séchage
            {4.50, 3.0, 5.25},   // Détachage
            {5.0, 5.0, 8.0}      // Repassage
        };
        Etablissement etab = new Etablissement("Pressing Central", tarifs);
        etab.depuisFichierClients();
        etab.depuisFichierDepots();

        Scanner sc = new Scanner(System.in);
        int choix=-1;
        
        while (choix != 0){
            System.out.println("\n1. Déposer\n2. Retirer\n3. Lister date\n4. Lister client\n0. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            if (choix == 1) {
                etab.deposer();
            } else if (choix == 2) {
                etab.retirer();
            } else if (choix == 3) {
                System.out.print("Date (yyyy-MM-dd) : ");
                etab.lister(LocalDate.parse(sc.nextLine()));
            } else if (choix == 4) {
                System.out.print("Nom : ");
                String nom = sc.nextLine();
                System.out.print("Téléphone : ");
                String tel = sc.nextLine();
                System.out.print("Date début : ");
                LocalDate d1 = LocalDate.parse(sc.nextLine());
                System.out.print("Date fin : ");
                LocalDate d2 = LocalDate.parse(sc.nextLine());
                etab.lister(nom, tel, d1, d2);
            }
        }
        etab.versFichierClients();
        etab.versFichierDepots();
        sc.close();
    }
}