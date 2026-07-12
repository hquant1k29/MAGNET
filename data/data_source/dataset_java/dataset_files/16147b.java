public class GPTCloneBench  {

public IntList get(int i)  {
	
    checkPositionIndex(i);
		
    return (i == 0) ? this : next.get(i - 1);
		

	}


}