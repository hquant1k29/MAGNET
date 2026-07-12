public class GPTCloneBench  {

 public int tortoiseMoves ()  {
	
    int currentPosition = tGen ();
		
    int positionChange = 0;
		    switch (currentPosition)  {
		
        case 1:
        case 2:
        case 3:
        case 4:
        case 5:
            positionChange = 3;
			
            break;
			
        case 6:
        case 7:
        case 8:
            positionChange = 1;
			
            break;
			
        case 9:
        case 10:
            positionChange = -6;
			
            break;
			
        default:
            positionChange = 0;
			
            break;
			
    
		}
    return currentPosition + positionChange;
		

	}


}