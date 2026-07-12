public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    BitSet emptyPosition = new BitSet(X);
		
    int i = 0;
		
    for (int value : A)  {
		
        if (value <= X && !emptyPosition.get(value - 1))  {
			
            emptyPosition.set(value - 1);
				
            if (--X == 0)  {
				
                return i;
					
            
				}
        
			}
        i++;
			
    
		}
    return -1;
		

	}


}