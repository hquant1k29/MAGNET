public class GPTCloneBench  {

 public void show (String columnName)  {
	
    Object removedObject = hiddenColumns.remove (columnName);
		
    if (removedObject != null)  {
		
        TableColumn castObject = (TableColumn) removedObject;
			
        tcm.addColumn (castObject);
			
        Object secondRemovedObject = hiddenColumns.remove (":"+columnName);
			
        if (secondRemovedObject != null)  {
			
            int column = ((Integer) secondRemovedObject).intValue;
				
            int lastColumn = tcm.getColumnCount () - 1;
				
            if (column < lastColumn)  {
				
                tcm.moveColumn (lastColumn, column);
					
            
				}
        
			}
    
		}

	}


}