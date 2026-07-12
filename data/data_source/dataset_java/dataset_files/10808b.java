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
		
    List<Integer> list = new ArrayList<>(Arrays.asList(a));
		
    List < Integer > distinctList = list.stream().distinct().collect(Collectors.toList());
		
    for (Integer el : distinctList)  {
		
        System.out.println(el);
			
    
		}

	}


}