import java.util.HashMap;
import java.util.Random;
import java.util.ArrayList;
/**
 * The responder class represents a response generator object.
 * It is used to generate an automatic response to an input string.
 * 
 * @author  Michael Kölling and David J. Barnes
 * @version 7.0
 */
public class Responder
{
    private Random random;
    private ArrayList<String> responses;
    private HashMap<String, String> responseMap;
    /**
     * Construct a Responder - nothing to do
     */
    public Responder()
    {
        random = new Random();
        responses = new ArrayList<>();
        responseMap = new HashMap<>();
        
    }

    /**
     * Generate a response.
     * @return   A string that should be displayed as the response
     */
    public String generateResponse()
    {
        return "That sounds interesting. Tell me more...";
    }
    private void fillResponsesMap() 
    {
        responseMap.put("tell me" ,  "more");
        responseMap.put("that sounds" ,  "interesting");
        responseMap.put("whats your" ,  "name");
        responseMap.put("my name" , "is this");
        responseMap.put("hello" , "how are you");
        responseMap.put("system" , "crash");
    }
    
    private String pickDefaultResponse() {
        int index = random.nextInt(responses.size());
        return responses.get(index);
    }
}

