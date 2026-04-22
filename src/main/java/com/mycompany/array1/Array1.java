/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.array1;
import javax.swing.JOptionPane;
/**
 *
 * @author ThinkPad X13
 */
public class Array1 {

    public static void main(String[] args) {
        int data[][] = {
            {4, 6, 4, 2, 8, 4, 2, 10}, 
            {4, 6, 4, 2, 8, 4, 2, 10}
        };

        // 1. Menampilkan Array Awal
        System.out.println("--- Matriks Awal ---");
        tampilkanArray(data);

        // --- Bagian A: Menghitung Rata-rata ---
        double totalSum = 0;
        int jumlahElement = 0;
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                totalSum += data[i][j];
                jumlahElement++;
            }
        }
        double rataRata = totalSum / jumlahElement;
        System.out.println("\na. Rata-rata array: " + rataRata);

        // --- Bagian C: Jumlah elemen dengan indeks kolom ganjil ---
        // (Dikerjakan sebelum modifikasi agar data masih murni)
        int sumGanjil = 0;
        for (int i = 0; i < data.length; i++) {
            for (int j = 1; j < data[i].length; j += 2) { // j dimulai dari 1 (ganjil)
                sumGanjil += data[i][j];
            }
        }
        System.out.println("c. Jumlah elemen kolom ganjil: " + sumGanjil);

        // --- Bagian B: Pencarian, Penggantian, dan Tukar Nilai ---
        try {
            String cariStr = JOptionPane.showInputDialog("Masukkan nilai yang ingin dicari:");
            int cari = Integer.parseInt(cariStr);
            String gantiStr = JOptionPane.showInputDialog("Masukkan nilai pengganti:");
            int ganti = Integer.parseInt(gantiStr);

            boolean ditemukan = false;
            for (int i = 0; i < data.length; i++) {
                for (int j = 0; j < data[i].length; j++) {
                    if (data[i][j] == cari) {
                        data[i][j] = ganti;
                        ditemukan = true;
                        System.out.println("b. Nilai " + cari + " ditemukan di index [" + i + "][" + j + "] dan diganti ke " + ganti);
                    }
                }
            }

            if (!ditemukan) {
                JOptionPane.showMessageDialog(null, "Nilai tidak ditemukan dalam array.");
            } else {
                System.out.println("\n--- Matriks Setelah Perubahan (b) ---");
                tampilkanArray(data);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Input harus berupa angka!");
        }
    }

    // Helper method untuk menampilkan array agar kode tidak redundan
    public static void tampilkanArray(int[][] arr) {
        for (int a = 0; a < arr.length; a++) {
            for (int b = 0; b < arr[a].length; b++) {
                System.out.print(arr[a][b] + " ");
            }
            System.out.print("\n");
        }
    }
    }
        
    
