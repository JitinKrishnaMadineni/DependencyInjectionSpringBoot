package Classes;

import Interfaces.Frosting;
import Interfaces.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {
    private final Frosting frosting;
    private final Syrup syrup;
    public CakeBaker(@Qualifier("strawberryfrosting") Frosting frosting, @Qualifier("strawberrysyrup") Syrup syrup)
    {
        this.frosting = frosting;
        this.syrup = syrup;
    }
    public void bakeCake()
    {
        System.out.println("Cake baked using " + this.frosting.getFrostingType() + " and "
        + this.syrup.getSyrupType());
    }
}
