public class GPTCloneBench  {

public static int[] sort(int[] arr)  {
	
    PriorityQueue<Integer> pq = new PriorityQueue<>();
		
    for(int num: arr)  {
		
        pq.add(num);
			
    
		}
    int i = 0;
		
    while(!pq.isEmpty()) {
		
        arr[i++] = pq.poll();
			
    
		}
    return arr;
		

	}


}