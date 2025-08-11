package detectiveagency;

import detectiveagency.Services.InvestigationManager;
import detectiveagency.Ui.ConsoleUI;
import detectiveagency.abstracts.AbstractDetective;
import detectiveagency.entities.Case;
import detectiveagency.entities.Detective;
import detectiveagency.entities.Evidence;
import detectiveagency.patterns.factory.DetectiveFactory;
import detectiveagency.patterns.factory.DigitalDetectiveFactory;
import detectiveagency.patterns.factory.SurveillanceFactory;
import detectiveagency.patterns.singleton.CaseDatabase;

import java.util.EventListener;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Сервисы
        InvestigationManager manager = new InvestigationManager();
        CaseDatabase database = CaseDatabase.getInstance();

        // Детективы (можно через фабрики)
        DetectiveFactory digitalFactory = new DigitalDetectiveFactory();
        DetectiveFactory survFactory = new SurveillanceFactory();

        List<AbstractDetective> detectives = List.of(
                digitalFactory.createDetective(),
                survFactory.createDetective()
        );

        // UI
        ConsoleUI ui = new ConsoleUI(manager, database, detectives);
        ui.start();
    }
}
