/*
 * Lavielle Thibaud
 * Brogné Aël
 * Groupe FB
 * 25/11/2026
 * encapsulation, héritage, polymorphisme, constantes
 */
package tppressing;

public class Client {
    private String nom, tel, email;
    public Client(String nom, String tel){
        this.nom = nom;
        this.tel = tel;
    }
    public Client(String nom, String tel, String email){
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    }
     public String getNom(){
        return nom;
    }
    public String getTel(){
        return tel;
    }
    public String toString(){
        return "Nom : " + nom + ", Telephone : " + tel + ", Mail : " + email;
    }
    
    public boolean placerApres(Client autre){
        int t = this.nom.compareTo(autre.nom);
        if (t!=0){
            return t>0;
        }
        return this.tel.compareTo(autre.tel)>0;
    }
    public String versFichier(){
        if(email==null){
            return nom + " : " + tel;
        }
        else{
            return nom + " : " + tel + " : " + email;
        }
    }
    public String versFichier2(){
        return nom + " : " + tel;
    }
}