package detectiveagency.entities;

import detectiveagency.patterns.observer.CaseObserver;

public class Client implements CaseObserver {
    private String name;
    private String email;

    public Client(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @Override
    public void update(Case c) {
        System.out.println("\n УВЕДОМЛЕНИЕ ДЛЯ КЛИЕНТА:");
        System.out.println("Уважаемый " + name + " (" + email + ")");
        System.out.println("Ваше дело '" + c.getCaseName() + "' обновлено!");
        System.out.println("Новый статус: " + c.getStatus());
        System.out.println("Дата: " + java.time.LocalDate.now());
        System.out.println("----------------------------");
    }


    public String getName() { return name; }
    public String getEmail() { return email; }
}