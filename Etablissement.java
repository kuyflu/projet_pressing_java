 /*
 * Lavielle Thibaud
 * Brogné Aël
 * Groupe FB
 * 04/12/2026
 * encapsulation, héritage, polymorphisme, constantes
 */
package tppressing;

import java.time.LocalDateTime;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;

public class Etablissement {
    private String nom;
    private int nbreClients, nbreDepots;
    private Client[] tabClients;
    private Depot[] tabDepots;
    private double[][] tabTarifs;
    private static final int MAX_CLIENTS = 10, MAX_DEPOTS = 50;
    private static final String FICH_CLIENTS = "FichierClient.txt";
    private static final String FICH_DEPOTS = "FichierDepot.txt";
    
    public Etablissement(String nom, double[][] tabTarifs){
        this.nom = nom;
        this.tabTarifs = tabTarifs;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
    }
    
    public void afficher(){
        String[] phases= {"lavage   ", "sechage  ", "detachage", "repassage"};
        System.out.println("Etablissement : " + nom);
        System.out.println("Nombre de clients : " + nbreClients + ", Nombre de depots : " + nbreDepots);
        System.out.println("\t\tA\tB\tC");
        for (int i=0; i<tabTarifs.length; i++){
            System.out.print(phases[i] + "\t");
            for (int j=0; j<tabTarifs[i].length; j++){
                System.out.print(tabTarifs[i][j] + "\t");
            }
            System.out.println();
        }    
    }
    
    public Client ajouter(String nom, String tel, String email){
        if(nbreClients >= MAX_CLIENTS){
            return null;
        }
        Client c = new Client(nom, tel, email);
        int i = nbreClients;
        while(i>0 && tabClients[i-1].placerApres(c)){
            tabClients[i] = tabClients[i-1];
            i--;
        }
        tabClients[i] = c;
        nbreClients++;
        return c;
    }
    
    public Client ajouter(String nom, String tel){
        return ajouter(nom, tel, null);
    }
    
    public Client rechercher(String nom, String tel) {
        Client modele = new Client(nom, tel);
        for (int i = 0; i < nbreClients; i++) {
            if (!tabClients[i].placerApres(modele) && !modele.placerApres(tabClients[i])) {
                return tabClients[i];
            }
        }
        return null;
    }
    public double ajouter(Client client, char categorie, boolean repassage){
        if(nbreDepots >= MAX_DEPOTS){
            return -1;
        }
        Prestation p = new PrestationExpress(categorie, repassage);
        double prix = p.nettoyage(tabTarifs);
        tabDepots[nbreDepots] = new Depot(nbreDepots + 1, client, p, prix, LocalDateTime.now());
        nbreDepots++;
        return prix;
    }
    public double ajouter(Client client, char categorie){
        if(nbreDepots >= MAX_DEPOTS){
            return -1;
        }
        Prestation p = new PrestationStandard(categorie);
        double prix = p.nettoyage(tabTarifs);
        tabDepots[nbreDepots] = new Depot(nbreDepots + 1, client, p, prix, LocalDateTime.now());
        nbreDepots++;
        return prix;
    }
    public double ajouter(Client client, char categorie, int typeTache){
        if(nbreDepots >= MAX_DEPOTS){
            return -1;
        }
        Prestation p = new PrestationIntensive(categorie, typeTache);
        double prix = p.nettoyage(tabTarifs);
        tabDepots[nbreDepots] = new Depot(nbreDepots + 1, client, p, prix, LocalDateTime.now().withSecond(0));
        nbreDepots++;
        return prix;
    }
    public void deposer() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nom du client : ");
        String nom = sc.nextLine();
        System.out.print("Téléphone : ");
        String tel = sc.nextLine();

