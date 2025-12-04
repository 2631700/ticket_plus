package com.jspiders.entity;

import com.jspiders.Enums.ShowStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name="shows")
public class ShowEntity  extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name="movie_id")
    private MovieEntity movie;
    @ManyToOne
    @JoinColumn(name="audi_id")
    private AuditroiumEntity auditroium;
    @Column(name = "show_time")
    private LocalDate showtime;
    @Column(name = "end_time")
    private LocalDate endtime;
    @Enumerated(EnumType.STRING)
    private ShowStatus status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MovieEntity getMovie() {
        return movie;
    }

    public void setMovie(MovieEntity movie) {
        this.movie = movie;
    }

    public AuditroiumEntity getAuditroium() {
        return auditroium;
    }

    public void setAuditroium(AuditroiumEntity auditroium) {
        this.auditroium = auditroium;
    }

    public LocalDate getShowtime() {
        return showtime;
    }

    public void setShowtime(LocalDate showtime) {
        this.showtime = showtime;
    }

    public LocalDate getEndtime() {
        return endtime;
    }

    public void setEndtime(LocalDate endtime) {
        this.endtime = endtime;
    }

    public ShowStatus getStatus() {
        return status;
    }

    public void setStatus(ShowStatus status) {
        this.status = status;
    }
}