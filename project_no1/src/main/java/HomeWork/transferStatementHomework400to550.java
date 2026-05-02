package HomeWork;

public class transferStatementHomework400to550 {

	public static void main(String[] args) {
		for(int k = 400;k<=550;k++) {
			if(k%4==0 && k%7==0) {
				continue;
			}
			System.out.println(k);
		}
	}
}
