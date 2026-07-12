public class GPTCloneBench  {

public int tortoiseMoves ()  {
	
    int[] movements =  {
		3, 1, -6
		};
    int tGenValue = tGen();
		
    return movements[(tGenValue > 5 ? (tGenValue > 8 ? 2 : 1) : 0)];
		

	}


}