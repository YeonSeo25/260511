import java.util.Random;

public class InheritanceTest {

	public static void main(String[] args) {
		MyRandom rand = new MyRandom();
		int x = rand.nextInt(100);
		int y = rand.nextEven(100);
		System.out.println(x + "    " + y);
	}

}

class MyRandom extends Random {
	public int nextEven(int x) {
		while (true) {
			int n = super.nextInt(x);
			if (n%2==0) return n;
		}
	}
}
