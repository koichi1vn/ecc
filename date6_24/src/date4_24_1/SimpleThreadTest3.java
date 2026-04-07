package date4_24_1;
class MyThread3 extends Thread{
	public void run() {
		for(int i=0;i<1000;i++) {
			System.out.println("MyThread3のrunメソッド("+i+")");
		}
	}
}
public class SimpleThreadTest3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MyThread3 t=new MyThread3();
		t.start();
		try {
			t.join();
		}catch(InterruptedException e) {
			System.out.println(e);
		}
		for(int i=0;i<100;i++) {
			System.out.println("SimpleThreadTest3("+i+")");
		}
	}

}
