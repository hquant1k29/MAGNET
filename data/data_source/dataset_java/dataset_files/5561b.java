public class GPTCloneBench  {

public int tortoiseMoves()  {
	
    int moves = 0;
		    switch (tGen())  {
		
        case 1: case 2: case 3: case 4: case 5:
            moves = 3;
			
            break;
			
        case 6: case 7: case 8:
            moves = 1;
			
            break;
			
        case 9: case 10:
            moves = -6;
			
            break;
			
        default:
            moves = 0;
			
            break;
			
    
		}    return moves;
		

	}


}