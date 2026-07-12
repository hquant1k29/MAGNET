public class GPTCloneBench  {

 private void transform (Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    adjustStyle(styleNew, styleOld);
		
    insertIntoStyleMap(hash, styleNew);
		

	}


}