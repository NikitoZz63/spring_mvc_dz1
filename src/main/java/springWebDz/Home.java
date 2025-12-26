package springWebDz;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
public class Home {

    private String name;

    public Home(String name) {
        this.name = name;
    }
}
