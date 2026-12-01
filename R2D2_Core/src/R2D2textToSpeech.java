/*
Le code pour la fréquence pourrait être amélioré avec un Hashmap
capable de mémoriser quelles lettres on déjà été lus, et si une
lettre a déjà été lu, alors on la mémorise avec comme valeur sa fréquence.
 */

import java.util.Scanner;

public class R2D2textToSpeech {
    private static final double FMIN = 150.0;
    private static final double FMAX = 3000.0;
    private static final String ALPHABET = "AÀBCÇDEÉÈFGHIJKLMNOPQRSTUVWXYZaàâbcçdeéèêëfgh'" +
            "iîïjklmnoôöpqrstuùvwxyz0123456789.;?";
    private static final double FREQUENCY_STEP = (FMAX - FMIN) / ALPHABET.length();
    private static final String VOYELLES = "AÀEÉÈIOUYaàâeéèiîïoôuùy";
    private static final String PONCTUATION = ",;:.?!" ;

    private static final int DUREE_VOYELLE_MS = 100;
    private static final int DUREE_CONSONNE_CHIFFRE_MS = 50;
    private static final int PAUSE_ENTRE_LETTRES_MS = 5;
    private static final int DUREE_ESPACE_MS = 50;
    private static final int DUREE_PONCTUATION_MS = 150;
    private static final int DUREE_SILENCE_FINAL_MS = 200;


    public static void main(String[] args) {
        Essais();

        /*
        double[] bruit = new double[StdAudio.SAMPLE_RATE] ; // durée 1s
        for (int i=0; i<bruit.length ; i++) {
            bruit[i] = -1 + 2 * Math.random();
        }
        StdAudio.play(bruit);
        StdAudio.save("bruit.wav", bruit);
         */
    }

    /**
     * Traduit la chaine fournie en entrée en
     * un tableau d'échantillons représentant le signal audio
     * @param texte le texte à lire
     * @return le tableau des échantillons du signal audio
     */
    private static double[] sonDuTexte(String texte) {
        double nbEchantillion = ((double) dureeDuTexteMs(texte) * StdAudio.SAMPLE_RATE) / 1000;
        double[] son = new double[(int) nbEchantillion];

        int compteur = 0;
        int pointDepart = 0;
        while (compteur < texte.length()){
            double[] sonSymbole = sonDuSymbole(texte.charAt(compteur));
            for (int i = pointDepart; i < sonSymbole.length + pointDepart; i++)
                son[i] = sonSymbole[i - pointDepart];
            pointDepart += sonSymbole.length;
            compteur++;
        }

        return son;
    }

    /**
     * Génère le signal audio associé à un symbole 'prononçable'
     * @param symbole
     * @return le tableau des échantillons du signal audio
     */
    private static double[] sonDuSymbole(char symbole) {
        double nbEchantillion = ((double) dureeSymboleMs(symbole) * StdAudio.SAMPLE_RATE) / 1000;
        double[] son = new double[(int) nbEchantillion];
        for (int i = 0; i < nbEchantillion; i++)
            son[i] = 0.5 * Math.sin(2 * Math.PI * frequence(symbole) * i / StdAudio.SAMPLE_RATE);

        return son;
    }

    /**
     * Calcule la durée audio du symbole en paramètre
     * @param symbole
     * @return durée en ms
     */
    private static int dureeSymboleMs(char symbole) {
        if (VOYELLES.contains(String.valueOf(symbole))) // Vérifie si le caractère est une voyelle
            return DUREE_VOYELLE_MS;

        else if (PONCTUATION.contains(String.valueOf(symbole))) // Vérifie si le caractère est une une ponctuation
            return DUREE_PONCTUATION_MS;

        else if (ALPHABET.contains(String.valueOf(symbole))) // Vérifie si le caractère est un tout autre caractère
            return DUREE_CONSONNE_CHIFFRE_MS;

        else
            return DUREE_ESPACE_MS; // Si aucun cas n'est vrai, alors c'est un espace
    }

    /**
     * Calcule la durée audio du texte en paramètre
     * @param texte
     * @return durée en ms
     */
    private static int dureeDuTexteMs(String texte) {
        char[] chaine = texte.toCharArray();
        int temps = 0;
        for (int i = 0; i < chaine.length; i++)
            temps += dureeSymboleMs(chaine[i]) + PAUSE_ENTRE_LETTRES_MS;

        return temps + DUREE_SILENCE_FINAL_MS;
    }

    /**
     * Calcule la fréquence de la sinusoïde associée au symbole
     * en paramètre.
     * @param symbole
     * @return fréquence associée au symbole, 0 si pas prononçable.
     */
    private static double frequence(char symbole) {
        for (int i = 0; i < ALPHABET.length() - 3; i++){ // Le "-3" évite d'atteindre la ponctuation
            if (symbole == ALPHABET.toCharArray()[i])
                return FREQUENCY_STEP * i + FMIN;
        }

        return 0;
    }

    /**
     * Génère un signal sinusoïdal pur
     * @param frequence
     * @param dureeMs
     * @return tableau des échantillons
     */
    private static double[] sinus(double frequence, int dureeMs) {
        throw new RuntimeException();
    }

    private static void Essais(){
        Scanner myscan = new Scanner(System.in);
        String texte;
        String texte2 = "aaaaa";
        String texte3 = "bbbbb";
        char caractère = 'u';
        String answer;

        System.out.println("Durée du symbole " + caractère + " : " + dureeSymboleMs(caractère) + "ms");
        System.out.println("Durée d'un texte de 5 voyelles : " + dureeDuTexteMs(texte2) + "ms");
        System.out.println("Durée d'un texte de 5 consonnes : " + dureeDuTexteMs(texte3) + "ms");

        System.out.println("Veuillez rentrer un texte qui sera transcrit");
        texte = myscan.nextLine();
        System.out.println("Durée de votre texte : " + dureeDuTexteMs(texte) + "ms");

        // StdAudio.play(sonDuSymbole(caractère));
        StdAudio.play(sonDuTexte(texte));
        System.out.println("Voudriez vous sauvegarder l'audio? oui/non");
        answer = myscan.next();

        if (answer.equals("oui")){
            System.out.println("Quelle nom voulez vous lui donner?");
            answer = myscan.next();
            System.out.println("Quelle type utiliser? .wav/.au/.aif");
            answer += myscan.next();
            StdAudio.save(answer, sonDuTexte(texte));
        }
        else
            System.out.println("C'est pas grave, je t'accepte comme tu es.");
    }

    /*************************************
     * Méthodes pour l'animation de R2D2 *
     *************************************/

    // Vous définirez ici les méthodes nécessaires pour l'animation de R2D2
}