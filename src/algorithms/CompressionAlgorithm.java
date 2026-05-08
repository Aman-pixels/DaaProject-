package algorithms;
import java.util.Map;

public interface CompressionAlgorithm {
    String compress(String data);
    String decompress(String compressedData);
    String getName();
    Map<String, String> getCodes();
}
