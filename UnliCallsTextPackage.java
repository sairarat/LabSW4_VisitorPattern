import java.util.*;
public class UnliCallsTextPackage implements UnliCallsTextOffer{
     private static Map<String, Double> allowanceMap = new HashMap<>();

    static{
        allowanceMap.put("Smart", 15.0);
        allowanceMap.put("Globe", 10.0);
        allowanceMap.put("Ditto", 8.0);
    }

    @Override
    public String showUnliCallsTextOffer(String telcoName, boolean unliCallText){
    return telcoName + (unliCallText ? " includes " : " does not include ") + "unlimited calls and texts.";    
    }
}