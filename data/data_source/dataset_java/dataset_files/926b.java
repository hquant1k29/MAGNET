public class GPTCloneBench  {

public Fluid addFluid ()  {
	
    boolean answered1 = false;
		
    boolean answered2 = false;
		
    boolean answered3 = false;
		
    do  {
		
        try  {
			
            if (! answered1)  {
				
                System.out.println ("Please enter fluids ID: ");
					
                f.setFluidID (input.next ());
					
                answered1 = true;
					
            
				}
            if (! answered2)  {
				
                System.out.println ("Please enter fluids molecular weight: ");
					
                f.setMolecularWeight (input.nextDouble ());
					
                answered2 = true;
					
            
				}
            if (! answered3)  {
				
                System.out.println ("Please enter fluids temperature: ");
					
                f.setTemperature (input.nextDouble ());
					
                answered3 = true;
					
            
				}
            error = false;
				
        
			} catch (InputMismatchException e)  {
			
            System.out.println ("Error! Please provide the right input.");
				
        
			}
    
		} while (error != false);
		
    getFluid ().add (f);
		
    System.out.println (getFluid ());
		
    return f;
		

	}


}