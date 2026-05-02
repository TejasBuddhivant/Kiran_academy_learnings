package HomeWork;

public class Product_odd {
	public static void main(String[] args) {
		int product = 1;

		for (int i = 21; i >= 15; i--) {
			if (i % 2 != 0) {

				System.out.println(product + " * " + i);
				product = product * i;

				System.out.println(":" + product);
			}
			System.out.println(product);

		}
	}
}
