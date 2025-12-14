package Classes;

import Interfaces.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("strawberrysyrup")
public class StrawberrySyrup implements Syrup {
    public String getSyrupType()
    {
        return "Strawberry Syrup";
    }
}
