public class GPTCloneBench  {

public boolean equals(Object obj)  {
	
    return obj instanceof Connection
            && Objects.compare(this, (Connection) obj,
            Comparator.comparing(Connection::getDstAddr)
                    .thenComparingInt(Connection::getDstPort)
                    .thenComparing(Connection::getProtocol)
                    .thenComparing(Connection::getSrcAddr)
                    .thenComparingInt(Connection::getSrcPort)) == 0;
		

	}


}