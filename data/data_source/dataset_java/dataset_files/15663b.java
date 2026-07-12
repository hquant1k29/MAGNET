public class GPTCloneBench  {

public static void main(String args[])  {
	
    List<Integer> list = Arrays.asList(33, 55, 13, 46, 87, 42, 10, 34, 43, 56);
		
    List<Integer> large = new ArrayList<>();
		
    for (int i = 0;
		 i < 5;
		 i++)  {
		
        int max = Collections.max(list);
			
        large.add(max);
			
        list.set(list.indexOf(max), Integer.MIN_VALUE);
			
        System.out.println("Largest " + i + " : " + large.get(i));
			
    
		}

	}


}