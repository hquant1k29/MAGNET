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
    Vector<Integer> vector = new Vector<Integer>();
		
    for (int i = 0;
		 i <= b;
		 i++)  {
		
        vector.addElement(a[i]);
			
    
		}
    for (Integer el : vector)  {
		
        System.out.println(el);
			
    
		}

	}


}