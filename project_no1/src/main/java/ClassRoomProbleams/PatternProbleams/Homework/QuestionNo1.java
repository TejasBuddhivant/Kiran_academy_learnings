package ClassRoomProbleams.PatternProbleams.Homework;

public class QuestionNo1 {
public static void main(String[] args) {
	int spaces=5;
	for(int i=1;i<=5;i++) {
		for(int j=1;j<=(spaces-i);j++) {
			System.out.print("  ");
		}
		for(int k=1;k<=i;k++) {
			System.out.print("* ");
		}
		System.out.println();
	}
}
}
