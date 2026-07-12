public class GPTCloneBench  {

public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    Stack<Character> stack = new Stack<>();
		
    for (char c : str.toCharArray()) stack.push(c);
		
    for (char c : str.toCharArray())
        if (c != stack.pop()) return false;
		
    return true;
		

	}


}