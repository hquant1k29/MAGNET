public class GPTCloneBench  {

public static void main (final String [] arguments) throws NoSuchMethodException, IllegalAccessException, IllegalArgumentException, InvocationTargetException  {
	
    final String nameOfMethod;
		
    final Method saidMethod;
		
    final Main mainObject;
		
    mainObject = new Main ();
		
    if (arguments.length == 0)  {
		
        nameOfMethod = "foo";
			
    
		} else  {
		
        nameOfMethod = "bar";
			
    
		}
    saidMethod = Main.class.getDeclaredMethod (nameOfMethod, int.class);
		
    mainObject.car (saidMethod, 42);
		

	}


}