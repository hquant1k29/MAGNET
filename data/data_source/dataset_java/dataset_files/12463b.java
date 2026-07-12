public class GPTCloneBench  {

public int tortoiseMoves ()  {
	
    return tGen () <= 5 ? 3 : (tGen () <= 8 ? 1 : (tGen () <= 10 ? -6 : 0));
		

	}


}