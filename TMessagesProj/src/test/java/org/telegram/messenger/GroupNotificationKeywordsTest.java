package org.telegram.messenger;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class GroupNotificationKeywordsTest {
    @Test
    public void emptyListsDisableFiltering() {
        assertFalse(GroupNotificationKeywords.isEnabled(null));
        assertFalse(GroupNotificationKeywords.isEnabled(" , \n, \r"));
        assertTrue(GroupNotificationKeywords.matches(" , ", null));
    }

    @Test
    public void matchesAnyTrimmedKeywordIgnoringCase() {
        assertTrue(GroupNotificationKeywords.matches(" urgent, outage\nhello world ", "An OUTAGE happened"));
        assertTrue(GroupNotificationKeywords.matches("urgent", "urgently"));
        assertTrue(GroupNotificationKeywords.matches("hello world", "Say HELLO WORLD!"));
        assertFalse(GroupNotificationKeywords.matches("urgent, outage", "Routine update"));
        assertFalse(GroupNotificationKeywords.matches("urgent", null));
        assertFalse(GroupNotificationKeywords.matches("urgent", ""));
    }

    @Test
    public void usesLocaleIndependentCaseConversion() {
        java.util.Locale previous = java.util.Locale.getDefault();
        try {
            java.util.Locale.setDefault(new java.util.Locale("tr", "TR"));
            assertTrue(GroupNotificationKeywords.matches("incident", "INCIDENT"));
        } finally {
            java.util.Locale.setDefault(previous);
        }
    }
}
