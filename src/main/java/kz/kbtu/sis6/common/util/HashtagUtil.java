package kz.kbtu.sis6.common.util;

import java.util.Collections;
import java.util.List;

public final class HashtagUtil {
    private HashtagUtil() {
    }

    public static String toDbValue(List<String> hashtags) {
        if (hashtags == null || hashtags.isEmpty()) {
            return "";
        }
        return String.join(",", hashtags);
    }

    public static List<String> fromDbValue(String hashtags) {
        if (hashtags == null || hashtags.isBlank()) {
            return Collections.emptyList();
        }
        return List.of(hashtags.split(","));
    }
}
