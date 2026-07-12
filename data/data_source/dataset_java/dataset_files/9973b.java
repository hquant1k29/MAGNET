public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Integer n = Integer.parseInt (args [0]);
		
    Stack<Integer> stack = new Stack<>();
		
    while (System.in.available() > 0)
     {
		
        stack.push(System.in.readInt());
			
    
		}
    while (stack.size() > n)
     {
		
        stack.pop();
			
    
		}
    System.out.println(stack.peek().toString());
		

	}


}