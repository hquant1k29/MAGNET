public class GPTCloneBench  {

 private void transform (Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    changeStyle(styleNew, styleOld);
		
    styleMap.put (hash, styleNew);
		

	}


}