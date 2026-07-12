public class GPTCloneBench  {

 public static final void main (String...aArgs)  {
	
    log ("Generating 100 random integers in range 1..100.");
		
    int START = 1;
		
    int END = 100;
		
    Random randomGenerator = new Random ();
		
    for (int idx = 1;
		
    idx <= 100;
		 ++ idx)  {
		
        showRandomInteger (START, END, randomGenerator);
			
    
		}
    log ("Done");
		

	}


}