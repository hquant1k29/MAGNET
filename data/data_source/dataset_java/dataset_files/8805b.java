public class GPTCloneBench  {

 public static void main (String [] args)  {
	 
    int a = 5;
		 
    int b = 4;
		
    String expression = "a * b";
		 
    SimpleJexl jexl = new SimpleJexl ();
		 
    Expression expr = jexl.createExpression (expression);
		 
    Map map = new HashMap ();
		 
    map.put ("a", a);
		 
    map.put ("b", b);
		 
    Object result = expr.evaluate (map);
		 
    System.out.println ("The answer is: " + result);
		

	} 


}