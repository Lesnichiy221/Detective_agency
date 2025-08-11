package detectiveagency.patterns.strategy;

import detectiveagency.entities.Case;

public interface InvestigationStrategy {
    void investigate(Case c);
}
