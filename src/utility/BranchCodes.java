package utility;

public class BranchCodes {
    
    /**
     * Returns the 3-letter branch code for a given branch name.
     */
    public static String getCode(String branchName) {
        switch (branchName) {
            case "Kampala": return "KLA";
            case "Gulu":    return "GUL";
            case "Mbarara": return "MBA";
            case "Jinja":   return "JIN";
            case "Mbale":   return "MBL";
            default:        return "UNK";
        }
    }
    
    /**
     * Returns the full branch name from a 3-letter code.
     */
    public static String getName(String code) {
        switch (code) {
            case "KLA": return "Kampala";
            case "GUL": return "Gulu";
            case "MBA": return "Mbarara";
            case "JIN": return "Jinja";
            case "MBL": return "Mbale";
            default:    return "Unknown";
        }
    }
}