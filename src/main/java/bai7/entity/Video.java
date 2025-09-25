package bai7.entity;

import java.io.Serializable;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="Videos")
@NamedQuery(name="Video.findAll", query="SELECT v FROM Video v")
public class Video implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "VideoId", length = 50, columnDefinition = "NVARCHAR(50)")
    private String videoId;

    @Column(name = "Title", length = 200, columnDefinition = "NVARCHAR(200)")
    private String title;

    @Column(name = "Poster", length = 255, columnDefinition = "NVARCHAR(255)")
    private String poster;

    @Column(name = "Views")
    private Integer views = 0;

    @Column(name = "Description", length = 500, columnDefinition = "NVARCHAR(500)")
    private String description;

    @Column(name = "Active", nullable = false)
    private Boolean active = true;

    @ManyToOne
    @JoinColumn(name = "CategoryId")
    private Category category;

    // Explicit getters and setters for all fields
    public String getVideoId() { return videoId; }
    public void setVideoId(String videoId) { this.videoId = videoId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getPoster() { return poster; }
    public void setPoster(String poster) { this.poster = poster; }

    public Integer getViews() { return views; }
    public void setViews(Integer views) { this.views = views; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}