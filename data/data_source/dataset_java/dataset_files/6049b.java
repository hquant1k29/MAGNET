public class GPTCloneBench  {

public static void main (String [] argv) throws NoSuchMethodException, IllegalAccessException, IllegalArgumentException, InvocationTargetException  {
	
    String methodName;
		
    Method method;
		
    Main main;
		
    main = new Main ();
		
    if (argv.length == 0)  {
		
        methodName = "foo";
			
    
		} else  {
		
        methodName = "bar";
			
    
		}
    method = Main.class.getDeclaredMethod (methodName, int.class);
		
    main.car (method, 42);
		

	}


}