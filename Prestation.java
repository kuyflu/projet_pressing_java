/*
 * Lavielle Thibaud
 * Brogné Aël
 * Groupe FB
 * 04/12/2026
 * encapsulation, héritage, polymorphisme, constantes
 */
package tppressing;

public abstract class Prestation {
    private char categorie;
    //Ne peut pas être abstrait car il permet d'initialiser les attributs qui sont ensuite appelé dans les sous-classes
    public Prestation(char categorie){
        this.categorie = categorie;
    }
    //Ne peut pas être abstrait car elle donne un affichage commun aux sous-classes
    public String toString(){
        return "Categorie : " + categorie;
    }
    //Ne doit pas être abstrait car est commune aux autres classes
    public char getCategorie(){
        return categorie;
    }
    //Doit être abstraite car est modifiée dans les sous-classes
    public double lavage(double [][] tabTarifs){
        return tabTarifs[0][categorie - 'A'];
    }
    //Doit être abstraite car est modifiée dans les sous-classes
    public double sechage(double [][] tabTarifs){
        return tabTarifs[1][categorie - 'A'];
    }
    //Doit être abstraite car est modifiée dans les sous-classes
    public double detachage(double [][] tabTarifs){
        return 0;
    }
    //Doit être abstraite car est modifiée dans les sous-classes
    public double nettoyage(double [][] tabTarifs){
        return lavage(tabTarifs) + sechage(tabTarifs) + detachage(tabTarifs);
    }
    //Doit être abstraite car est modifiée dans les sous-classes
    public String versFichier(){
    return categorie + "";
    }
}
