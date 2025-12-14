package Classes;

import Interfaces.Frosting;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("strawberryfrosting")
public class StrawberryFrosting implements Frosting {
    public String getFrostingType()
    {
        return "Strawberry Frosting";
    }
}
