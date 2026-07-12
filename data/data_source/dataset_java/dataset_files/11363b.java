public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
		
    System.out.println("Enter size of array: ");
		
    int size = Integer.parseInt(bufferedReader.readLine());
		
    int[] array = new int[size];
		
    for (int i = 0;
		 i < size;
		 i++)  {
		
        System.out.println("Enter element: ");
			
        array[i] = Integer.parseInt(bufferedReader.readLine());
			
    
		}
    array = Arrays.stream(array).sorted().distinct().toArray();
		
    Arrays.stream(array).forEach(System.out::println);
		

	}


}