package com.mycompany.tugaspertemuan7;

import java.util.Scanner;

// CLASS LinearEquation
class LinearEquation {
    // ATRIBUT
    private double a, b, c, d, e, f;

    // CONSTRUCTOR TANPA ARGUMEN
    public LinearEquation() {
        a = b = c = d = e = f = 0;
    }

    // SETTER
    public void setValues(double a, double b, double c, double d, double e, double f) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
        this.f = f;
    }

    // METHOD GET
    public double getA() { return a; }
    public double getB() { return b; }
    public double getC() { return c; }
    public double getD() { return d; }
    public double getE() { return e; }
    public double getF() { return f; }

    // PROSES: CEK SOLUSI
    public boolean isSolvable() {
        return (a * d - b * c) != 0;
    }

    // PROSES: HITUNG X
    public double getX() {
        return (e * d - b * f) / (a * d - b * c);
    }

    // PROSES: HITUNG Y
    public double getY() {
        return (a * f - e * c) / (a * d - b * c);
    }
}

// CLASS UTAMA (MAIN)
public class Tugaspertemuan7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ================= INPUT =================
        System.out.print("Masukkan nilai a: ");
        double a = input.nextDouble();

        System.out.print("Masukkan nilai b: ");
        double b = input.nextDouble();

        System.out.print("Masukkan nilai c: ");
        double c = input.nextDouble();

        System.out.print("Masukkan nilai d: ");
        double d = input.nextDouble();

        System.out.print("Masukkan nilai e: ");
        double e = input.nextDouble();

        System.out.print("Masukkan nilai f: ");
        double f = input.nextDouble();
        // =========================================

        LinearEquation le = new LinearEquation();
        le.setValues(a, b, c, d, e, f);

        // ================= PROSES =================
        if (le.isSolvable()) {
            double x = le.getX();
            double y = le.getY();
        // ==========================================

            // ================= OUTPUT =================
            System.out.println("Solusi:");
            System.out.println("Nilai x = " + x);
            System.out.println("Nilai y = " + y);
            // =========================================

        } else {
            // ================= OUTPUT =================
            System.out.println("Persamaan tidak memiliki solusi.");
            // =========================================
        }

        input.close();
    }
}