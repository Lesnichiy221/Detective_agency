package detectiveagency.patterns.factory;

import detectiveagency.abstracts.AbstractDetective;
import detectiveagency.entities.Detective;
import detectiveagency.patterns.strategy.DigitalForensicsStrategy;
import detectiveagency.patterns.strategy.SurveillanceStrategy;

public class DigitalDetectiveFactory extends DetectiveFactory {
    @Override
    public AbstractDetective createDetective() {
        Detective d = new Detective("Алексей Цифров", 35, 40);
        d.setStrategy(new DigitalForensicsStrategy());
        return d;
    }
}



