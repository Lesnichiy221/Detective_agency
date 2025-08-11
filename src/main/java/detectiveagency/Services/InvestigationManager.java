package detectiveagency.Services;

import detectiveagency.abstracts.AbstractDetective;
import detectiveagency.entities.Case;
import detectiveagency.entities.Detective;
import detectiveagency.entities.Evidence;
import detectiveagency.interfaces.InvestigationService;

public class InvestigationManager implements InvestigationService {


    @Override
    public void assignDetectiveToCase(Case c, AbstractDetective detective) {
        c.setAssignedDetective(detective);
    }

    @Override
    public void addEvidenceToCase(Case investigationCase, Evidence evidence) {
        if (investigationCase.getEvidenceList() != null && evidence != null) {
            investigationCase.getEvidenceList().add(evidence);
        }
    }

    @Override
    public String generateCaseReport(Case investigationCase) {
        StringBuilder report = new StringBuilder();
        report.append("--- ОТЧЁТ ПО ДЕЛУ ---\n");
        report.append("ID: ").append(investigationCase.getCaseId()).append("\n");
        report.append("Название: ").append(investigationCase.getCaseName()).append("\n");
        report.append("Клиент: ").append(investigationCase.getClient()).append("\n");

        AbstractDetective detective = investigationCase.getAssignedDetective();
        if (detective != null) {
            report.append("Детектив: ").append(detective.getName())
                    .append(" (опыт: ").append(detective.getExperence()).append(" лет)\n");
        } else {
            report.append("Детектив: не назначен\n");
        }

        report.append("Улики:\n");
        if (investigationCase.getEvidenceList().isEmpty()) {
            report.append("  Пока нет\n");
        } else {
            int num = 1;
            for (Evidence e : investigationCase.getEvidenceList()) {
                report.append("  ").append(num++).append(". ")
                        .append(e.getDescription())
                        .append(" (важность: ").append(e.getImportance()).append(")\n");
            }
        }
        report.append("---------------------\n");

        return report.toString();
    }


}
