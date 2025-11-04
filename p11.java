package Homework3NOV;

public class p11 {
public static void main(String[] args) {
	char ch='A';
	int sp=5;
	for(int r=1;r<=5;r++) {
		ch='A';
		for(int k=1;k<=(sp-r);k++) {
			System.out.print(" ");
		}
		for(int c=1;c<=r;c++) {
			System.out.print((ch++)+" ");
		}
		System.out.println();
	}
}
}
