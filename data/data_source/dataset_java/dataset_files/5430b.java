public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Bulldog bulldog = new Bulldog();
		
    Icelandic icelandic = new Icelandic();
		
    Animal animal = bulldog;
		
    Animal horseAnimal = new Icelandic();
		
    Bulldog upcastedAnimal = upcastToBulldog(animal);
		
    bulldog.saySomething ();
		
    bulldog.getTheBall ();
		
    upcastedAnimal.saySomething ();
		
    upcastedAnimal.getTheBall ();
		
    icelandic.saySomething ();
		
    icelandic.getTheBall ();
		
    try  {
		
        Bulldog upcastedBulldog = upcastToBulldog(horseAnimal);
			
    
		} catch (Exception ex)  {
		
        System.out.println (ex.getClass ().getSimpleName () + ": Obviously a horse is not a bulldog!");
			
    
		}

	}


}