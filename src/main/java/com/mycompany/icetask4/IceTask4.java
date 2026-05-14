/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.icetask4;

/**
 *
 * @author lab_services_student
 */
public class IceTask4 {

    public static void main(String[] args) {
        showCollege();
        
        calculateSum(15, 25);
        
        int result = multiplyNumbers(10, 5);
        System.out.println("The multiplication reult is: " + result);
    }
    public static void showCollege(){
    System.out.println("College Name: Emeris");
    }
    
    public static void calculateSum(int num1, int num2){
    int sum = num1 + num2;
    System.out.println("The sum of " + num1 + " and " + num2 + " is " + sum);
    }
    public static int multiplyNumbers(int a , int b){
    return a * b;
    }
}
