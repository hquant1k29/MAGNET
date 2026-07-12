public class GPTCloneBench  {

public static final void main (String...aArgs)  {
	
    log ("Generating 10 random integers in range 5..15.");
		
    int START = 5;
		
    int END = 15;
		
    Random randomGenerator = new Random ();
		
    for (int idx = 1;
		
    idx <= 10;
		 ++ idx)  {
		
        showRandomInteger (START, END, randomGenerator);
			
    
		}
    log ("Done");
		

	}


}