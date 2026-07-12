public class GPTCloneBench  {

public void makeGrid(int size)  {
	
    this.lines = size;
		
    grid = new Cell[size][size];
		    for (int index = 0;
		 index < size*size;
		 index++)  {
		
        grid[index / size][index % size] = new Cell();
			
    
		}

	}


}