package logic;

public class LevelSuggester {

    public static String suggestLevel(int age, int placementScore, String priorExperience) {
        if (placementScore >= 80 || isTwoPlusYears(priorExperience)) {
            return "Advanced";
        } else if (placementScore >= 50 || isOneYear(priorExperience)) {
            return "Intermediate";
        } else {
            return "Beginner";
        }
    }

    private static boolean isTwoPlusYears(String priorExperience) {
        if (priorExperience == null) return false;
        String lower = priorExperience.trim().toLowerCase();
        return lower.contains("2+") || lower.contains("2 years") || lower.contains("two years")
                || lower.contains("3") || lower.contains("three")
                || lower.contains("4") || lower.contains("four")
                || lower.contains("several years");
    }

    private static boolean isOneYear(String priorExperience) {
        if (priorExperience == null) return false;
        String lower = priorExperience.trim().toLowerCase();
        if (isTwoPlusYears(lower)) return false;
        return lower.contains("1 year") || lower.contains("one year") || lower.equals("1") || lower.contains("1yr");
    }
}