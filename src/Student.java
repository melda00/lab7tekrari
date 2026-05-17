public class Student {
    private String id;
    private String name;
    private int grade;
    private int performanceGrade;

    public Student(String id, String name,int grade,int performanceGrade){
        this.id=id;
        this.name=name;
        this.grade=grade;
        this.performanceGrade=performanceGrade;

    }

    public String getId(){
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public int getPerformanceGrade() {
        return performanceGrade;
    }

    public void setPerformanceGrade(int performanceGrade) {
        this.performanceGrade = performanceGrade;
    }

    public void displayInfo(){
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
        System.out.println("Grade: "+grade);
        System.out.println("Performance Grade: "+performanceGrade);
    }


}
