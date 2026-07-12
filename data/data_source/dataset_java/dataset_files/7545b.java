public class GPTCloneBench  {

public int solution(int target, int[] array)  {
	
	int length = array.length;
		
	boolean[] visited = new boolean[target];
		
	int count = 0;
		 //count current reached number
	int index = -1;
		
	
	for (int i = 0;
		 i < length;
		 i++)  {
		
		if(array[i] <=target && visited[array[i]-1] == false)  {
			
			visited[array[i]-1] = true;
				
			count++;
				
			
			if(count == target)  {
				
				index = i;
					
				break;
					
			
				}
		
			}
	
		} 
	return index;
		 // -1 if not found

	}


}