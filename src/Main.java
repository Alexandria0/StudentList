import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        boolean ok = true;
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        while(ok){
            System.out.println("-------------Meniu-----------");
            System.out.println("1. Afișează toți studenții");
            System.out.println("2. Adaugă un student");
            System.out.println("3. Afișează un student după id");
            System.out.println("4. Șterge un student după id");
            System.out.println("5. Totalul studenților");
            System.out.println("6. Exit");


            int op = scanner.nextInt();
            switch (op){
                case 1: manager.displayStudents();
                break;
                case 2:
                    System.out.println("Adăugăm un student: ");
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    System.out.println("Enter Name: ");
                    String name = scanner.next();
                    System.out.println("Enter the age: ");
                    int age = scanner.nextInt();
                    System.out.println("Enter the grade: ");
                    double grade = scanner.nextDouble();

                    Student student = new Student(id, name, age, grade);
                    manager.addStudent(student);

                    break;
                case 3:
                    System.out.println("Cautati un student dupa id");
                    int id1 = scanner.nextInt();
                    System.out.println(manager.findStudentById(id1));
                    break;
                case 4:
                    System.out.println("Introduceti id-ul pentru a sterge studentul: ");
                    int id2 = scanner.nextInt();
                    if(manager.removeStudent(id2)){
                        System.out.println("Studentul a fost șters");
                    } else {
                        System.out.println("Studentul nu este");
                    } break;
                case 5:
                    System.out.print("Numătul total de studenți: ");
                    System.out.println(manager.getStudentCount());
                    break;
                case 6:
                    ok = false;
                    break;
                default:
                    System.out.println("Nu ati introdus un numar valid!");
            }

        }
    }
}