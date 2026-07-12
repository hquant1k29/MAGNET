public class GPTCloneBench  {

public int tortoiseMoves ()  {
	
    int tortoiseCase = tGen();
		
    return 14 - Math.min(14, 2 * tortoiseCase + 2 * Math.max(0, tortoiseCase - 8));
		

	}


}