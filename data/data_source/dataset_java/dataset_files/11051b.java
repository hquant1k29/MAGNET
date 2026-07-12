public class GPTCloneBench  {

public void actionPerformed(ActionEvent ae)  {
	
    String action = ((JButton) ae.getSource()).getText().toUpperCase() + "_TOOL";
		
    try  {
		
        Field field = this.getClass().getField(action);
			
        activeTool = (String) field.get(this);
			
    
		} catch (ReflectiveOperationException ignored)  {
		
		}

	}


}