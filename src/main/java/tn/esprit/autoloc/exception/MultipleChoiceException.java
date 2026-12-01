package tn.esprit.autoloc.exception;

public class MultipleChoiceException extends RuntimeException{
    public MultipleChoiceException(String ressource, String field, String value){
        super(ressource + "trouvé plusieur avec le field "+field+" value : " +value+ "'" );
    }
}
