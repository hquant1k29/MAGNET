public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Processor processor = new PolyProcessor();
		
    loopLongValues(processor);
		
    loopStringValues(processor);
		
    generateBigNumber(processor);
		

	}


}