public class GPTCloneBench  {

public int tortoiseMoves ()  {
	
    int ret;
		
    if (tGen () == 1 || tGen () == 2 || tGen () == 3 || tGen () == 4 || tGen () == 5)  {
		
        ret = 3;
			
    
		}
    else if (tGen () == 6 || tGen () == 7 || tGen () == 8)  {
		
        ret = 1;
			
    
		}
    else if (tGen () == 9 || tGen () == 10)  {
		
        ret = - 6;
			
    
		}
    else  {
		
        ret = 0;
			
    
		}
    return ret;
		

	}


}