public class GPTCloneBench  {

public void makeGrid(int size)  {
	
    this.lines = size;
		
    grid = new Cell[size][size];
		    Arrays.stream(grid).forEach(cells -> Arrays.fill(cells, new Cell()));
		

	}


}