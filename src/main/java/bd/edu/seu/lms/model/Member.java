package bd.edu.seu.lms.model;


import java.util.List;

public class Member extends User {
    private String address;

    public Member(String id, String name, String email, String password, String mobile, List<String> role, String address) {
        super(id, name, email, password, mobile, role);
        this.address = address;
    }

    public Member(String address) {
        this.address = address;
    }
    public Member() {
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
