package ForExam;
//6.Explain "HAS-A" relationship with an example in Java.
//part of and U can't ues this part  without another part Composition.
// Aggregation weak relationship.

import ForExam.Revision.Employee;

public class Company  {
String companyName;
String mill;
String address;
Employee employee;

    public Company(String companyName, String mill, String address, Employee employee) {
        this.companyName = companyName;
        this.mill = mill;
        this.address = address;
        this.employee = employee;
    }
}
