public class GPTCloneBench  {

 public static void main (String [] args)  {
	 
    BigDecimal a = new BigDecimal ("5");
		 
    BigDecimal b = new BigDecimal ("4");
		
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