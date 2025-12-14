package Classes;

import Interfaces.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
@Qualifier("chocosyrup")
public class ChocolateSyrup implements Syrup {
    @Override
    public String getSyrupType()
    {
        return "Chocolate Syrup";
    }
}
