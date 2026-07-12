public class GPTCloneBench  {

 public static void main (String [] args)  {
	 
    BigInteger a = new BigInteger ("5");
		 
    BigInteger b = new BigInteger ("4");
		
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