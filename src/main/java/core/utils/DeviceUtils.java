package core.utils;

import core.config.Config;

public class DeviceUtils {

    private DeviceUtils() {
    }

    public static boolean isMobile() {
        return "mobile".equalsIgnoreCase(Config.getPlatform());
    }

    public static boolean isWeb() {
        return !isMobile();
    }
}
