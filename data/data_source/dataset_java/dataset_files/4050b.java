public class GPTCloneBench  {

public int [] rotate (int [] array, int position)  {
	
    if (position > array.length) position = position % array.length;
		
    int [] result = new int [array.length];
		
    System.arraycopy (array, position + 1, result, 0, position);
		
    System.arraycopy (array, 0, result, position + 1, array.length - 1);
		
    array = result;
		
    return result;
		

	}


}