package cos2103_hw_4;

public class Employee {
  
  public String id;  
  public String namePrefix;
  public String fName;
  public String lName;
  public int age;
  public String division;
  public float salary;

  // Todo: Constructor
  public Employee() {
    id = "";
    namePrefix = "";
    fName = "";
    lName = "";
    age = 0;
    division = "";
    salary = 0;
  }

  public Employee(String id, String prefix, String fName, String lName, int age, String dvs, float salary) {
    this.id = id;
    namePrefix = prefix;
    this.fName = fName;
    this.lName = lName;
    this.age = age;
    division = dvs;
    this.salary = salary;
  }
}
