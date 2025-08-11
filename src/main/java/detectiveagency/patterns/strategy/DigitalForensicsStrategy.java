package detectiveagency.patterns.strategy;

import detectiveagency.entities.Case;

public class DigitalForensicsStrategy implements InvestigationStrategy {
    @Override
    public void investigate(Case c) {
        System.out.println("💻 [Цифровая экспертиза] Анализирую логи сервера по делу: " + c.getCaseName());
    }
}
