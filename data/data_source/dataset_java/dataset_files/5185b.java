public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int amount = 0;
		
    String statement = "reading a sentence with is is phrases";
		
    String [] divided = statement.split (" ");
		
    for (int i = 0;
		 
    i <= divided.length - 1;
		 i ++)  {
		
        if (divided [i].equals ("is"))  {
			
            amount ++;
				
        
			}
    
		}
    System.out.println (amount);
		

	}


}