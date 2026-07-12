public class GPTCloneBench  {

public static void main (String...args)  {
	
    Processor processor = new AdvancedProcessor ();
		
    loopLongValues(processor);
		
    loopStringValues(processor);
		
    generateBigNumber(processor);
		

	}


}