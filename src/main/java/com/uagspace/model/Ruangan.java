/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uagspace.model;

/**
 *
 * @author USER Rahmania
 */
public class Ruangan {
    private int id, kapasitas;
    private String kodeRuangan, namaRuangan, fasilitasDefault, statusJadwal = "TERSEDIA", pathGambar;
    private Lantai lantai;
    private boolean aktif = true;
    
    //contructor kosong//
    public Ruangan() {}

    
    //method getter & setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getKodeRuangan() { return kodeRuangan; }
    public void setKodeRuangan(String kodeRuangan) {
        this.kodeRuangan = kodeRuangan;
    }
    
    public String getNamaRuangan() { return namaRuangan; }
    public void setNamaRuangan(String namaRuangan) {
        this.namaRuangan = namaRuangan;
    }
    
    public Lantai getLantai() { return lantai; }
    public void setLantai(Lantai lantai) { this.lantai = lantai; }

    public int getKapasitas() { return kapasitas; }
    public void setKapasitas(int kapasitas) {
        this.kapasitas = kapasitas;
    }
    
    public String getFasilitasDefault() { return fasilitasDefault; }
    public void setFasilitasDefault(String fasilitasDefault) {
        this.fasilitasDefault = fasilitasDefault;
    }

    public boolean isAktif() { return aktif; }
    public void setAktif(boolean aktif) { this.aktif = aktif; }

    public String getStatusJadwal() { return statusJadwal; }
    public void setStatusJadwal(String statusJadwal) {
        this.statusJadwal = statusJadwal;
    }

    public String getPathGambar() { return pathGambar; }
    public void setPathGambar(String pathGambar) {
        this.pathGambar = pathGambar;
    }

    @Override
    public String toString() {
        return kodeRuangan + " - " + namaRuangan;
    }
}
