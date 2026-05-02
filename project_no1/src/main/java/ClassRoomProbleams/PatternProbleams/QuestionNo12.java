package ClassRoomProbleams.PatternProbleams;

public class QuestionNo12 {
public static void main(String[] args) {
	int spaces=5;
	for(int k=1;k<=5;k++) {
		for(int i=1;i<=spaces-k;i++)
		{
			System.out.print("   ");
		}
		for(int j=1;j<=k;j++) {
			System.out.print(" * ");
		}
		System.out.println();
	}
}
}
