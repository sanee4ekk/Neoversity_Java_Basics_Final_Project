package university;

import university.entities.*;
import university.enums.*;
import university.services.*;
import university.util.GPAUtils;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static StudentService studentService = new StudentService();
    private static TeacherService teacherService = new TeacherService();
    private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollmentService = new EnrollmentService();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n--- Головне меню ---");
            System.out.println("1. Студенти");
            System.out.println("2. Викладачі");
            System.out.println("3. Курси");
            System.out.println("4. Зарахування");
            System.out.println("5. Звіти / Пошук");
            System.out.println("0. Вихід");
            System.out.print("Оберіть пункт: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
                System.out.println();
                switch (choice) {
                    case 1:
                        studentMenu(scanner);
                        break;
                    case 2:
                        teacherMenu(scanner);
                        break;
                    case 3:
                        courseMenu(scanner);
                        break;
                    case 4:
                        enrollmentMenu(scanner);
                        break;
                    case 5:
                        reportMenu(scanner);
                        break;
                    case 0:
                        System.out.println("Вихід з програми...");
                        break;
                    default:
                        System.out.println("Невірний вибір. Спробуйте ще раз.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть число.");
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Непередбачена помилка: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void studentMenu(Scanner scanner) {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- Меню студентів ---");
            System.out.println("1. Додати студента");
            System.out.println("2. Показати всіх студентів");
            System.out.println("3. Оновити студента");
            System.out.println("4. Видалити студента");
            System.out.println("5. Змінити статус");
            System.out.println("0. Назад");
            System.out.print("Оберіть пункт: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
                System.out.println();
                switch (choice) {
                    case 1:
                        System.out.print("Введіть ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Введіть ім'я: ");
                        String name = scanner.nextLine();
                        System.out.print("Введіть email: ");
                        String email = scanner.nextLine();
                        System.out.print("Введіть статус (ACTIVE, ON_LEAVE, EXPELLED, GRADUATED): ");
                        StudentStatus status = StudentStatus.valueOf(scanner.nextLine().toUpperCase());
                        System.out.print("Введіть рік навчання: ");
                        int year = Integer.parseInt(scanner.nextLine());
                        studentService.addStudent(new Student(id, name, email, status, year));
                        System.out.println("Студента додано.");
                        break;
                    case 2:
                        studentService.getAllStudents().forEach(System.out::println);
                        break;
                    case 3:
                        System.out.print("Введіть ID студента для оновлення: ");
                        String updateId = scanner.nextLine();
                        System.out.print("Нове ім'я: ");
                        String newName = scanner.nextLine();
                        System.out.print("Новий email: ");
                        String newEmail = scanner.nextLine();
                        System.out.print("Новий рік: ");
                        int newYear = Integer.parseInt(scanner.nextLine());
                        studentService.updateStudent(updateId, newName, newEmail, newYear);
                        System.out.println("Студента оновлено.");
                        break;
                    case 4:
                        System.out.print("Введіть ID студента для видалення: ");
                        studentService.deleteStudent(scanner.nextLine());
                        System.out.println("Студента видалено.");
                        break;
                    case 5:
                        System.out.print("Введіть ID студента: ");
                        String stId = scanner.nextLine();
                        System.out.print("Введіть новий статус: ");
                        StudentStatus newStatus = StudentStatus.valueOf(scanner.nextLine().toUpperCase());
                        studentService.changeStatus(stId, newStatus);
                        System.out.println("Статус змінено.");
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Невірний вибір.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть коректне число.");
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    private static void teacherMenu(Scanner scanner) {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- Меню викладачів ---");
            System.out.println("1. Додати викладача");
            System.out.println("2. Показати всіх викладачів");
            System.out.println("3. Оновити викладача");
            System.out.println("4. Видалити викладача");
            System.out.println("0. Назад");
            System.out.print("Оберіть пункт: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
                System.out.println();
                switch (choice) {
                    case 1:
                        System.out.print("Введіть ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Введіть ім'я: ");
                        String name = scanner.nextLine();
                        System.out.print("Введіть email: ");
                        String email = scanner.nextLine();
                        System.out.print("Введіть посаду (ASSISTANT, LECTURER, PROFESSOR): ");
                        TeacherPosition position = TeacherPosition.valueOf(scanner.nextLine().toUpperCase());
                        teacherService.addTeacher(new Teacher(id, name, email, position));
                        System.out.println("Викладача додано.");
                        break;
                    case 2:
                        teacherService.getAllTeachers().forEach(System.out::println);
                        break;
                    case 3:
                        System.out.print("Введіть ID викладача для оновлення: ");
                        String updateId = scanner.nextLine();
                        System.out.print("Нове ім'я: ");
                        String newName = scanner.nextLine();
                        System.out.print("Новий email: ");
                        String newEmail = scanner.nextLine();
                        System.out.print("Нова посада: ");
                        TeacherPosition newPos = TeacherPosition.valueOf(scanner.nextLine().toUpperCase());
                        teacherService.updateTeacher(updateId, newName, newEmail, newPos);
                        System.out.println("Викладача оновлено.");
                        break;
                    case 4:
                        System.out.print("Введіть ID викладача для видалення: ");
                        teacherService.deleteTeacher(scanner.nextLine());
                        System.out.println("Викладача видалено.");
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Невірний вибір.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть коректне число.");
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    private static void courseMenu(Scanner scanner) {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- Меню курсів ---");
            System.out.println("1. Додати курс");
            System.out.println("2. Показати всі курси");
            System.out.println("3. Оновити курс");
            System.out.println("4. Видалити курс");
            System.out.println("0. Назад");
            System.out.print("Оберіть пункт: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
                System.out.println();
                switch (choice) {
                    case 1:
                        System.out.print("Введіть ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Введіть назву: ");
                        String title = scanner.nextLine();
                        System.out.print("Введіть кредити: ");
                        int credits = Integer.parseInt(scanner.nextLine());
                        System.out.print("Введіть ID викладача: ");
                        String tId = scanner.nextLine();
                        courseService.addCourse(new Course(id, title, credits, tId));
                        System.out.println("Курс додано.");
                        break;
                    case 2:
                        courseService.getAllCourses().forEach(System.out::println);
                        break;
                    case 3:
                        System.out.print("Введіть ID курсу для оновлення: ");
                        String updateId = scanner.nextLine();
                        System.out.print("Нова назва: ");
                        String newTitle = scanner.nextLine();
                        System.out.print("Нові кредити: ");
                        int newCredits = Integer.parseInt(scanner.nextLine());
                        System.out.print("Новий ID викладача: ");
                        String newTId = scanner.nextLine();
                        courseService.updateCourse(updateId, newTitle, newCredits, newTId);
                        System.out.println("Курс оновлено.");
                        break;
                    case 4:
                        System.out.print("Введіть ID курсу для видалення: ");
                        courseService.deleteCourse(scanner.nextLine());
                        System.out.println("Курс видалено.");
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Невірний вибір.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть коректне число.");
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    private static void enrollmentMenu(Scanner scanner) {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- Меню зарахувань ---");
            System.out.println("1. Зарахувати студента на курс");
            System.out.println("2. Поставити оцінку");
            System.out.println("3. Оплатити курс");
            System.out.println("4. Переглянути зарахування");
            System.out.println("0. Назад");
            System.out.print("Оберіть пункт: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
                System.out.println();
                switch (choice) {
                    case 1:
                        System.out.print("Введіть ID студента: ");
                        String sId = scanner.nextLine();
                        System.out.print("Введіть ID курсу: ");
                        String cId = scanner.nextLine();
                        System.out.print("Введіть семестр (напр. Fall 2026): ");
                        String sem = scanner.nextLine();
                        enrollmentService.enroll(sId, cId, sem);
                        System.out.println("Студента зараховано.");
                        break;
                    case 2:
                        System.out.print("Введіть ID студента: ");
                        String gsId = scanner.nextLine();
                        System.out.print("Введіть ID курсу: ");
                        String gcId = scanner.nextLine();
                        System.out.print("Введіть оцінку (A, B, C, D, F, NA): ");
                        Grade grade = Grade.valueOf(scanner.nextLine().toUpperCase());
                        enrollmentService.setGrade(gsId, gcId, grade);
                        System.out.println("Оцінку виставлено.");
                        break;
                    case 3:
                        System.out.print("Введіть ID студента: ");
                        String psId = scanner.nextLine();
                        System.out.print("Введіть ID курсу: ");
                        String pcId = scanner.nextLine();
                        enrollmentService.payCourse(psId, pcId);
                        System.out.println("Курс оплачено.");
                        break;
                    case 4:
                        System.out.print("Введіть ID студента для перегляду: ");
                        String tsId = scanner.nextLine();
                        List<Enrollment> enrs = enrollmentService.getEnrollmentsByStudent(tsId);
                        if (enrs.isEmpty()) {
                            System.out.println("Зарахувань не знайдено.");
                        } else {
                            enrs.forEach(System.out::println);
                            double gpa = GPAUtils.calculateGPA(enrs);
                            System.out.printf("GPA студента: %.2f\n", gpa);
                        }
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Невірний вибір.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть коректне число.");
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    private static void reportMenu(Scanner scanner) {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- Звіти та Пошук ---");
            System.out.println("1. Пошук студента за ПІБ або email");
            System.out.println("2. Студенти з неоплаченими курсами");
            System.out.println("3. Відсортований список студентів за іменем");
            System.out.println("4. Топ-N студентів за GPA");
            System.out.println("5. Середній GPA по курсу");
            System.out.println("0. Назад");
            System.out.print("Оберіть пункт: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
                System.out.println();
                switch (choice) {
                    case 1:
                        System.out.print("Введіть ім'я або email: ");
                        String q = scanner.nextLine();
                        studentService.searchByNameOrEmail(q).forEach(System.out::println);
                        break;
                    case 2:
                        List<Enrollment> unpaid = enrollmentService.getUnpaidEnrollments();
                        if (unpaid.isEmpty()) {
                            System.out.println("Усі курси оплачені.");
                        } else {
                            unpaid.forEach(System.out::println);
                        }
                        break;
                    case 3:
                        studentService.sortByName();
                        System.out.println("Список відсортовано. Поточні студенти:");
                        studentService.getAllStudents().forEach(System.out::println);
                        break;
                    case 4:
                        System.out.print("Введіть N: ");
                        int n = Integer.parseInt(scanner.nextLine());
                        GPAUtils.printTopStudents(studentService, enrollmentService, n);
                        break;
                    case 5:
                        System.out.print("Введіть ID курсу: ");
                        String cId = scanner.nextLine();
                        List<Enrollment> cEnrs = enrollmentService.getEnrollmentsByCourse(cId);
                        double cGpa = GPAUtils.calculateGPA(cEnrs);
                        System.out.printf("Середній GPA по курсу: %.2f\n", cGpa);
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Невірний вибір.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть коректне число.");
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }
}
