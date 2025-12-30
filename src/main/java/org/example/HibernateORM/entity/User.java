package org.example.HibernateORM.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")

public class User implements ModelObjectDB{

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "userId")
    private Long userId;

    @Column(name = "userName", nullable = false, length = 50)
    private String userName;

    @Column(name = "userEmail", nullable = false, unique = true, length = 50)
    private String userEmail;

    @Column(name = "userPassword", nullable = false, length = 50)
    private String userPassword;

    public Long getId() { return userId; }

    public String getUserEmail() { return userEmail;}
    public void setUserEmail(String userEmail) {this.userEmail = userEmail;}

    public String getUserPassword() {return userPassword;}
    public void setUserPassword(String userPassword) {this.userPassword = userPassword;}

    public String getUserName() { return userName; }
    public void setUserName(String userName) {this.userName = userName;}

    public String toString() {
        return
                "User:\n" +
                "\tId: " + userId + "\n" +
                "\tName: " + this.userName + "\n" +
                "\tEmail: " + this.userEmail + "\n" +
                "\tPassword: " + this.userPassword;
    }
}