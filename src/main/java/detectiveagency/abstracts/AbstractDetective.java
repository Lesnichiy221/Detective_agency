package detectiveagency.abstracts;

import detectiveagency.entities.Case;
import detectiveagency.patterns.strategy.InvestigationStrategy;

public abstract class AbstractDetective {
    protected String name;
    protected int age;
    protected int experence;
    protected InvestigationStrategy strategy;
    protected Case assignedCase;

    public AbstractDetective(String name, int age, int experence) {
        this.name = name;
        this.age = age;
        this.experence = experence;
    }

    public Case getAssignedCase() {
        return assignedCase;
    }
    public void setAssignedCase(Case assignedCase) {
        this.assignedCase = assignedCase;
    }

    public abstract void investigate();

    public void setStrategy(InvestigationStrategy strategy) {
        this.strategy = strategy;
    }

    public void investigate(Case c) {
        if (strategy != null) {
            strategy.investigate(c);
        } else {
            System.out.println("Нет стратегии расследования.");
        }
    }

    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public int getExperence() {
        return experence;
    }


}
