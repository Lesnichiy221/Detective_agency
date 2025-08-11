package detectiveagency.interfaces;

import detectiveagency.abstracts.AbstractDetective;
import detectiveagency.entities.Case;
import detectiveagency.entities.Detective;
import detectiveagency.entities.Evidence;

public interface InvestigationService {
    void assignDetectiveToCase(Case investigationCase, AbstractDetective detective);
    void addEvidenceToCase(Case investigationCase, Evidence evidence);
    String generateCaseReport(Case investigationCase);
}