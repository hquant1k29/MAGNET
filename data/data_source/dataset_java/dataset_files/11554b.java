public class GPTCloneBench  {

public static void main(String[] args)  {
	
    final int COUNT = 7;
		
    Scanner sc = new Scanner(System.in);
		
    LinkedHashMap<String, TreeSet<String>> treesetArray = new LinkedHashMap<String, TreeSet<String>>();
		
    for (int i = 0;
		 i < COUNT;
		 i++)  {
		
        String category = sc.next();
			
        int n = sc.nextInt();
			
        TreeSet<String> set = new TreeSet<String>();
			
        for (int j = 0;
			 j < n;
			 j++)  {
			
            set.add(sc.next());
				
        
			}
        treesetArray.put(category, set);
			
    
		}
    treesetArray.forEach((key, value) -> System.out.println(key + " " + value));
		

	}


}