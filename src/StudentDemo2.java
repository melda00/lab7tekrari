import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class StudentDemo2 {
    public static void main(String[] args) {
        ArrayList<Student> students2 = new ArrayList<>();
        students2.add(new Student("12", "melda", 20, 35));
        students2.add(new Student("22", "umut", 100, 80));
        students2.add(new Student("32", "emir", 20, 70));
        students2.add(new Student("42", "doruk", 55, 10));


        GradeOperation normalizeoperation = g -> {
            if (g >= 30 && g <= 40) {
                return 40;
            }
            if (g >= 85 && g <= 90) {
                return 90;
            }
            return g;
        };

        GradeOperation adding = g -> g + 5;

        StudentChecker eligibleforbonus = st -> st.getPerformanceGrade() > 75;

        StudentChecker passing = s -> s.getGrade() >= 60;


        HashMap<String, GradeOperation> mapGrade = new HashMap<>();
        mapGrade.put("Normalize", normalizeoperation);
        mapGrade.put("bonus", adding);


        HashMap<String, StudentChecker> mapStudent = new HashMap<>();
        mapStudent.put("bonus", eligibleforbonus);
        mapStudent.put("pass", passing);


        StudentManager sm=new StudentManager();

        for (Student s: students2) {
            s.displayInfo();

            System.out.println("------------ task2 6 -------");

            GradeOperation normalizeOperation = mapGrade.get("Normalize");

            s.setGrade((int) sm.applyGradeOperation(s, normalizeOperation));

            System.out.println("------------ task2 7 -------");
            StudentChecker eligibleforBonus = mapStudent.get("bonus");

            if (sm.checkStudent(s,eligibleforBonus)){
                GradeOperation bonusOperation= mapGrade.get("bonus");
                s.setGrade((int) sm.applyGradeOperation(s, bonusOperation));
            }


            StudentChecker passOperation = mapStudent.get("pass");

            if (sm.checkStudent(s, passOperation)) {
                System.out.println("passed");
            } else {
                System.out.println("failed");
            }

            System.out.println("----- sorted by grade ---- ");
        }
        Collections.sort(students2,(s1, s2)->(s1.getGrade()-s2.getGrade()));
        for (Student s1: students2) {
            s1.displayInfo();
        }


        System.out.println("----- sorted by name ---- ");
        Collections.sort(students2,(s1,s2)->s1.getName().compareTo(s2.getName()));

        for (Student s1: students2) {
            s1.displayInfo();
        }
    }
}
