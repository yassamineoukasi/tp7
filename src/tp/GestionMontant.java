package tp;

public class GestionMontant {

    public static double lireMontantLocal(String valeur) {

        try {

            double montant =
                    Double.parseDouble(valeur);

            if (montant < 0) {

                throw new IllegalArgumentException(
                        "Montant négatif interdit.");
            }

            return montant;

        } catch (NumberFormatException e) {

            System.out.println(
                    "Erreur : valeur non numérique.");

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Erreur : montant négatif.");
        }

        return 0;
    }

    public static double lireMontant(String valeur)
            throws NumberFormatException,
            IllegalArgumentException {

        double montant =
                Double.parseDouble(valeur);

        if (montant < 0) {

            throw new IllegalArgumentException(
                    "Montant négatif.");
        }

        return montant;
    }
}