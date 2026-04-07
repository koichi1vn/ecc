package date7_1;
/*(1)スレッドを作る*/
class MyThread extends Thread{
	//Threadの処理を書く
	public void run() {
		for(int i=0; i<100; i++) {
			System.out.println("("+i+")I want to go home");
		}
	}
}

/*(2)スレッドを作る*/
class MyThread2 implements Runnable{
	public void run() {
		for(int i=0; i<100; i++) {
			System.out.println("("+i+")I want to get good score");
		}
	}
}
public class ThreadReview {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//(1)Threadを作成
				MyThread t= new MyThread();
				t.start();
				//(2)Threadを作成
				MyThread2 t2= new MyThread2();
				Thread thread= new Thread(t2);
				thread.start();
				//Threadが終わってから実行する
				try{
					t.join();
				}catch(InterruptedException e) {
					System.out.println(e);
				}
				for(int i=0; i<100; i++) {
					System.out.println("("+i+")I want to make money");
				}

	}

}
