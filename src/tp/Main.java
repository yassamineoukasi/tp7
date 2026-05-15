package tp;

public class Main {

    public static void main(String[] args) {

        double solde = 1000;
        double montant = 1200;

        try {
            double nouveauSolde = GestionPaiement.effectuerPaiement(montant, solde);
            
            System.out.println("Paiement effectué.");
            
            System.out.println("Nouveau solde : "+ nouveauSolde);
            
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : montant invalide.");
        
        } catch (ArithmeticException e) {
            System.out.println( "Erreur : solde insuffisant.");
        
        } finally {
            System.out.println("Fin de la transaction.");
        }
        
        System.out.println("\n PARTIE 2 ");
        
        GestionMontant.lireMontantLocal("abc");

        GestionMontant.lireMontantLocal("-50");

        
        System.out.println("\n PARTIE 3 ");
        
        try {
            double m = GestionMontant.lireMontantLocal("-20");
            System.out.println("Montant : " + m);
        
        } catch (NumberFormatException e) {
            System.out.println( "Erreur : saisie invalide.");
        
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : montant négatif.");
        }
        
        double[] transactions = {100, 200, 300};
        try {
            double valeur = GestionTransaction.lireTransaction( transactions,5);
            System.out.println( "Transaction : " + valeur);
       
        } catch (
                ArrayIndexOutOfBoundsException e) {
        	
            System.out.println("Erreur : indice invalide.");
        
        } catch (NullPointerException e) {
        	
            System.out.println("Erreur : tableau non initialisé.");
        }
    }  
}