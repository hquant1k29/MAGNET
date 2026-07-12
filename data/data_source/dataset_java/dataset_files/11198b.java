public class GPTCloneBench  {

 public void tick (float delta)  {
	
    for (int i = 0;
		 i < entities.size();
		 i++)  {
		
        Entity e = entities.get(i);
			
        e.tick (delta);
			
        if (e.checkStrength())  {
			
            entities.remove(i);
				
            break;
				
        
			}
    
		}
    player.tick (delta);
	} 


}