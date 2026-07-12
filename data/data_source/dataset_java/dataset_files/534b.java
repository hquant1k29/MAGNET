public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    final int fakeConstructorArg = 25;
		
    Object a = new Object ()  {
		
         {
			
            System.out.println ("argument = " + fakeConstructorArg);
				
        
			}
    
		}
    ;
		

	}


}