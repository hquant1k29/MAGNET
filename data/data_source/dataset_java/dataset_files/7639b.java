public class GPTCloneBench  {

 public static void main (String args []) throws Exception  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.println ("enter size of the array");
		
    int l = Integer.parseInt (br.readLine ());
		
    int [] a = new int [l];
		
    for (int i = 0;
		
    i < l;
		 i ++)  {
		
        System.out.println ("enter a element");
			
        int el = Integer.parseInt (br.readLine ());
			
        a [i] = el;
			
    
		}
    Arrays.sort(a);
		 
    int b = 0;
		
    a [b] = a [0];
		
    for (int i = 1;
		
    i < l;
		 i ++)  {
		
        if (a [b] != a [i])  {
			
            b ++;
				
            a [b] = a [i];
				
        
			}
    
		}
    HashMap<Integer, Integer> map = new HashMap<>();
		  
    for (int i = 0;
		 i <= b;
		 i++)  {
		
        if (!map.containsKey(a[i]))
            map.put(a[i], 1);
			
    
		}
    for (Integer key : map.keySet())
        System.out.println(key);
		

	}


}