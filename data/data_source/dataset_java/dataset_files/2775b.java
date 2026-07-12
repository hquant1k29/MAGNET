public class GPTCloneBench  {

public static int algebraicScore (final String dnaStrandA, final String dnaStrandB)  {
	
    final char [] strandA;
		
    final char [] strandB;
		
    final int matchIndexes;
		
    strandA = dnaStrandA.toCharArray ();
		
    strandB = dnaStrandB.toCharArray ();
		
    matchIndexes = score (strandA, strandB, 0, 0);
		
    return (matchIndexes);
		

	}


}