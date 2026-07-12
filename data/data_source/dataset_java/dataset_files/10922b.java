public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int[] arr =  {
		9, 5, 4, 3, 2, 1, 34, 53
		};
    int key = 4;
		
    java.util.PriorityQueue<Integer> heap1 = new java.util.PriorityQueue<>();
		
    java.util.PriorityQueue<Integer> heap2 = new java.util.PriorityQueue<>();
		
    for (int num : arr)  {
		
        if (num <= key) heap1.add(num);
			
        else heap2.add(num);
			
    
		}
    heap1.forEach(e -> System.out.println("B = " + e));
		
    heap2.forEach(e -> System.out.println("C = " + e));
		

	}


}