public class GPTCloneBench  {

 public int tortoiseMoves()  {
	
    int num = tGen();
		
    if (num <= 5 && num >= 1)
        return 3;
		
    else if (num <= 8)
        return 1;
		
    else if (num <= 10)
        return -6;
		
    else 
        return 0;
		

	}


}