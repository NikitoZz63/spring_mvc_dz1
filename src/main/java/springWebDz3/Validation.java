package springWebDz3;

import org.springframework.stereotype.Component;

@Component
public class Validation {

    public boolean isValide(Contact contact){
        if ((contact.getName().isEmpty()) && (contact.getMessage().isEmpty())) {
            return false;
        }
        return true;
    }

}
