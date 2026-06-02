package lecture1.algorithm;

import java.util.Scanner;

public class Stars {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num = 0;

		while(true) {
			System.out.print("数字を入力してください:");
			num = scan.nextInt();
			if( num < 6 && num > 0 ) {
				showStars(num);
				scan.close();
				return;
			}else {
				System.out.println("範囲外の数字です");
			}
		}		

	}
	static void showStars(int num) {
		for(int i = 0; i< num; i++) {
			System.out.print("★");
		}
		for(int i = num; i<5; i++) {
			System.out.print("☆");
		}
	}

}
