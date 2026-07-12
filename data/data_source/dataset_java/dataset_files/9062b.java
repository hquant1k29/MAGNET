public class GPTCloneBench  {

 public static void main (String [] args)  {
	 
    int a = 5;
		 
    int b = 4;
		
    String expression = "a * b";
		 
    JexlEngine jexl = new JexlEngine ();
		 
    Expression expr = jexl.createExpression (expression);
		 
    JexlContext context = new JexlContext ();
		 
    context.set ("a", new Integer (a));
		 
    context.set ("b", new Integer (b));
		 
    Long result = (Long) expr.evaluate (context);
		 
    System.out.println ("The answer is: " + result);
		

	}


}