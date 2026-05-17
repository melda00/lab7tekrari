import java.util.ArrayList;
import java.util.Collections;

public class StudentDemo {
    public static void main(String[] args){
        ArrayList<Student> students=new ArrayList<>();

        students.add(new Student("1","melda",20,35));
        students.add(new Student("2","umut",100,80));
        students.add(new Student("3","emir",20,70));
        students.add(new Student("4","doruk",55,10));

        students.get(0).displayInfo();
        students.get(1).displayInfo();
        students.get(2).displayInfo();
        students.get(3).displayInfo();

        StudentManager sm=new StudentManager();

        for(Student s: students){
            if (sm.checkStudent(s,st->st.getGrade()>=30 && st.getGrade()<=40)){
                s.setGrade((int)sm.applyGradeOperation(s,g->40));
            }

            if (sm.checkStudent(s,st->st.getGrade()>=85 && st.getGrade()<=90)){
                s.setGrade((int)sm.applyGradeOperation(s,g->90));
            }
            System.out.println(s.getGrade());

            s.setGrade((int)sm.applyGradeOperation(s,g-> {
                if (sm.checkStudent(s, st -> st.getPerformanceGrade() > 75)) {
                    return g + 5;
                }
                return g;
            }));

            System.out.println(s.getPerformanceGrade());


            if(sm.checkStudent(s,st->st.getGrade()>=60)){
                System.out.println("Passed");
            }else{
                System.out.println("Failed");
            }


        }

        System.out.println("-----sort by grade ------");
        Collections.sort(students,(s1,s2)->(s1.getGrade()-s2.getGrade()));
        for(Student s: students){
            s.displayInfo();

        }

        //Collections.sort(students,(s1,s2)->(s1.getName()-s2.getName()))   böyle olmadğına göre

        System.out.println("-----sort by name ------");
        Collections.sort(students,(s1,s2)->(s1.getName().compareTo(s2.getName())));

        for(Student s: students){
            s.displayInfo();

        }




    }
}
