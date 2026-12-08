package tn.esprit.autoloc.autolocapi.exception;

public class MultipleChoicesException extends RuntimeException {

    public MultipleChoicesException(String ressource, String attribut, Object valeur) {
        super("Plusieurs résultats pour " + ressource + " avec " + attribut + ": " + valeur);
    }
}
