package com.jspiders.dao;


public interface ShowsDao {
    void addShow();
    void getShow(Long showId);
    void updateShow(Long showId);
    void deleteShow(Long showId);
}
