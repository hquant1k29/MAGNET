public class GPTCloneBench  {

 public void show (String columnName)  {
	
    Object o = hiddenColumns.remove(columnName);
		
    if (o != null)  {
		
        TableColumn castedObject = (TableColumn) o;
			
        tcm.addColumn(castedObject);
			
        Object o2 = hiddenColumns.remove(":" + columnName);
			
        if (o2 != null)  {
			
            int column = ((Integer) o2).intValue();
				
            int lastColumn = tcm.getColumnCount() - 1;
				
            if (column < lastColumn)  {
				
                tcm.moveColumn(lastColumn, column);
					
            
				}
        
			}
    
		}

	}


}