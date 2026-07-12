public class GPTCloneBench  {

 public static final void main (String...aArgs)  {
	
   log ("Generating 3 random integers in range 90..100.");
		
    int START = 90;
		
    int END = 100;
		
    Random randomGenerator = new Random ();
		
    for (int idx = 1;
		
    idx <= 3;
		 ++ idx)  {
		
        showRandomInteger (START, END, randomGenerator);
			
    
		}
    log ("Done");
		

	}


}