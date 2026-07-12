public class GPTCloneBench  {

static void merge(int[] a, int[] l, int[] r)  {
	
    PriorityQueue<Integer> pq = new PriorityQueue<>();
		
    for (int num : l)  {
		
        pq.add(num);
			
    
		}
    for (int num : r)  {
		
        pq.add(num);
			
    
		}
    for(int i = 0;
		 i < a.length;
		 i++)  {
		
        a[i] = pq.poll();
			
    
		}

	}


}