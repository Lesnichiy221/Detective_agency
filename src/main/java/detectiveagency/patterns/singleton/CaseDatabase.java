package detectiveagency.patterns.singleton;

import detectiveagency.abstracts.AbstractDetective;
import detectiveagency.entities.Case;
import detectiveagency.entities.Client;
import detectiveagency.entities.Evidence;

import java.util.ArrayList;
import java.util.List;

public class CaseDatabase {
    private static CaseDatabase instance;
    private List<Case> cases = new ArrayList<>();

    private CaseDatabase() {}

    public static CaseDatabase getInstance() {
        if (instance == null) {
            instance = new CaseDatabase();
        }
        return instance;
    }

    public void addCase(Case c) {
        cases.add(c);
    }

    public List<Case> getAllCases() {
        return new ArrayList<>(cases); // защитная копия
    }
    public void printAllCases() {
        if (cases.isEmpty()) {
            System.out.println(" База дел пуста.");
            return;
        }

        System.out.println("\n СПИСОК ВСЕХ ДЕЛ:");
        System.out.println("=".repeat(50));

        for (Case c : cases) {
            System.out.println(" ID: " + c.getCaseId());
            System.out.println("   Название: " + c.getCaseName());
            System.out.println("   Описание: " + c.getCaseDescription());
            System.out.println("   Дата открытия: " + c.getCaseDateOpen());
            System.out.println("   Статус: " + c.getStatus());

            AbstractDetective detective = c.getAssignedDetective();
            if (detective != null) {
                System.out.println("   Детектив: " + detective.getName() + " (опыт: " + detective.getExperence() + " лет)");
            } else {
                System.out.println("   Детектив: не назначен");
            }

            Client client = c.getClient();
            if (client != null) {
                System.out.println("   Клиент: " + client.getName() + " (" + client.getEmail() + ")");
            }

            List<Evidence> evidences = c.getEvidenceList();
            System.out.println("   Улики: " + evidences.size() + " шт.");
            for (Evidence e : evidences) {
                System.out.println("     - " + e.getDescription() + " (важность: " + e.getImportance() + ")");
            }

            System.out.println("—".repeat(50));
        }
    }
}
