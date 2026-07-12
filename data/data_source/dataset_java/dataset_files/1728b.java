public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int number = 0;
		
    String contents = "this line has several is is words";
		
    String [] splitup = contents.split (" ");
		
    for (int i = 0;
		 
    i <= splitup.length - 1;
		 i ++)  {
		
        if (splitup [i].equals ("is"))  {
			
            number ++;
				
        
			}
    
		}
    System.out.println (number);
		

	}


}