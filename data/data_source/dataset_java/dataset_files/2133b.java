public class GPTCloneBench  {

private void printTree (OutputStreamWriter out, boolean isLeft, String indent) throws IOException  {
	
    if (left != null)  {
		
        left.printTree (out, true, indent + (isLeft ? "        " : " |      "));
			
    
		}
    out.write (indent);
		
    if (isLeft)  {
		
        out.write (" \\");
			
    
		} else  {
		
        out.write (" /");
			
    
		}
    out.write ("----- ");
		
    printNodeValue (out);
		
    if (right != null)  {
		
        right.printTree (out, false, indent + (isLeft ? " |      " : "        "));
			
    
		}

	}


}