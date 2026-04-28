package com.mycompany.tugas_5_1;

public class Tugas_5_1 {

    public static void main(String[] args) {
        String[]karakter=new String[7];
        karakter[0]="";
        karakter[1]="A";
        karakter[2]="B";
        karakter[3]="C";
        karakter[4]="D";
        karakter[5]="E";
        karakter[6]="F";
        
        System.out.println("URUTAN KARAKTER");
        for (int i=1;i< karakter.length;i++) {
            System.out.println("Karakter ke-"+i+" : "+karakter[i]);
        }
    }
}
