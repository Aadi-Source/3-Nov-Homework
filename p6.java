package Homework3NOV;

public class p6 {
public static void main(String[] args) {
	int n=7;
	
	for(int r=1;r<=n;r++) {
		int num=r;
		for(int c=1;c<=n;c++) {
			System.out.print(num + " ");
			num++;
			if(num>n) {
				num=1;
			}
		}
		System.out.println();
	}
}
}
