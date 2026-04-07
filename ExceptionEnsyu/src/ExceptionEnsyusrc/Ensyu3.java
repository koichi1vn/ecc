package ExceptionEnsyusrc;

class InvalidAgeException extends Exception{

	InvalidAgeException(String message){

		super(message);

	}

}

public class Ensyu3 {
 
	public static void main(String[] args) {

		// TODO 自動生成されたメソッド・スタブ

		int age=-10;

		try {

			if(age<0) {

				throw new InvalidAgeException("年齢にマイナスの値はおかしいです");

			}

		}catch(InvalidAgeException e) {

			System.out.println("例外をキャッチしまた");

			System.out.println("msg="+e.getMessage());

			System.out.println(e);

		}
 
	}
 
}

 