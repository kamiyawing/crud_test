package test04;

import java.time.Instant;

public class cytech04 {

	public static void main(String[] args) {
		
		long data = Instant.now().getEpochSecond();
		
		System.out.println(data);
		
		// switch文では、式で評価した値はint型などの整数型かString型か列挙型出なければならないため、int型へキャスト
		switch((int)data % 2) {
		case 0:
			System.out.println("偶数です。");
			break;
			
		default:
			System.out.println("奇数です");
			break;
		}

	}

}
