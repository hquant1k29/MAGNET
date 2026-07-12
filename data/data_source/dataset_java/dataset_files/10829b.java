public class GPTCloneBench  {

static void merge(int[] a, int[] l, int[] r)  {
	
    Deque<Integer> deque = new ArrayDeque<>();
		
    for (int num : l)  {
		
        deque.addLast(num);
			
    
		}
    for (int num : r)  {
		
        deque.addLast(num);
			
    
		}
    int i = 0;
		
    while (!deque.isEmpty())  {
		
        a[i++] = deque.removeFirst();
			
    
		}
    Arrays.sort(a);
		

	}


}