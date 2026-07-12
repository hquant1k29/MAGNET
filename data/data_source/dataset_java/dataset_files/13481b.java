public class GPTCloneBench  {

public void makeGrid(int size)  {
	
    lines = size;
		
    grid = new Cell[size][];
		    for (int i = 0;
		 i < size;
		 i ++)
        grid[i] = new Cell[size];
		
        
    for(Cell[] c: grid)
        Arrays.fill(c, new Cell());
		

	}


}