public class GPTCloneBench  {

private void transform(HSSFRow rowOld, XSSFRow rowNew)  {
	
    rowNew.setHeight(rowOld.getHeight());
		
    if (rowOld.getRowStyle() != null)  {
		
        Integer hash = Objects.hashCode(rowOld.getRowStyle());
			
        if (!styleMap.containsKey(hash)) 
            transform(hash, rowOld.getRowStyle(), workbookNew.createCellStyle());
			
        
        rowNew.setRowStyle(styleMap.get(hash));
			
    
		}    rowOld.forEach(cell->  {
		
        XSSFCell cellNew = rowNew.createCell(cell.getColumnIndex(), cell.getCellType());
			
        if (cellNew != null)
            transform((HSSFCell) cell, cellNew);
			
    
		});
		    lastColumn = Math.max(lastColumn, rowOld.getLastCellNum());
		

	}


}