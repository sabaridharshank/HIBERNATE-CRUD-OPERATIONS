
package CRUD;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="student")
public class Create {
    @Id
    int sid;
    String name;
    String email;
    int mark;

    public Create() {
    }

    public Create(int sid) {
        this.sid = sid;
    }

    public Create(int sid, String name, String email, int mark) {
        this.sid = sid;
        this.name = name;
        this.email = email;
        this.mark = mark;
    }

    @Override
    public String toString() {
        return "Create{" +
                "sid=" + sid +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", mark=" + mark +
                '}';
    }

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getMark() {
        return mark;
    }

    public void setMark(int mark) {
        this.mark = mark;
    }
}
