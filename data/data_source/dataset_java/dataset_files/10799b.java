public class GPTCloneBench  {

private void transform (HSSFCell cellOld, XSSFCell cellNew)  {
	
    cellNew.setCellComment (cellOld.getCellComment ());
		
    
    Integer hash = cellOld.getCellStyle ().hashCode ();
		
    if (! this.styleMap.containsKey (hash)) 
        cellStyleTransformer(hash, cellOld, cellNew);
		    cellNew.setCellStyle (this.styleMap.get (hash));
		    cellValueTransformer(cellOld, cellNew);
		

	}


}