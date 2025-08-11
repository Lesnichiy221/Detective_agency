package detectiveagency.patterns.observer;

import detectiveagency.entities.Case;

public class Client implements CaseObserver {
    private String name;
    private String email;

    public Client(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Этот метод вызывается, когда дело обновляется
    @Override
    public void update(Case c) {
        System.out.println(" УВЕДОМЛЕНИЕ ДЛЯ КЛИЕНТА:");
        System.out.println("Уважаемый " + name + " (" + email + ")");
        System.out.println("Статус дела '" + c.getCaseName() + "' изменён!");
        System.out.println("Новый статус: " + c.getStatus());
        System.out.println("Дата обновления: " + java.time.LocalDate.now());
        System.out.println("----------------------------");
    }

    // Геттеры (по желанию)
    public String getName() { return name; }
    public String getEmail() { return email; }
}
