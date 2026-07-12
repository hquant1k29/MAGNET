public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    System.out.println("Enter size of array: ");
		
    BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		
    int n = Integer.parseInt(in.readLine());
		
    HashSet<Integer> a = new LinkedHashSet<>();
		
    for (int i = 0;
		 i < n;
		 ++i)  {
		
        System.out.println("Enter element: ");
			
        int x = Integer.parseInt(in.readLine());
			
        a.add(x);
			
    
		}
    a.stream().sorted().forEach(System.out::println);
		

	}


}