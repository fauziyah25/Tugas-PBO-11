/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovo
 */


import java.util.ArrayList;

public class InputDataMahasiswa {
    ArrayList<Mahasiswa> listmahasiswa;

    public InputDataMahasiswa() {
        listmahasiswa = new ArrayList<>();
    }

    public void insertData(String NIM, String Nama, String Alamat, String MataKuliah, double nilaiAkhir) {
        Mahasiswa mhs = new Mahasiswa(NIM, Nama, Alamat, MataKuliah, nilaiAkhir);
        listmahasiswa.add(mhs);
    }

    public ArrayList<Mahasiswa> getALL() {
        return listmahasiswa;
    }

    public void deleteData(int index) {
        listmahasiswa.remove(index);
    }
}
