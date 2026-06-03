import javax.print.attribute.IntegerSyntax;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // setting string as a data type to my class
        Container<String> container1 = new Container<>();
        Container<String> container2 = new Container<>();
        Container<String> container3 = new Container<>();
        Container<String> container4 = new Container<>();
        Container<String> container = new Container<>();

        // assigning values to my objects
        container1.save("Jospine", 23, 18.9);
        container2.save("Jospin", 20,19.0);
        container3.save("ornella", 22, 14.5);
        container4.save("daniella",4,15.9);

        String result = container1.getName();
        System.out.println("Name: "+result);

        String show = container3.retrieve();
        System.out.println(show);

        Double retrieve = container4.getGPA();
        System.out.println("GPA: " +retrieve  );
        // retrieving age in container2
        Integer age = container2.getAge();
        System.out.println("Age:" + age  );





    }
}