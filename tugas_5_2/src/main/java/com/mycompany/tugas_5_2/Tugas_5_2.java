package com.mycompany.tugas_5_2;

public class Tugas_5_2 {

    public static void main(String[] args) {
        String[]urutan=new String[6];
        urutan[0]="";
        urutan[1]="2";
        urutan[2]="4";
        urutan[3]="6";
        urutan[4]="8";
        urutan[5]="10";
        
        System.out.println("URUTAN KARAKTER");
        for (int i=urutan.length-1; i>=1;i--) {
            System.out.println("Urutan ke-"+i+" : "+urutan[i]);
            
        }
    }
}
