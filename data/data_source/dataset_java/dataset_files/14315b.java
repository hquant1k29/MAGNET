public class GPTCloneBench  {

private void convertRow(HSSFRow oldRow, XSSFRow newRow)  {
	
    XSSFCell newCell;
		
    newRow.setHeight(oldRow.getHeight());
		
    if (oldRow.getRowStyle() != null)  {
		
        int hash = oldRow.getRowStyle().hashCode();
			
        if (!this.styleMap.containsKey(hash))  {
			
            this.convertRow(hash, oldRow.getRowStyle(), this.workbookNew.createCellStyle ());
				
        
			}
        newRow.setRowStyle(this.styleMap.get(hash));
			
    
		}
    for (int i = 0;
		 i < oldRow.getPhysicalNumberOfCells();
		 i++)  {
		
        HSSFCell oldCell = oldRow.getCell(i);
			
        newCell = newRow.createCell(oldCell.getColumnIndex(), oldCell.getCellType());
			
        if (newCell != null)  {
			
            this.convertRow(oldCell, newCell);
				
        
			}
    
		}
    this.lastCellNum = Math.max(this.lastCellNum, oldRow.getLastCellNum());
		

	}


}