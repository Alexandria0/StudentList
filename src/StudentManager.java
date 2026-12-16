import java.util.ArrayList;
import java.util.Iterator;

public class StudentManager {
    // acesta clasa va gestiona lista de studenti
    private ArrayList<Student> students;

    public StudentManager(){
        students = new ArrayList<>();
    }
    public void addStudent(Student student){
        students.add(student);
    }
    public void displayStudents(){
        for(Student display: students){
            System.out.println(display);
        }
    }
    public Student findStudentById(int id){
        for(Student find : students){
            if(find.getId() == id){
                return find;
            }
        }
        return null;
    }
    public boolean removeStudent(int id){
        Iterator<Student> iterator = students.iterator();
        while(iterator.hasNext()){
            Student delete = iterator.next();
            if(delete.getId() == id){
                iterator.remove();
                return true;
            }
        }
        return false;
    }
    public int getStudentCount() {
        int cnt = 0;
        for(Student student : students){
            cnt++;
        }
        return cnt;
    }
}
