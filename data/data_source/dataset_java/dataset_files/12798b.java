public class GPTCloneBench  {

 public void tick (float delta)  {
	
    ListIterator<Entity> iter = entities.listIterator();
		 
    while(iter.hasNext()) {
		
        Entity e = iter.next();
			
        e.tick (delta);
			
        if (e.checkStrength())  {
			
            iter.remove();
				
            break;
				
        
			}
    
		}
    player.tick (delta);
		

	}


}