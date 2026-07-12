public class GPTCloneBench  {

public void makeGrid(int size)  {
	
    this.lines = size;
		
    grid = new Cell[size][size];
		    for(int[] row : grid) {
		
        Arrays.fill(row, new Cell());
			
    
		}

	}


}