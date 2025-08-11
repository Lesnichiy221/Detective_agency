package detectiveagency.patterns.factory;

import detectiveagency.abstracts.AbstractDetective;
import detectiveagency.entities.Detective;
import detectiveagency.patterns.strategy.SurveillanceStrategy;

public class SurveillanceFactory extends DetectiveFactory {
    @Override
    public AbstractDetective createDetective() {
        Detective d = new Detective("Марина Слежкина", 30, 38);
        d.setStrategy(new SurveillanceStrategy());
        return d;
    }
}
