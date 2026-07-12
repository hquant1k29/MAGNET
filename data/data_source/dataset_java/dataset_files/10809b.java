public class GPTCloneBench  {

private void transform(HSSFRow rowOld, XSSFRow rowNew)  {
	
    rowNew.setHeight(rowOld.getHeight());
		
    if (rowOld.getRowStyle() != null)  {
		
        Integer hash = rowOld.getRowStyle().hashCode();
			        if (!styleMap.containsKey(hash)) 
            transform(hash, rowOld.getRowStyle(), workbookNew.createCellStyle());
			        rowNew.setRowStyle(styleMap.get(hash));
			
    
		}
    Iterator<Cell> cells = rowOld.cellIterator();
		
    while(cells.hasNext())  {
		
        Cell cell = cells.next();
			
        XSSFCell cellNew = rowNew.createCell(cell.getColumnIndex(), cell.getCellType());
			        if (cellNew != null)
            transform((HSSFCell) cell, cellNew);
			
    
		}    lastColumn = Math.max(lastColumn, rowOld.getLastCellNum());
		

	}


}