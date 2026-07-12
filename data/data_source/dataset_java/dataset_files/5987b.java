public class GPTCloneBench  {

public int tortoiseMoves ()  {
	
    int ret = 0;
		
    switch (tGen ())  {
		
        case 1 :
        case 2 :
        case 3 :
        case 4 :
        case 5 :
            ret = 3;
			
            break;
			
        case 6 :
        case 7 :
        case 8 :
            ret = 1;
			
            break;
			
        case 9 :
        case 10 :
            ret = - 6;
			
            break;
			
        default :
            break;
			
    
		}
    return ret;
		

	}


}