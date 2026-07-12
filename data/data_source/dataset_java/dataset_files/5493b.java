public class GPTCloneBench  {

public static void main (String...args)  {
	
    List<int[]> array = new ArrayList<int[]>();
		
    Scanner input = new Scanner (System.in);
		
    out.println ("Enter n:");
		
    int n = input.nextInt ();
		
    out.println ("Enter m:");
		
    int m = input.nextInt ();
		
    out.println ("Enter the values:");
		
    for (int i = 0;
		 i < n;
		 i++)  {
		
        int[] list = new int[m];
			
        array.add(list);
			
        for (int j = 0;
			 j < m;
			 j++)  {
			
            list[j] = input.nextInt();
				
        
			}
    
		}
    out.println("Result:");
		
    for(int i = 0;
		 i < n;
		 i++) {
		
        for(int j = 0;
			 j < m;
			 j++) {
			
            out.println(array.get(i)[j]);
				
        
			}
    
		}

	}


}