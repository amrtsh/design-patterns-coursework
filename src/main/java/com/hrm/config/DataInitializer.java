package com.hrm.config;

import com.hrm.model.Attendance;
import com.hrm.model.Department;
import com.hrm.model.Employee;
import com.hrm.model.Vacation;
import com.hrm.pattern.SalaryStrategy;
import com.hrm.repository.AttendanceRepository;
import com.hrm.repository.DepartmentRepository;
import com.hrm.repository.EmployeeRepository;
import com.hrm.repository.VacationRepository;
import com.hrm.pattern.EventObserver.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

// Ініціалізатор тестових даних
// Запускається при старті додатку якщо БД порожня
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private VacationRepository vacationRepository;

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Override
    public void run(String... args) {
        // Ініціалізація Observer патерну
        EventManager eventManager = EventManager.getInstance();
        eventManager.subscribe(new LoggingListener());
        eventManager.subscribe(new NotificationListener());

        if (departmentRepository.count() > 0) {
            System.out.println("База вже заповнена — пропускаю ініціалізацію.");
            return;
        }

        System.out.println("Ініціалізація тестових даних...");

        // Створюємо відділи
        Department itDept = departmentRepository.save(new Department("IT відділ", "Розробка та підтримка ПЗ"));
        Department hrDept = departmentRepository.save(new Department("HR відділ", "Управління персоналом"));
        Department finDept = departmentRepository.save(new Department("Фінанси", "Бухгалтерія та фінанси"));
        Department marketingDept = departmentRepository.save(new Department("Маркетинг", "Маркетинг та продажі"));

        // Створюємо співробітників
        Employee emp1 = createEmployee("Іванов", "Іван", "Іванович",
                "ivanov@company.com", "+380501234567", "Senior Developer",
                itDept, 45000.0, LocalDate.of(2020, 3, 15));

        Employee emp2 = createEmployee("Петренко", "Марія", "Олександрівна",
                "petrenko@company.com", "+380502345678", "HR Manager",
                hrDept, 35000.0, LocalDate.of(2019, 6, 1));

        Employee emp3 = createEmployee("Сидоренко", "Олексій", "Петрович",
                "sydorenko@company.com", "+380503456789", "Junior Developer",
                itDept, 25000.0, LocalDate.of(2023, 1, 10));

        Employee emp4 = createEmployee("Коваленко", "Анна", "Вікторівна",
                "kovalenko@company.com", "+380504567890", "Бухгалтер",
                finDept, 30000.0, LocalDate.of(2021, 9, 1));

        Employee emp5 = createEmployee("Мельник", "Дмитро", "Сергійович",
                "melnyk@company.com", "+380505678901", "Marketing Specialist",
                marketingDept, 32000.0, LocalDate.of(2022, 4, 15));

        // Створюємо заявки на відпустку
        Vacation vac1 = new Vacation();
        vac1.setEmployee(emp1);
        vac1.setType(Vacation.VacationType.VACATION);
        vac1.setStartDate(LocalDate.now().plusDays(10));
        vac1.setEndDate(LocalDate.now().plusDays(24));
        vac1.setReason("Щорічна відпустка");
        vac1.setStatus(Vacation.VacationStatus.PENDING);
        vac1.setCreatedAt(LocalDateTime.now());
        vacationRepository.save(vac1);

        Vacation vac2 = new Vacation();
        vac2.setEmployee(emp3);
        vac2.setType(Vacation.VacationType.SICK_LEAVE);
        vac2.setStartDate(LocalDate.now().minusDays(3));
        vac2.setEndDate(LocalDate.now().plusDays(2));
        vac2.setReason("ГРВІ");
        vac2.setStatus(Vacation.VacationStatus.APPROVED);
        vac2.setCreatedAt(LocalDateTime.now().minusDays(3));
        vac2.setApprovedAt(LocalDateTime.now().minusDays(3));
        vacationRepository.save(vac2);

        // Створюємо записи відвідуваності за сьогодні
        createAttendance(emp1, LocalDate.now(), LocalTime.of(9, 0), LocalTime.of(18, 0),
                Attendance.AttendanceStatus.PRESENT);
        createAttendance(emp2, LocalDate.now(), LocalTime.of(8, 45), LocalTime.of(17, 45),
                Attendance.AttendanceStatus.PRESENT);
        createAttendance(emp4, LocalDate.now(), LocalTime.of(9, 15), null,
                Attendance.AttendanceStatus.LATE);
        createAttendance(emp5, LocalDate.now(), LocalTime.of(9, 0), null,
                Attendance.AttendanceStatus.PRESENT);

        System.out.println("Тестові дані успішно створено!");
        System.out.println("- Відділів: " + departmentRepository.count());
        System.out.println("- Співробітників: " + employeeRepository.count());
        System.out.println("- Заявок на відпустку: " + vacationRepository.count());
        System.out.println("- Записів відвідуваності: " + attendanceRepository.count());
    }

    private Employee createEmployee(String lastName, String firstName, String middleName,
                                    String email, String phone, String position,
                                    Department department, Double salary, LocalDate hireDate) {
        Employee emp = new Employee();
        emp.setLastName(lastName);
        emp.setFirstName(firstName);
        emp.setMiddleName(middleName);
        emp.setEmail(email);
        emp.setPhone(phone);
        emp.setPosition(position);
        emp.setDepartment(department);
        emp.setSalary(salary);
        emp.setHireDate(hireDate);
        emp.setStatus(Employee.EmployeeStatus.ACTIVE);
        emp.setCreatedAt(LocalDateTime.now());
        emp.setUpdatedAt(LocalDateTime.now());
        return employeeRepository.save(emp);
    }

    private void createAttendance(Employee employee, LocalDate date,
                                  LocalTime checkIn, LocalTime checkOut,
                                  Attendance.AttendanceStatus status) {
        Attendance att = new Attendance();
        att.setEmployee(employee);
        att.setDate(date);
        att.setCheckIn(checkIn);
        att.setCheckOut(checkOut);
        att.setStatus(status);
        attendanceRepository.save(att);
    }
}
