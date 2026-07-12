public class GPTCloneBench  {

private void transform (Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    styleNew.setAlignment (styleOld.getAlignment ());
		
    styleNew.setBorderBottom (styleOld.getBorderBottom ());
		
    styleNew.setBorderLeft (styleOld.getBorderLeft ());
		
    styleNew.setBorderRight (styleOld.getBorderRight ());
		
    styleNew.setDataFormat (this.transform (styleOld.getDataFormat ()));
		
    styleNew.setFillPattern (styleOld.getFillPattern ());
		
    styleNew.setHidden (styleOld.getHidden ());
		
    styleNew.setIndention (styleOld.getIndention ());
		
    styleNew.setLocked (styleOld.getLocked ());
		
    styleNew.setVerticalAlignment (styleOld.getVerticalAlignment ());
		
    this.styleMap.put (hash, styleNew);
		

	}


}