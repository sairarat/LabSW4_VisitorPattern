import java.util.*;
public class TelcoAllowance implements UsagePromo{
    private static Map<String, Double> allowanceMap = new HashMap<>();

    static{
        allowanceMap.put("Smart", 15.0);
        allowanceMap.put("Globe", 10.0);
        allowanceMap.put("Ditto", 8.0);
    }

    @Override
    public String showAllowance(String telcoName, double money){
        return "Data Allowance for " + telcoName + " is " + allowanceMap.get(telcoName) + "GB for only ₱" + money;
    }
}

