package bai7.entity;

import java.io.Serializable;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="users")
@NamedQuery(name="User.findAll", query="SELECT u FROM User u")
public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name="username", length = 50, columnDefinition = "NVARCHAR(50)")
    private String username;

    @Column(name="password", length = 50, nullable = false, columnDefinition = "NVARCHAR(50)")
    private String password;

    @Column(name="phone", length = 15, columnDefinition = "NVARCHAR(15)")
    private String phone;

    @Column(name="fullname", length = 50, columnDefinition = "NVARCHAR(50)")
    private String fullname;

    @Column(name="email", length = 150, columnDefinition = "NVARCHAR(150)")
    private String email;

    @Column(name="admin", nullable = false)
    private Boolean admin;

    @Column(name="active", nullable = false)
    private Boolean active;

    @Column(name="images", length = 500, columnDefinition = "NVARCHAR(500)")
    private String images;

    // --- Thêm getter/setter thủ công để tránh lỗi Lombok ---
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public Boolean getActive() {
        return active;
    }
    public void setActive(Boolean active) {
        this.active = active;
    }
    public Boolean getAdmin() {
        return admin;
    }
    public void setAdmin(Boolean admin) {
        this.admin = admin;
    }
    public String getFullname() {
        return fullname;
    }
    public void setFullname(String fullname) {
        this.fullname = fullname;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getImages() {
        return images;
    }
    public void setImages(String images) {
        this.images = images;
    }
}