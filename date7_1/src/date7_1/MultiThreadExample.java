package date7_1;
class Bank{
	static int money=0;
	static void add0neYen() {
		money++; //moneyを1加える
//		System.out.println(money);
	}
}

//Customer
class Customer extends Thread{
	public void run() {
		for(int i=0; i<10000; i++) {
			Bank.add0neYen();
		}
	}
}
public class MultiThreadExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Thread
				Customer []customers= new Customer[100];
				for(int i=0; i<100; i++) {
					customers[i]= new Customer();
					customers[i].start();
				}
				for(int i=0; i<100; i++) {
					try {
						customers[i].join();
					}catch(InterruptedException e) {
						System.out.println(e);
					}
				}//end of for
				System.out.println("Backmoney= " + Bank.money);
	}

}
