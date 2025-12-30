package org.example.HibernateORM.entity;

import jakarta.persistence.*;
import org.example.HibernateORM.entity.enums.TargetType;
import java.util.Date;

@Entity
@Table(name = "reviews")
public class Review implements ModelObjectDB{

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "reviewId")
    private Long reviewId;

    @ManyToOne(optional = false)  // many reviews -> one user
    @JoinColumn(name = "userId", nullable = false, referencedColumnName = "userId")
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "targetType", nullable = false)
    private TargetType targetType;

    @Column(name = "targetId", nullable = false)
    private String targetId;

    @Column(name = "createDate", nullable = false)
    private Date createDate;

    @Column(name = "review", nullable = false)
    private String review;

    @Column(name = "rating", nullable = false)
    private Float rating;

    public Long getId() {return reviewId;}

    public User getUser() {return user;}
    public void setUser(User user) {this.user = user;}

    public TargetType getTargetType() {return targetType;}
    public void setTargetType(TargetType targetType) {this.targetType = targetType;}

    public String getTargetId() {return targetId;}
    public void setTargetId(String targetId) {this.targetId = targetId;}

    public Date getCreateDate() {return createDate;}
    public void setCreateDate(Date createDate) {this.createDate = createDate;}

    public String getReview() {return review;}
    public void setReview(String review) {this.review = review;}

    public Float getRating() {return rating;}
    public void setRating(Float rating) {this.rating = rating;}

    public String toString() {
        return
                "Review:\n" +
                "\tId: " + this.reviewId + "\n" +
                "\tTarget Type: " + this.targetType + "\n" +
                "\tTarget Id: " + this.targetId + "\n" +
                "\tCreate Date: " + this.createDate + "\n" +
                "\tReview: " + this.review + "\n" +
                "\tRating: " + this.rating;
    }
}


