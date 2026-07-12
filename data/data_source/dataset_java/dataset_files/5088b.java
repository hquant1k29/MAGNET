public class GPTCloneBench  {

 public static void main (String [] args)  {
	 
    short a = 5;
		 
    short b = 4;
		
    String expression = "a * b";
		 
    JexlEngine jexl = new JexlEngine ();
		 
    Expression expr = jexl.createExpression (expression);
		 
    JexlContext context = new JexlContext ();
		 
    context.set ("a", a);
		 
    context.set ("b", b);
		 
    Long result = (Long) expr.evaluate (context);
		 
    System.out.println ("The answer is: " + result);
		

	} 


}