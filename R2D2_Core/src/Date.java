public class Date {
    int annee;
    int mois;
    int jour;

    Date(String date){
        String[] morceau = date.split("-");
        this.annee = Integer.parseInt(morceau[0]);
        this.mois = Integer.parseInt(morceau[1]);
        this.jour = Integer.parseInt(morceau[2]);
    }

    @Override
    public String toString() {
        return "année : " + annee + " mois : " + mois + " jours : " + jour;
    }

    boolean estBissextile(){
        return (annee % 4 == 0 && annee % 100 != 0 || (annee % 400 == 0));
    }

    int joursDansMois(){
        switch (mois){
            case 1:
                return 31;
            case 2:
                if (estBissextile())
                    return 29;

                else
                    return 28;
            case 3:
                return 31;
            case 4:
                return 30;
            case 5:
                return 31;
            case 6:
                return 30;
            case 7:
                return 31;
            case 8:
                return 31;
            case 9:
                return 30;
            case 10:
                return 31;
            case 11:
                return 30;
            case 12:
                return 31;
            default:
                System.out.println("Veuillez ressayer avec un mois se situant entre 1-12");
                break;


        }
        return 0;
    }

    int jourDeSemaine(){
        int[] jours = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int[] biss = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        int decalage = 3;
        int joursTotal = 0;
        int anneeDepart = 1970;
        int moisDepart = 1;
        int jourDepart = jour;
        int coeff = (anneeDepart < annee) ? 1 : -1;

        // TODO: ajouter au nb de jours total, les mois et les jours jusqu'à la cible

        while (anneeDepart != annee){
            if (estBissextile())
                joursTotal += 366;

            else
                joursTotal += 365;

            anneeDepart += coeff;
        }

        for (int i = 0; i < mois - 1; i++){
            if (estBissextile())
                joursTotal += biss[i];

            else
                joursTotal += jours[i];
        }

        joursTotal += jour - 1;

        for (int i = 0; i < joursTotal % 7; i++){
            decalage += coeff;
            decalage = (decalage > 6) ? 0 : (decalage < 0) ? 6 : decalage;
        }

        return decalage;
    }
}