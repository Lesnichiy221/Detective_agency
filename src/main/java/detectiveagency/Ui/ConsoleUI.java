package detectiveagency.Ui;

import detectiveagency.Services.InvestigationManager;
import detectiveagency.abstracts.AbstractDetective;
import detectiveagency.patterns.singleton.CaseDatabase;
import detectiveagency.entities.*;

import java.util.Scanner;
import java.util.List;

public class ConsoleUI {
    private final Scanner scanner = new Scanner(System.in);
    private final InvestigationManager manager;
    private final CaseDatabase database;
    private final List<AbstractDetective> detectives;

    // Внешние зависимости передаются через конструктор (инъекция)
    public ConsoleUI(InvestigationManager manager,
                     CaseDatabase database,
                     List<AbstractDetective> detectives) {
        this.manager = manager;
        this.database = database;
        this.detectives = detectives;
    }

    public void start() {
        System.out.println(" ДОБРО ПОЖАЛОВАТЬ В ДЕТЕКТИВНОЕ АГЕНТСТВО \"KSB INVESTIGATION\"!");

        while (true) {
            showMenu();
            int choice = getChoice();

            switch (choice) {
                case 1 -> createCase();
                case 2 -> assignDetective();
                case 3 -> addEvidence();
                case 4 -> generateReport();
                case 5 -> closeCase();
                case 6 -> database.printAllCases();
                case 0 -> {
                    System.out.println("Выход из системы. До свидания!");
                    return;
                }
                default -> System.out.println(" Неверный выбор.");
            }
            System.out.println();
        }
    }

    private void showMenu() {
        System.out.println("=== МЕНЮ УПРАВЛЕНИЯ ===");
        System.out.println("1.  Создать дело");
        System.out.println("2.  Назначить детектива");
        System.out.println("3.  Добавить улику");
        System.out.println("4.  Сгенерировать отчёт");
        System.out.println("5.  Закрыть дело");
        System.out.println("6.  Просмотреть все дела");
        System.out.println("0.  Выход");
        System.out.print("Выберите действие: ");
    }

    private int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void createCase() {
        System.out.print("ID дела: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Название: ");
        String name = scanner.nextLine();

        System.out.print("Описание: ");
        String desc = scanner.nextLine();

        System.out.print("Дата: ");
        String date = scanner.nextLine();

        System.out.print("Имя клиента: ");
        String clientName = scanner.nextLine();

        System.out.print("Email клиента: ");
        String clientEmail = scanner.nextLine();

        Client client = new Client(clientName, clientEmail);
        Case c = new Case(id, name, desc, date, null, client);
        database.addCase(c);
        System.out.println(" Дело создано.");
    }

    private void assignDetective() {
        System.out.print("ID дела: ");
        int id = Integer.parseInt(scanner.nextLine());
        Case c = findCaseById(id);
        if (c == null) return;

        System.out.println("Доступные детективы:");
        for (int i = 0; i < detectives.size(); i++) {
            AbstractDetective d = detectives.get(i);
            String status = (d.getAssignedCase() == null) ? "свободен" : "занят";
            System.out.printf("%d. %s (%s)\n", i + 1, d.getName(), status);
        }

        System.out.print("Выберите: ");
        int idx = Integer.parseInt(scanner.nextLine()) - 1;
        if (idx < 0 || idx >= detectives.size()) {
            System.out.println(" Ошибка выбора.");
            return;
        }

        AbstractDetective det = detectives.get(idx);
        manager.assignDetectiveToCase(c, det);
        System.out.println(" Назначен: " + det.getName());
    }

    private void addEvidence() {
        System.out.print("ID дела: ");
        int id = Integer.parseInt(scanner.nextLine());
        Case c = findCaseById(id);
        if (c == null) return;

        System.out.print("Описание улики: ");
        String desc = scanner.nextLine();

        System.out.print("Тип: ");
        String type = scanner.nextLine();

        System.out.print("Важность (1-10): ");
        int imp = Integer.parseInt(scanner.nextLine());

        Evidence e = new Evidence(desc, type, imp);
        manager.addEvidenceToCase(c, e);
        System.out.println(" Улика добавлена.");
    }

    private void generateReport() {
        System.out.print("ID дела: ");
        int id = Integer.parseInt(scanner.nextLine());
        Case c = findCaseById(id);
        if (c == null) return;

        System.out.println("\n ОТЧЁТ:\n" + manager.generateCaseReport(c));
    }

    private void closeCase() {
        System.out.print("ID дела: ");
        int id = Integer.parseInt(scanner.nextLine());
        Case c = findCaseById(id);
        if (c == null) return;

        c.setStatus("закрыто");
        System.out.println(" Дело закрыто.");
    }

    private Case findCaseById(int id) {
        return database.getAllCases().stream()
                .filter(c -> c.getCaseId() == id)
                .findFirst()
                .orElse(null);
    }
}
