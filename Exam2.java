//import java.util.Random;

public class Exam2 {
	public static void main(String[] args) {
		
		int[][] arr = new int[3][4]; // 2차원 배열 3x4 선언
		int sum = 0; //합 변수 선언
		
//		Random random = new Random(); math 말고도 random 사용 가능
		
		for (int i = 0; i < arr.length; i++) { //행 반복
			for (int j = 0; j <= arr.length; j++) { //열 반복
				
				int num = (int)(Math.random()*10);//Math.random 함수로 0~9 랜덤 숫자 형성
				arr[i][j] = num; //2차원 배열에 랜덤 숫자 저장
				System.out.print(arr[i][j] + "\t"); //배열 출력
				sum += arr[i][j]; //합 계산
			}
			System.out.println();//줄 바꿈
		}
		
		System.out.println("합은 " + sum);
	}
}
