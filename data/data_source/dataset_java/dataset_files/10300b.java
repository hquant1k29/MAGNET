public class GPTCloneBench  {

public void makeGrid(int size)  {
	
    this.lines = size;
		
    grid = new Cell[size][size];
		    for (Cell[] row: grid) 
        for (int i = 0;
		 i < size;
		 i ++) 
            row[i] = new Cell();
		

	}


}