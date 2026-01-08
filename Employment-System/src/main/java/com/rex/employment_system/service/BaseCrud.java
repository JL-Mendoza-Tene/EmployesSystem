package com.rex.employment_system.service;

import java.util.List;

public interface BaseCrud<T> {
    List<T> findByIdentifiers(T objecT);
    void editByIdentifier(T objecT);
    T addElement(); 
}
