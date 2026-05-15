package tp;

public class GestionPaiement {

    public static double effectuerPaiement(double montant, double solde) {

        if (montant <= 0) {
            throw new IllegalArgumentException(
                    "Le montant doit être supérieur à zéro.");
        }

        if (montant > solde) {
            throw new ArithmeticException(
                    "Solde insuffisant.");
        }

        return solde - montant;
    }
}
