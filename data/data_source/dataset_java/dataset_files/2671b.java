public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    ShibaInu shibaInu = new ShibaInu();
		
    Mustang mustang = new Mustang();
		
    Animal animal = shibaInu;
		
    Animal horseAnimal = new Mustang();
		
    ShibaInu upcastedAnimal = upcastToShibaInu(animal);
		
    shibaInu.saySomething ();
		
    shibaInu.getTheBall ();
		
    upcastedAnimal.saySomething ();
		
    upcastedAnimal.getTheBall ();
		
    mustang.saySomething ();
		
    mustang.getTheBall ();
		
    try  {
		
        ShibaInu upcastedShibaInu = upcastToShibaInu(horseAnimal);
			
    
		} catch (Exception ex)  {
		
        System.out.println (ex.getClass ().getSimpleName () + ": Obviously a horse is not a shiba inu!");
			
    
		}

	}


}