package tech.thatgravyboat.repolib.api;

import org.jetbrains.annotations.Nullable;

public enum RepoVersion {
    @Deprecated V1_21_4("1_21_4", "1.21.4", false),
    V1_21_5("1_21_5", "1.21.5"),
    @Deprecated V1_21_6("1_21_5", "1.21.6", false),
    @Deprecated V1_21_7("1_21_5", "1.21.7", false),
    V26_4("26_4", "26.4")
    ;

    private final String version;
    private final String mcVersion;
    private final boolean supported;

    RepoVersion(String version, String mcVersion) {
        this.version = version;
        this.mcVersion = mcVersion;
        this.supported = true;
    }

    RepoVersion(String version, String mcVersion, boolean supported) {
        this.version = version;
        this.mcVersion = mcVersion;
        this.supported = supported;
    }

    public String version() {
        return version;
    }

    public boolean isSupported() {
        return supported;
    }

    public static @Nullable RepoVersion fromName(String name) {
        String formatted = name.trim().replace('_', '.').replace('-', '.');

        // Try exact matches
        for (RepoVersion version : values()) {
            if (version.mcVersion.equals(formatted)) {
                return version;
            }
        }

        // Look for minor versions (like 26.4.1)
        for (RepoVersion version : values()) {
            if (formatted.startsWith(version.mcVersion + ".")) {
                return version;
            }
        }

        return null;
    }
}
