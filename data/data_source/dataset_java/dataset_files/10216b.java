public class GPTCloneBench  {

 public void makeGrid (int size)  {
	
    this.lines = size;
		
    grid = new Cell [size] [size];
		
    int x = 0;
		
    while (x < size)  {
		 
        int y = 0;
			 
        while (y < size)  {
			
            grid [x] [y] = new Cell ();
				
            y++;
				
        
			}
        x++;
			
    
		}

	}


}