public class GPTCloneBench  {

 public void makeGrid (int size)  {
	
    this.lines = size;
		
    grid = new Cell [size] [size];
		
    for (int x = 0;
		
    x < size;
		 x++)  {
		
        for (int y = 0;
			
        y < size;
			 y++)  {
			
            grid [x] [y] = new Cell ();
				
        
			}
    
		}

	}


}