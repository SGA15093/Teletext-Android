package org.telegram.messenger;

import java.util.Locale;

/** Matching rules for the optional, per-account group notification filter. */
public final class GroupNotificationKeywords {
    public static final String PREFERENCE_KEY = "group_notification_keywords";

    private GroupNotificationKeywords() { }

    public static boolean isEnabled(String keywords) {
        if (keywords == null) return false;
        for (String keyword : keywords.split("[,\\n\\r]")) {
            if (!keyword.trim().isEmpty()) return true;
        }
        return false;
    }

    public static boolean matches(String keywords, String text) {
        if (!isEnabled(keywords)) return true;
        if (text == null || text.isEmpty()) return false;
        String normalizedText = text.toLowerCase(Locale.ROOT);
        for (String keyword : keywords.split("[,\\n\\r]")) {
            String normalizedKeyword = keyword.trim().toLowerCase(Locale.ROOT);
            if (!normalizedKeyword.isEmpty() && normalizedText.contains(normalizedKeyword)) return true;
        }
        return false;
    }
}
