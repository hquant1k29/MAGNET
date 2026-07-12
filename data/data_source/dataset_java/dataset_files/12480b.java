public class GPTCloneBench  {

 public static void main(String...a)  {
	
    System.out.println("Enter the String");
		
    Scanner sc = new Scanner(System.in);
		
	 String str = sc.nextLine();
		
	int[] count = new int[256];
		 
	for(int i = 0;
		i < str.length();
		i++)
	   count[str.charAt(i)]++;
		 
	for (int i = 0;
		i < 256;
		 i++)  {
		
	    if (count[i] > 0)  {
			  
	        char ch = (char)i;
				 
	        if (count[i] == 1) 
	            System.out.print(ch);
				
	        else
	           System.out.print(ch + "" + count[i]);
				
	    
			} 
    
		} 

	}


}