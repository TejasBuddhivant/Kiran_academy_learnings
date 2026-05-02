package ClassRoomProbleams.PatternProbleams.Homework;

public class PatternProbleamSeries {

	public static void main(String[] args) {
		int num=20;
		int n1=10,n2=6,temp=4;
		for(int i=1;i<=7;i++) {
			
				System.out.print(i+" ");	
		}

		for(int i=8;i<=num;i++) {
			if(i%2==0) {
				System.out.print(n1+" ");
				n1=n1+n2;
				n2=n2+temp;
				temp=temp+2;
			
//				System.out.print("*");
			}
			if(i%2!=0) {
				System.out.print(i+" ");
			}
	
		}
	}
}
