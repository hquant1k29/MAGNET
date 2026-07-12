public class GPTCloneBench  {

public static void main(String[] args)  {
	
    List<String> list = new ArrayList<String>();
		
    Scanner stdin = new Scanner(System.in);
		
    while (true)  {
		
        System.out.println("Current list is " + list);
			
        System.out.println("Add more? (y/n)");
			
        if (stdin.next().charAt(0) == 'y')  {
			
            System.out.println("Enter : ");
				
            list.add(stdin.next());
				
        
			} else  {
			
            break;
				
        
			}
    
		}
    String[] arr = list.toArray(new String[0]);
		
    System.out.println("List is " + list);
		
    System.out.println("Array is " + Arrays.toString(arr));
		
    stdin.close();
		

	}


}