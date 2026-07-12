public class GPTCloneBench  {

public void filtro (String [] palabras, String texto)  {
	
    for (int i = 0;
		 i < palabras.length;
		 i ++)  {
		
        if (texto.toLowerCase ().contains (palabras [i].toLowerCase ()))  {
			
            System.out.println (texto);
				
            break;
				
        
			}
    
		}

	}


}