public class GPTCloneBench  {

public static final void main (String...aArgs) {
	 
    log ("Generating 10 random integers in range 1..10.");
		 
    int START = 1, END = 10;
		 
    Random random = new Random();
		 
    for (Integer i=1;
		 i<=10;
		 i++) {
		 
        showRandomInteger(START, END, random);
			
    
		} 
    log ("Done");
		 

	}


}