public class GPTCloneBench  {

 
public int solution (int X, int [] A)  {
	
    if (X > A.length) 
        return - 1;
		
    int [] isFilled = new int [X];
		
    fillArray(isFilled);
		
    int c = 0;
		
    for (int num : A)  {
		
        if (num <= X)  {
			
            if (isFilled[num - 1] == 0)  {
				
                isFilled[num - 1] = 1;
					
                c += 1;
					
                if (c == X) return num;
					
            
				}
        
			}
    
		}
    return - 1;
		

	}


}