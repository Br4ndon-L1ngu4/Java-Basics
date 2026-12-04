record Rec (/*var1, var2, var3,...,varN*/) { // <--- Any parameters in the parentheses will be public, static and final
    public static class Person { // <--- This has to be DEFINED as public and static
        public static String name;
        public static String job;
        public static int age;

        public String getName() {return name;}
        public String getJob() {return job;}
        public int getAge() {return age;}

        public Person name(String name) { // <--- A little more advanced than 'public void setName(String name) {this.name = name;}'
            Person.name = name;
            return this;
        }
        public Person job(String job) {
            Person.job = job;
            return this;
        }
        public Person age(int age) {
            Person.age = age;
            return this;
        }
    }
}
public class Record {
    public static void main(String[] args) {
        Rec.Person person = new Rec.Person()
        // I like this better than 'new Rec.Person("John Doe","Accountant",28);' :
            .name("John Doe")
            .job("Accountant")
            .age(28);
        System.out.println(person.getName());
    }
}