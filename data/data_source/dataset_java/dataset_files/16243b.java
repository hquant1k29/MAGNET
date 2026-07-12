public class GPTCloneBench  {

char wf ()  {
	
    java.util.Scanner sc = new java.util.Scanner(System.in);
		
    char ch;
		
    while (true)  {
		
        System.out.println("What is your choice? (x/o)");
			
        ch = sc.next().charAt(0);
			
        if (ch=='x' || ch=='o') break;
			
    
		} 
    return ch;
		

	}


}