public class GPTCloneBench  {

public void printSquare(int min, int max)  {
	
    StringBuilder square = new StringBuilder();
		
    for(int i = min;
		 i <= max;
		 i++)  {
		
        for(int j = min;
			 j <= max;
			 j++)  {
			
            square.append((j < i) ? j : (j - min + i) % (max - min + 1));
				
        
			}
        square.append("\n");
			
    
		}
    System.out.print(square.toString());
		

	}


}