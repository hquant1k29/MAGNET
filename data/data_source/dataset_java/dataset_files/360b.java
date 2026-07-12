public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Labrador labrador = new Labrador();
		
    Fjord fjord = new Fjord();
		
    Animal animal = labrador;
		
    Animal horseAnimal = new Fjord();
		
    Labrador upcastedAnimal = upcastToLabrador(animal);
		
    labrador.saySomething ();
		
    labrador.getTheBall ();
		
    upcastedAnimal.saySomething ();
		
    upcastedAnimal.getTheBall ();
		
    fjord.saySomething ();
		
    fjord.getTheBall ();
		
    try  {
		
        Labrador upcastedLabrador = upcastToLabrador(horseAnimal);
			
    
		} catch (Exception ex)  {
		
        System.out.println (ex.getClass ().getSimpleName () + ": Obviously a horse is not a labrador!");
			
    
		}

	}


}