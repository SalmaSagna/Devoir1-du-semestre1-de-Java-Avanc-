package com.example.panierclient.Repository;

import java.util.List;

public interface GenericDAO<T> {
    void add(T entite);
    List<T> getAll();
    void update(T entite);
    void delete(T entite);
}
