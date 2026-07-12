public class GPTCloneBench  {

 public static void main (final String [] argv) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, IllegalArgumentException  {
	
    final String methodName;
		
    final Method method;
		
    final Main main;
		
    main = new Main ();
		    if (argv.length == 0)  {
		
        methodName = "foo";
			
    
		} else  {
		
        methodName = "bar";
			
    
		}
    method = Main.class.getDeclaredMethod (methodName, new Class []  {
		 int.class 
		});
		
    main.car (method, 42);
		

	}


}