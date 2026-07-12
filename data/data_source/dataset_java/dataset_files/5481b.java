public class GPTCloneBench  {

private void transform(HSSFRow rowOld, XSSFRow rowNew)  {
	
    XSSFCell cellNew;
		
    rowNew.setHeight(rowOld.getHeight());
		
    if (rowOld.getRowStyle() != null)  {
		
        Integer hash = rowOld.getRowStyle().hashCode();
			
        if (!this.styleMap.containsKey(hash))
            this.transform(hash, rowOld.getRowStyle(), this.workbookNew.createCellStyle());
			
        rowNew.setRowStyle(this.styleMap.get(hash));
			
    
		}
    for (int cellIndex = 0;
		 cellIndex < rowOld.getLastCellNum();
		 cellIndex++)  {
		
        cellNew = rowNew.createCell(cellIndex, rowOld.getCell(cellIndex).getCellType());
			
        if (cellNew != null) this.transform((HSSFCell) rowOld.getCell(cellIndex), cellNew);
			
    
		}
    this.lastColumn = Math.max(this.lastColumn, rowOld.getLastCellNum());
		

	}


}