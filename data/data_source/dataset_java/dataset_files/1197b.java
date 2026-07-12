public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Beagle beagle = new Beagle();
		
    WelshPony welshPony = new WelshPony();
		
    Animal animal = beagle;
		
    Animal horseAnimal = new WelshPony();
		
    Beagle upcastedAnimal = upcastToBeagle(animal);
		
    beagle.saySomething ();
		
    beagle.getTheBall ();
		
    upcastedAnimal.saySomething ();
		
    upcastedAnimal.getTheBall ();
		
    welshPony.saySomething ();
		
    welshPony.getTheBall ();
		
    try  {
		
        Beagle upcastedBeagle = upcastToBeagle(horseAnimal);
			
    
		} catch (Exception ex)  {
		
        System.out.println (ex.getClass ().getSimpleName () + ": Obviously a horse is not a beagle!");
			
    
		}

	}


}