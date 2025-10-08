/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_12_tabla_mult;

import java.util.Scanner;

/**
 *
 * @author chchc
 */
public class EVA1_12_TABLA_MULT {

    public static void main(String[] args) {
        Scanner captu=new Scanner (System.in);
        
        int n1;
               
        
       System.out.println("introduse tu numero");         
        n1 =captu.nextInt();
 
       for(int i=1; i<=10; i++){
       System.out.println(i*n1);
       }
    }
}
