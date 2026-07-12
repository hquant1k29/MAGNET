public class GPTCloneBench  {

//7.
public static void main (String...a)  {
	 
    System.out.println ("Input your string: ");
		
    Scanner scanner = new Scanner (System.in);
		 
    String strInput = scanner.nextLine ();
		 
    int [] alphabetCount = new int [256];
		 
  
    for (int i = 0;
		 i < strInput.length ();
		 i++)  {
		 
        alphabetCount[strInput.charAt (i)]++;
			 
    
		} 
  
    for (int i = 0;
		 i < 256;
		 i++)  {
		 
        char ch = (char)i;
			 
        if (alphabetCount[i] > 0)  {
			 
            if (alphabetCount[i] == 1)  {
				 
                System.out.print (ch);
					 
            
				} 
            else  {
				 
                System.out.print (ch + "" + alphabetCount[i]);
					 
            
				} 
        
			} 
    
		} 

	} 


}