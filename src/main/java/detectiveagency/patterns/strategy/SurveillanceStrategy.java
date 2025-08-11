package detectiveagency.patterns.strategy;

import detectiveagency.entities.Case;

public class SurveillanceStrategy implements InvestigationStrategy {
    @Override
    public void investigate(Case c) {
        System.out.println("🔍 [Слежка] Наблюдаю за подозреваемым по делу: " + c.getCaseName());
    }
}
