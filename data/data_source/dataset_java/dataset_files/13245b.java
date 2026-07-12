public class GPTCloneBench  {

public int tortoiseMoves ()  {
	
    int tGenValue = tGen();
		
    return tGenValue < 6 ? 3 : tGenValue < 9 ? 1 : tGenValue < 11 ? -6 : 0;
		

	}


}