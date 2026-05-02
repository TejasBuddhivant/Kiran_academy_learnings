package HomeWork;



import java.util.Scanner;

public class All_ans {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n========== HOMEWORK MENU ==========");
			System.out.println("1. Sum of odd numbers (12–35)");
			System.out.println("2. Product of even numbers (12–35)");
			System.out.println("3. Squares (1–10)");
			System.out.println("4. Cubes (1–10)");
			System.out.println("5. Square of even numbers (111–123)");
			System.out.println("6. Square of odd numbers (111–123)");
			System.out.println("7. Cube of odd numbers (111–123)");
			System.out.println("8. Cube of even numbers (111–123)");
			System.out.println("9. Cube if divisible by 3 & 5 (111–123)");
			System.out.println("10. Square if divisible by 4 & 7 (111–123)");
			System.out.println("11. Exit");
			System.out.println("====================================");
			System.out.print("Enter your choice: ");

			int choice = sc.nextInt();

			System.out.println("------------------------------------");

			switch (choice) {
			case 1:
				sumOdd();
				break;
			case 2:
				productEven();
				break;
			case 3:
				square1to10();
				break;
			case 4:
				cube1to10();
				break;
			case 5:
				squareEven111to123();
				break;
			case 6:
				squareOdd111to123();
				break;
			case 7:
				cubeOdd111to123();
				break;
			case 8:
				cubeEven111to123();
				break;
			case 9:
				cubeDiv3And5();
				break;
			case 10:
				squareDiv4And7();
				break;
			case 11:
				System.out.println("✅ Thank you! Exiting...");
				sc.close();
				return;
			default:
				System.out.println("❌ Invalid choice! Enter again.");
			}
		}
	}

	// ===========================================================

	static void sumOdd() {
		int sum = 0;
		for (int i = 12; i <= 35; i++)
			if (i % 2 != 0)
				sum += i;

		System.out.println("Sum of odd numbers (12–35) = " + sum);
	}

	static void productEven() {
		long product = 1;
		for (int i = 12; i <= 35; i++)
			if (i % 2 == 0)
				product *= i;

		System.out.println("Product of even numbers (12–35) = " + product);
	}

	static void square1to10() {
		System.out.println("Squares from 1 to 10:");
		for (int i = 1; i <= 10; i++)
			System.out.println(i + "² = " + (i * i));
	}

	static void cube1to10() {
		System.out.println("Cubes from 1 to 10:");
		for (int i = 1; i <= 10; i++)
			System.out.println(i + "³ = " + (i * i * i));
	}

	static void squareEven111to123() {
		System.out.println("Square of even numbers (111–123):");
		for (int i = 111; i <= 123; i++)
			if (i % 2 == 0)
				System.out.println(i + "² = " + (i * i));
	}

	static void squareOdd111to123() {
		System.out.println("Square of odd numbers (111–123):");
		for (int i = 111; i <= 123; i++)
			if (i % 2 != 0)
				System.out.println(i + "² = " + (i * i));
	}

	static void cubeOdd111to123() {
		System.out.println("Cube of odd numbers (111–123):");
		for (int i = 111; i <= 123; i++)
			if (i % 2 != 0)
				System.out.println(i + "³ = " + (i * i * i));
	}

	static void cubeEven111to123() {
		System.out.println("Cube of even numbers (111–123):");
		for (int i = 111; i <= 123; i++)
			if (i % 2 == 0)
				System.out.println(i + "³ = " + (i * i * i));
	}

	static void cubeDiv3And5() {
		System.out.println("Cubes of numbers divisible by BOTH 3 and 5:");
		for (int i = 111; i <= 123; i++)
			if (i % 15 == 0)
				System.out.println(i + "³ = " + (i * i * i));
	}

	static void squareDiv4And7() {
		System.out.println("Squares of numbers divisible by BOTH 4 and 7:");
		for (int i = 111; i <= 123; i++)
			if (i % 28 == 0)
				System.out.println(i + "² = " + (i * i));

	}
}