        Client client = rechercher(nom, tel);
        if (client == null) {                       // nouveau client
            System.out.print("Nouveau client, email (laisser vide si aucun) : ");
            String email = sc.nextLine();
            if (email.equals("")) {
                client = ajouter(nom, tel);
            } else {
                client = ajouter(nom, tel, email);
            }
            if (client == null) {
                System.out.println("Impossible d'ajouter le client : tableau plein.");
                return;
            }
        }
        int choix = -1;
        while (choix != 0) {
            System.out.println("Prestation : 1 express, 2 standard, 3 intensive, 0 terminer");
            choix = Integer.parseInt(sc.nextLine());
            if (choix >= 1 && choix <= 3) {
                System.out.print("Catégorie du vêtement (A, B ou C) : ");
                char categorie = sc.nextLine().toUpperCase().charAt(0);
                double prix = -1;
                if (choix == 1) {
                    System.out.print("Repassage (o/n) : ");
                    boolean repassage = sc.nextLine().equalsIgnoreCase("o");
                    prix = ajouter(client, categorie, repassage);
                } else if (choix == 2) {
                    prix = ajouter(client, categorie);
                } else {
                    System.out.print("Type de tache (1 sueur, 2 vin, 3 graisse, 4 encre) : ");
                    int typeTache = Integer.parseInt(sc.nextLine());
                    prix = ajouter(client, categorie, typeTache);
                }
                if (prix < 0) {
                    System.out.println("Dépôt impossible : tableau plein.");
                } else {
                    System.out.printf("Dépôt enregistré, prix : %.2f €%n", prix);
                }
            }
        }
    }
    public void retirer() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nom du client : ");
        String nom = sc.nextLine();
        System.out.print("Téléphone : ");
        String tel = sc.nextLine();

        Client client = rechercher(nom, tel);
        if (client == null) {
            System.out.println("Client inconnu.");
            return;
        }
        int nb = 0;
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getClient() == client && tabDepots[i].getDateR() == null) {
                System.out.println(tabDepots[i]);
                nb++;
            }
        }
        if (nb == 0) {
            System.out.println("Aucun vêtement à récupérer.");
            return;
        }
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getClient() == client && tabDepots[i].getDateR() == null) {
                tabDepots[i].retirer();
            }
        }
        System.out.println(nb + " vêtement(s) récupéré(s).");
    }
    public void lister(LocalDate dateD){
        for (int i=0; i<nbreDepots; i++){
            if (tabDepots[i].getDateD().equals(dateD)){
                System.out.println(tabDepots[i].toString());
            }
        }
    }
    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin){
        for (int i=0; i<nbreDepots; i++){
            if (tabDepots[i].getClient().getNom().equals(nom) && tabDepots[i].getClient().getTel().equals(tel) && !tabDepots[i].getDateD().isBefore(dateDeb) && !tabDepots[i].getDateD().isAfter(dateFin)){
                System.out.println(tabDepots[i].toString());
            }
        }
    }
    
    
    public void versFichierClients() throws IOException{
        FileWriter fich = new FileWriter(FICH_CLIENTS);
        for( int i=0; i<nbreClients; i++){
            Client c = tabClients[i];
            String line = c.versFichier();
            fich.write(line + System.lineSeparator());
        }
        fich.close();
    }
    public void depuisFichierClients() throws IOException {
        FileReader fich = new FileReader (FICH_CLIENTS) ;
        BufferedReader br = new BufferedReader (fich) ;
        nbreClients = 0 ;
        String ligne = br.readLine() ;
        while ( ligne != null) { 
            String tab[ ] = ligne.split(" : ");
            Client c ;
            if (tab.length==2) {
                c = new Client (tab[0], tab[1]) ;
            } 
            else{ 
                c = new Client (tab[0], tab[1], tab[2]); 
            }
            tabClients [ nbreClients ] = c ;
            nbreClients ++ ;
            ligne = br.readLine();
        }
        br.close();
        fich.close(); 
    } 
    
    public void versFichierDepots() throws IOException{
        FileWriter fich = new FileWriter(FICH_DEPOTS);
        for( int i=0; i<nbreDepots; i++){
            fich.write(tabDepots[i].versFichier() + System.lineSeparator());
        }
        fich.close();
    }
    
    public void depuisFichierDepots() throws IOException {
        FileReader f = new FileReader(FICH_DEPOTS);
        BufferedReader br = new BufferedReader(f);
        nbreDepots = 0;
        String l = br.readLine();
        while (l != null) {
            String[] t1 = l.split(":");
            int num = Integer.parseInt(t1[0].trim());
            LocalDateTime dateD = LocalDateTime.parse(t1[1].trim() + ":" + t1[2].trim());
            String[] tc = br.readLine().split(":");
            Client client = rechercher(tc[0].trim(), tc[1].trim());
            String[] tp = br.readLine().split(":");
            char cat = tp[0].trim().charAt(0);
            double prix = Double.parseDouble(tp[tp.length - 1].trim());
            Prestation p = tp.length == 3 ? new PrestationExpress(cat, Boolean.parseBoolean(tp[1].trim())) : (tp.length == 2 ? new PrestationStandard(cat) : new PrestationIntensive(cat, Integer.parseInt(tp[1].trim())));
            tabDepots[nbreDepots++] = new Depot(num, client, p, prix, dateD);
            l = br.readLine();
        }
        br.close();
        f.close();
    }
}
