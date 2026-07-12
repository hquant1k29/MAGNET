public class GPTCloneBench  {

 public void makeGrid (int size)  {
	
    this.lines = size;
		
    grid = new Cell[size][size];
		
    int i = 0;
		
    while (i < size)
        for (int j = 0;
		 j < size;
		 j++) 
            grid[i][j] = new Cell();
		
        i++;
		

	}


}