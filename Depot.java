/*
 * Lavielle Thibaud
 * Brogné Aël
 * Groupe FB
 * 18/11/2026
 * encapsulation, héritage, polymorphisme, constantes
 */
package tppressing;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Depot {
    private int num;
    private Client client;
    private Prestation prest;
    private double prix;
    private LocalDateTime dateD;
    private LocalDateTime dateR;
    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD){
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
    }
    public String toString(){
        return "Depot " + num + " : " + client + ", " + prest + ", prix : " + prix + "euros, depose le " + dateD + ", recupere le " + dateR;
    }
    public void retirer() {
        dateR = LocalDateTime.now();
    }
    public Client getClient() {
        return client;
    }
    public LocalDateTime getDateR() {
        return dateR;
    }
    public LocalDate getDateD() {
        return dateD.toLocalDate();
    }
       
    public String versFichier(){
        String cStr = (client != null) ? client.versFichier2() : "";
        String pStr = (prest != null) ? prest.versFichier() : "";
        if (dateR!=null){
            return num + " : " + dateD + " : " + dateR + System.lineSeparator() + cStr + System.lineSeparator() + pStr + " : " + prix;
        }
        else{
            return num + " : " + dateD + System.lineSeparator() + cStr + System.lineSeparator() + pStr + " : " + prix;
        }
    }
}
