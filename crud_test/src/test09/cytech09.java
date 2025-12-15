package test09;

public class cytech09 {

	public static void main(String[] args) {
		
		int[][] testScore = {{50, 30, 100, 0}, {55, 66, 77, 88}, {11, 12, 13, 14}, {20, 21, 22, 23}, {1, 2, 3, 4}};
		
		for(int i = 0; i < testScore.length; i++) {
				System.out.println("学生番号" + (i + 1)  + "の国語の点数は" + testScore[i][0] + "点です。");
				System.out.println("学生番号" + (i + 1)  + "の数学の点数は" + testScore[i][1] + "点です。");
				System.out.println("学生番号" + (i + 1)  + "の理科の点数は" + testScore[i][2] + "点です。");
				System.out.println("学生番号" + (i + 1)  + "の社会の点数は" + testScore[i][3] + "点です。");
		}
		
	}

}
