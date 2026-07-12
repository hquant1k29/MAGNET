public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Greyhound greyhound = new Greyhound();
		
    Clydesdale clydesdale = new Clydesdale();
		
    Animal animal = greyhound;
		
    Animal horseAnimal = new Clydesdale();
		
    Greyhound upcastedAnimal = upcastToGreyhound(animal);
		
    greyhound.saySomething ();
		
    greyhound.getTheBall ();
		
    upcastedAnimal.saySomething ();
		
    upcastedAnimal.getTheBall ();
		
    clydesdale.saySomething ();
		
    clydesdale.getTheBall ();
		
    try  {
		
        Greyhound upcastedGreyhound = upcastToGreyhound(horseAnimal);
			
    
		} catch (Exception ex)  {
		
        System.out.println (ex.getClass ().getSimpleName () + ": Obviously a horse is not a greyhound!");
			
    
		}

	}


}