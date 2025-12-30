package org.example.HibernateORM.entity;

import jakarta.persistence.*;
@Entity
@Table(
        name = "LikedSong",
        uniqueConstraints = @UniqueConstraint(columnNames = {"userId", "songId"})
)

public class LikedSong implements ModelObjectDB {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "likedSongId")
    private Long likedSongId;

    @ManyToOne(optional = false)  // many liked songs -> one user
    @JoinColumn(name = "userId", nullable = false, referencedColumnName = "userId")
    private User user;

    @Column(name = "songId", nullable = false, length = 70)
    private String songId;

    @Override
    public Long getId() {return this.likedSongId;}

    public void setId(Long likedSongId)
    {
        this.likedSongId = likedSongId;
    }

    public User getUser() {return user;}
    public void setUser(User user) {this.user = user;}

    public String getSongId(){return this.songId;}
    public void setSongId(String songId){this.songId=songId;}
}
