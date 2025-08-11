package detectiveagency.patterns.observer;

import detectiveagency.entities.Case;

public interface CaseObserver {
    void update(Case c);
}
