public class GPTCloneBench  {

private void transform (HSSFCell cellOld, XSSFCell cellNew)  {
	
    Comment cellComment = cellOld.getCellComment();
		
    cellNew.setCellComment (cellComment);
		    CellStyle cellOldStyle = cellOld.getCellStyle();
		
    Integer hash = cellOldStyle.hashCode();
		
    
    cellStyleTransformer(cellOld, hash);
		    cellNew.setCellStyle (this.styleMap.get (hash));
		
    transformerBasedOnCellType(cellOld, cellNew);
		

	}


}