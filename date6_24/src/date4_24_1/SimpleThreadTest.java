package date4_24_1;
class MyThread extends Thread{
	public void run() {
		for(int i=0;i<100;i++) {
			System.out.println("MyThread run メソッド("+i+")");
		}
	}
}
public class SimpleThreadTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// TODO 自動生成されたメソッド・スタブ
				//Threadを作る
				MyThread t=new MyThread();
				t.start();
				//Thread1
				for(int i=0;i<100;i++) {
					System.out.println("SimpleThreadTestのmainメソッド("+i+")");
				}
	}

}
