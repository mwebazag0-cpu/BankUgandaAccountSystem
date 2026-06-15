package utility;

public class BranchCodes {

    public static String getCode(String branch) {

        switch(branch) {

            case "Kampala":
                return "KLA";

            case "Gulu":
                return "GUL";

            case "Mbarara":
                return "MBA";

            case "Jinja":
                return "JIN";

            case "Mbale":
                return "MBL";

            default:
                return "UNK";
        }
    }
}