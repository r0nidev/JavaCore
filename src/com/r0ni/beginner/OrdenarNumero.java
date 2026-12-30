package com.r0ni.beginner;

import java.util.Scanner;
/*
 * Author: r0ni
 * Date: December 30, 2026.
 * */
public class OrdenarNumero {

	public static void main(String[] args) {
		System.out.println("Java Core Exercises - Programa que ordene tres números enteros introducidos por teclado.\n");
		Scanner sc = new Scanner(System.in);

		System.out.print("Ingresa un número: ");
		int a = sc.nextInt();
		System.out.print("Ingresa un segundo número: ");
		int b = sc.nextInt();
		System.out.print("Ingresa un tercer número: ");
		int c = sc.nextInt();
		
		if ( a > b && a > c) {
			if ( b > c) {
			System.out.println("\nOrdenado de menor a mayor "+ c+", "+b+", "+ a);		
			}
		} else if ( c > a && c > b ) {
			if ( a > b ) {
				System.out.println("\nOrdenado de menor a mayor : "+ b+", "+a+", "+ c);
			} else if ( b > a ) {
				System.out.println("\nOrdenado de menor a mayor: "+ a+", "+b+", "+ c);
			}
				
		}
	}
}
