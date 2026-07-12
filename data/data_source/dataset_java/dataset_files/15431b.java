public class GPTCloneBench  {

public int tortoiseMoves ()  {
	
    int tortiseCase = tGen();
		
    return (tortiseCase <= 5) ? 3 : (tortiseCase <= 8 ? 1 : (tortiseCase <= 10 ? -6 : 0));
		

	}


}