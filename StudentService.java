import java.util.ArrayList;

//service class to manage student operations
public class StudentService 
{
    ArrayList<Student> students=new ArrayList<>();

    public void addstudent(int id,String name,int marks){
        Student s =new Student(id,name,marks);
        students.add(s);
        System.out.println("Student added successfully");   
    }

    public void viewstudents(){
        if(students.isEmpty()){
            System.out.println("No students to display");
        } else {
            for(Student s:students){
                s.displaystudent();
            }

        }
    }

    public void deletestudent(int id){
        int x=0;
        for (int i=0;i<students.size();i++){
            if(students.get(i).id==id){
                students.remove(i);
                x=1;
                System.out.println("Student Deleted Successfully");
                break;

            }
        }
        if (x==0){
            System.out.println("Student not found");
        }

            }
        
    
    
    
}
