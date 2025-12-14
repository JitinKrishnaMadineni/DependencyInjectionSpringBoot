package Classes;

import Interfaces.Frosting;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("chocfrost")
public class ChocolateFrosting implements Frosting {
    @Override
    public String getFrostingType()
    {
        return "Chocolate Frosting";
    }
}
