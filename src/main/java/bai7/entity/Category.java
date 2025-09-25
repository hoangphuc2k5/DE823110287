package bai7.entity;

import java.io.Serializable;
import java.util.List;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="Category")
@NamedQuery(name="Category.findAll", query="SELECT c FROM Category c")
public class Category implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CategoryId")
    private Integer categoryId;

    @Column(name = "Categoryname", length = 100, columnDefinition = "NVARCHAR(100)")
    private String categoryname;

    @Column(name = "Categorycode", length = 100, columnDefinition = "NVARCHAR(100)")
    private String categorycode;

    @Column(name = "Images", length = 500, columnDefinition = "NVARCHAR(500)")
    private String images;

    @Column(name = "Status", nullable = false)
    private Boolean status = true;

    @OneToMany(mappedBy = "category")
    private List<Video> videos;

    public String getCategoryName() {
        return this.categoryname;
    }

    public Integer getCategoryId() {
        return this.categoryId;
    }
}