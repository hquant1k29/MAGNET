public class GPTCloneBench  {

  public static void main (String [] args) throws FileNotFoundException, XMLStreamException  {
	
    System.setProperty ("javax.xml.stream.XMLInputFactory", "org.apache.xerces.jaxp.impl.stax.XMLInputFactoryImpl");
		
    System.setProperty ("javax.xml.stream.XMLOutputFactory", "org.apache.xerces.jaxp.impl.stax.XMLOutputFactoryImpl");
		
    System.setProperty ("javax.xml.stream.XMLEventFactory", "org.apache.xerces.jaxp.impl.stax.XMLEventFactoryImpl");
		
    FileInputStream fis = new FileInputStream (new File ("family.xml"));
		
    XMLInputFactory xmlif = XMLInputFactory.newInstance ();
		
    XMLStreamReader2 xmlsr = (XMLStreamReader2) xmlif.createXMLStreamReader (fis);
		
    String currentElementName = "";
		
    while (xmlsr.hasNext ())  {
		
        int eventType = xmlsr.next ();
			
        switch (eventType)  {
			
            case (XMLEvent2.START_ELEMENT) :
                currentElementName = xmlsr.getLocalName ();
				
                if ("dad".equals (currentElementName) == true)  {
				
                    System.out.println ("isStartElement: " + xmlsr.isStartElement ());
					
                    System.out.println ("Element BEGIN: " + currentElementName);
					
                    xmlsr.skipElement ();
					
                
				} else  {
				
                    System.out.println (currentElementName);
					
                
				}
        
			}
    
		}

	}


}