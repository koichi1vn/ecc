package date4_24_1;

public class SleepExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=0;i<50;i++) {
			try {
				Thread.sleep(1000);//1000m秒=1秒スレッドを止まる
			}catch(InterruptedException e) {
				System.out.println(e);
			}
			System.out.println("*"+"("+i+")");
		}
	}

}
