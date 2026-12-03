// stt : Speech To Text
// c'est ici que l'utilisateur pourra entrer audio de R2D2 qui sera traduit en texte

public class R2D2speechToText {




    /**
     * Calcule le score normalisé de présence de la fréquence
     * dans l'intervalle [debut ; fin]
     * du signal audio représenté par le tableauéchantillons.
     * l'échantillon
     * @param echantillons le tableau des échantillons audio
     * @param debut l'indice de début de l'intervalle à analyser
     * @param fin l'indice de fin de l'intervalle à analyser
     * @param frequence la fréquence à analyser
     * @return le score de présence de la fréquence dans l'intervalle
     */
    private static double scoreFrequence(double[] echantillons, int debut, int fin, double frequence) {
        double sommeCos = 0.0;
        double sommeSin = 0.0;

        for (int i = debut; i < fin; i++) {
            double t = (i - debut) / (double) StdAudio.SAMPLE_RATE;
            double angle = 2.0 * Math.PI * frequence * t;
            sommeCos += echantillons[i] * Math.cos(angle);
            sommeSin += echantillons[i] * Math.sin(angle);
        }

        return Math.sqrt(sommeCos * sommeCos + sommeSin * sommeSin) / (fin - debut);
    }



}




