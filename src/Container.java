public class Container <T>{
    private T name;
    private int age;
    private double GPA;


    public Container(T name, int age, double GPA) {
        this.name = name;
        this.age = age;
        this.GPA = GPA;
    }
    public Container(){}

    public T getName() {
        return name;
    }

    public void setName(T name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getGPA() {
        return GPA;
    }

    public void setGPA(double GPA) {
        this.GPA = GPA;
    }

    public void save(T name,int age,double GPA){
        this.name = name;
        this.age = age;
        this.GPA = GPA;
   }
   public String retrieve(){
       return "name:" + name+ " age:" + age + " GPA:" + GPA;

   }

    @Override
    public String toString() {
        return "Container{" +
                "name = " + name +
                " , age = " + age +
                " , GPA = " + GPA +
                '}';
    }
}
