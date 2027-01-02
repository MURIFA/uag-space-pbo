/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uagspace.dao;
import java.util.List;

/**
 *
 * @author USER
 */
public interface BaseDAO<T, ID> {
    boolean insert(T obj);
    boolean update(T obj);
    boolean delete(ID id);
    T findById(ID id);
    List<T> findAll();
}
