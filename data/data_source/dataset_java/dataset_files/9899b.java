public class GPTCloneBench  {

public int [] solution (String input, int [] P, int [] Q)  {
	
    final int [] integerInput = generateIntegerInput (input);
		
    int [] result = new int [P.length];
		
    solution (integerInput, P, Q, result);
		
    return result;
		

	}


}