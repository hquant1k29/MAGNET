public class GPTCloneBench  {

 public void tick (float delta)  {
	
    for (ListIterator<Entity> it = entities.listIterator();
		 it.hasNext();
		 )  {
		
        Entity e = it.next();
			
        e.tick(delta);
			
        if(e.checkStrength()) {
			
            it.remove();
				
            break;
				
        
			}
    
		}
    player.tick(delta);
		

	}


}