package test03;

import java.time.Instant;

public class cytech03 {

	public static void main(String[] args) {
		
		long data = Instant.now().getEpochSecond();
		
		System.out.println(data);
		
		if(data % 2 == 0) {
			System.out.println("偶数です。");
		} else {
			System.out.println("奇数です。");
		}

	}

}
