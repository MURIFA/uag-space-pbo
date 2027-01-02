/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.uagspace.model;

/**
 *
 * @author USER Rahmania
 * 
 */
//Enum untuk menentukan kategori lantai ruangan
//pada aplikasi UAG SPACE.

public enum Lantai {
    LANTAI_2("Lantai 2"),
    LANTAI_18("Lantai 18"),
    KHUSUS("Khusus / Lainnya");

    private final String label;

    Lantai(String label) {
        this.label = label; //untuk menyimpan nama lantai
    }
    
      @Override
    public String toString() { //menampilkan nama lantai supaya mudah dibaca
        return label;
    }
}
