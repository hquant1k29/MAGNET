public class GPTCloneBench  {

 private void processRow(HSSFRow sourceRow, XSSFRow targetRow)  {
	
    XSSFCell newCell;
		
    targetRow.setHeight(sourceRow.getHeight());
		
    if (sourceRow.getRowStyle() != null)  {
		
        Integer hash = sourceRow.getRowStyle().hashCode();
			
        if (!styleMap.containsKey(hash))
            this.processRow(hash, sourceRow.getRowStyle(), this.newWorkbook.createCellStyle());
			
        targetRow.setRowStyle(this.styleMap.get(hash));
			
    
		}
    Iterator<Cell> cells = sourceRow.cellIterator();
		
    while(cells.hasNext()) {
		
        Cell cell = cells.next();
			
        newCell = targetRow.createCell(cell.getColumnIndex(), cell.getCellType());
			
        this.processRow((HSSFCell) cell, newCell);
			
    
		}
    this.maxColumn = Math.max(this.maxColumn, sourceRow.getLastCellNum ());
		

	}


}