public class GPTCloneBench  {

public static void main(String[] args)  {
	
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
    List<Integer> list = new LinkedList<>();
		
    String line;
		
    System.out.println("Enter values: ");
		
    try  {
		
        while ((line = reader.readLine()) != null && !line.isEmpty())  {
			
            list.add(Integer.valueOf(line));
				
        
			}
    
		} catch(IOException e)  {
		
        e.printStackTrace();
			
    
		}
    Integer[] array = list.toArray(new Integer[0]);
		
    Arrays.stream(array).forEach(System.out :: println);
		

	}


}