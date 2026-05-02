package HomeWork;

public class ifelseforlader {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     for(int k=1;k<=200;k++) {
    	 if(k%3==0 && k%5==0) {
    		 System.err.println("Mango and apple");
    	 }
    	 else if(k%3==0) {
    		 System.out.println("mango");
    	 }
    	 else if(k%5==0) {
    		 System.out.println("apple");
    		 
    	 }
    	 else {
    		 System.out.println(k);
    	 }
     }
	}

}
