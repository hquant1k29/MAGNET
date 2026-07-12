public class GPTCloneBench  {

public int tortoiseMoves()  {
	
    int num = tGen();
		
    if (num >= 1 && num <= 5)
        return 3;
		
    if (num >= 6 && num <= 8)
        return 1;
		
    if (num >= 9 && num <= 10)
        return -6;
		
    return 0;
		

	}


}