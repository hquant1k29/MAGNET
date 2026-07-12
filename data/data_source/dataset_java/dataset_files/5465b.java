public class GPTCloneBench  {

public void show (String columnName)  {
	
    Object o;
		
    o = hiddenColumns.remove (columnName);
		
    if (o != null)  {
		
        tcm.addColumn ((TableColumn) o);
			
        o = hiddenColumns.remove (":" + columnName);
			
        if (o != null)  {
			
            int column = ((Integer) o).intValue ();
				
            int lastColumn = tcm.getColumnCount () - 1;
				
            if (column < lastColumn)  {
				
                tcm.moveColumn (lastColumn, column);
					
            
				}
        
			}
    
		}

	}


}