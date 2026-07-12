public class GPTCloneBench  {

public void makeGrid(int size)  {
	
    this.lines = size;
		
    grid = new Cell[size][size];
		    IntStream.range(0, size).forEach(i -> 
            IntStream.range(0, size).forEach(j -> grid[i][j] = new Cell())
    );
		

	}


}