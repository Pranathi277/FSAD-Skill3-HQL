package HibernateDemo.HibernateDemo_S7;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "employees7")   // Match DB table name
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) int regno;

    String fname;
    String lname;

    // Default constructor (IMPORTANT)
    public Employee() {}

    // Getters & Setters
    public int getRegno() {
        return regno;
    }

    public void setRegno(int regno) {
        this.regno = regno;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }
}
