package ClassRoomProbleams.PatternProbleams.Homework;

public class QuestionNo7 {
public static void main(String[] args) {
	for(int j=1;j<=5;j++) {
		for(int k=1;k<=5;k++) {
			if(k==1 || k==5 || j==1 ||j==5) {
				System.out.print("* ");
			}
			else
				System.out.print("  ");
		}
		System.out.println();
	}
}
}
