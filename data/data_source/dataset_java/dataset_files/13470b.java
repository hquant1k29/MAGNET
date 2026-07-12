public class GPTCloneBench  {

public static void main(String[] args) {
	
    String pwd = "admin";
		
    for(int i = 3;
		 i > 0;
		 i--) {
		
        System.out.print("Enter the pass: ");
			
        String enteredPwd = new Scanner(System.in).nextLine();
			
        if(!pwd.equals(enteredPwd)) {
			
            System.out.println("Failed attempt, remaining - " + (i-1));
				
        
			} else  {
			
            System.out.println("Access allowed");
				 
            return;
				
        
			} 
    
		}
    System.out.println("Access prohibited");
		 

	}


}