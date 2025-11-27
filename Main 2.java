import java.util.*;

class VacancyRequest {
    boolean approved;
    public void submit() { System.out.println("Заявка создана."); }
    public void approve() { approved = true; System.out.println("Заявка утверждена."); }
    public void reject() { approved = false; System.out.println("Заявка отклонена."); }
}

class Candidate {
    String name;
    boolean hrInterviewPassed;
    boolean techInterviewPassed;
    public Candidate(String name) { this.name = name; }
    public void apply() { System.out.println("Кандидат " + name + " подал заявку."); }
    public void reject() { System.out.println("Кандидат " + name + ": отказ."); }
    public void confirmOffer() { System.out.println("Кандидат " + name + " подтвердил оффер."); }
}

class HRDepartment {
    public boolean checkVacancy(boolean ok) { System.out.println("HR проверяет заявку..."); return ok; }
    public boolean checkCandidate(Candidate c) { boolean pass = new Random().nextBoolean(); System.out.println("HR проверил анкету " + c.name + " → " + (pass ? "подходит" : "не подходит")); return pass; }
    public boolean conductHRInterview(Candidate c) { boolean pass = new Random().nextBoolean(); c.hrInterviewPassed = pass; System.out.println("HR интервью → " + (pass ? "успех" : "провал")); return pass; }
    public void notifyIT() { System.out.println("HR уведомил IT."); }
}

class DepartmentHead {
    public boolean conductTechInterview(Candidate c) { boolean pass = new Random().nextBoolean(); c.techInterviewPassed = pass; System.out.println("Техническое интервью → " + (pass ? "успех" : "провал")); return pass; }
}

class ITDepartment {
    public void setupWorkplace() { System.out.println("IT настроил рабочее место."); }
}

class CompanyDatabase {
    public void addEmployee(Candidate c) { System.out.println("Добавлен сотрудник: " + c.name); }
}

class Venue {
    boolean available = true;
    String name;
    public Venue(String name) { this.name = name; }
    public boolean checkAvailability() { System.out.println("Проверка доступности площадки..."); return available; }
    public void book() { available = false; System.out.println("Площадка забронирована."); }
}

class PaymentGateway {
    public boolean processPayment(double amount) { boolean ok = new Random().nextBoolean(); System.out.println("Платёж " + amount + " → " + (ok ? "успешен" : "отклонён")); return ok; }
}

class Admin {
    public List<String> prepareTasks() { System.out.println("Администратор формирует задачи..."); return Arrays.asList("Декорации", "Еда", "Оборудование"); }
    public void receiveReport() { System.out.println("Администратор получил отчёт."); }
}

class Contractor {
    public void completeTask(String task) { System.out.println("Подрядчик выполнил: " + task); }
}

class Manager {
    public void receiveFinalReport() { System.out.println("Менеджер получил итоговый отчёт."); }
}

public class Main {
    public static void main(String[] args) {

        VacancyRequest request = new VacancyRequest();
        HRDepartment hr = new HRDepartment();
        DepartmentHead head = new DepartmentHead();
        CompanyDatabase db = new CompanyDatabase();
        ITDepartment it = new ITDepartment();

        request.submit();
        boolean ok = hr.checkVacancy(true);
        if (!ok) { request.reject(); return; }
        request.approve();

        Candidate c = new Candidate("Alibek");
        c.apply();

        boolean passForm = hr.checkCandidate(c);
        if (!passForm) { c.reject(); return; }

        boolean passHR = hr.conductHRInterview(c);
        if (!passHR) { c.reject(); return; }

        boolean passTech = head.conductTechInterview(c);
        if (!passTech) { c.reject(); return; }

        c.confirmOffer();
        db.addEmployee(c);
        hr.notifyIT();
        it.setupWorkplace();

        System.out.println("\n--- БРОНИРОВАНИЕ МЕРОПРИЯТИЯ ---\n");

        Venue venue = new Venue("Grand Hall");
        PaymentGateway pg = new PaymentGateway();
        Admin admin = new Admin();
        Contractor contractor = new Contractor();
        Manager manager = new Manager();

        System.out.println("Клиент запрашивает площадку...");

        if (!venue.checkAvailability()) {
            System.out.println("Площадка недоступна. Предложить другую.");
            return;
        }

        System.out.println("Площадка доступна. Отправка стоимости.");

        boolean pay = pg.processPayment(50000);
        if (!pay) {
            System.out.println("Ошибка платежа. Повторить.");
            return;
        }

        venue.book();
        System.out.println("Бронирование подтверждено.");

        List<String> tasks = admin.prepareTasks();
        for (String t : tasks) contractor.completeTask(t);

        admin.receiveReport();
        manager.receiveFinalReport();

        System.out.println("Система завершила процесс.");
    }
}
