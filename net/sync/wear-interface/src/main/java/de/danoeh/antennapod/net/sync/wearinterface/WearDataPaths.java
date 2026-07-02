package de.danoeh.antennapod.net.sync.wearinterface;

public final class WearDataPaths {
    public static final String QUEUE = "/queue";
    public static final String DOWNLOADS = "/downloads";
    public static final String EPISODES = "/episodes";
    public static final String SUBSCRIPTIONS = "/subscriptions";
    public static final String FEED_EPISODES_PREFIX = "/feed_episodes/";
    public static final String PLAY_PREFIX = "/play/";
    public static final String NOW_PLAYING = "/now_playing";
    public static final String PAUSE = "/pause";
    public static final String SKIP_NEXT = "/skip_next";
    public static final String SKIP_PREVIOUS = "/skip_previous";
    public static final String SEEK_TO_PREFIX = "/seek_to/";
    public static final String OPEN_ON_PHONE_PREFIX = "/open_on_phone/";

    public static String playPath(long itemId) {
        return PLAY_PREFIX + itemId;
    }

    public static String openOnPhonePath(long itemId) {
        return OPEN_ON_PHONE_PREFIX + itemId;
    }

    public static String feedEpisodesPath(long feedId) {
        return FEED_EPISODES_PREFIX + feedId;
    }

    public static String seekToPath(long positionMs) {
        return SEEK_TO_PREFIX + positionMs;
    }

    private WearDataPaths() {
    }
}
