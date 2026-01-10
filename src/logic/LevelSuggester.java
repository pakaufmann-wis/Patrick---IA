package logic;

public class LevelSuggester {
    public static String suggestLevel(int age, int placementScore, String priorExperience) {
        if (placementScore >= 80 || hasStrongExperience(priorExperience)) {
            return "Advanced";
        } else if (placementScore >= 50) {
            return "Intermediate";
        } else {
            return "Beginner";
        }
    }

    private static boolean hasStrongExperience(String priorExperience) {
        if (priorExperience == null) return false;

        String lower = priorExperience.toLowerCase();
        return lower.contains("native")
                || lower.contains("bilingual")
                || lower.contains("several years")
                || lower.contains("3 years")
                || lower.contains("4 years");
    }
}