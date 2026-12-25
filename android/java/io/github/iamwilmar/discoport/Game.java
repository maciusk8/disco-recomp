package io.github.iamwilmar.discoport;

// What identifies this game in the user's files: the rest of the start screen is the same in every port.
// Lo que distingue a este juego en los archivos del usuario: el resto de la pantalla de inicio es igual en cada port.
final class Game {
    static final String NAME = "Disco Elysium – The Final Cut";
    static final long APP_ID = 0x01006C5015E84000L;
    // The port only works with these exact versions (their addresses and patches are those of these mains): recognised
    // by the build ID of the ExeFS main (bytes 0x40-0x53 of the NSO header).
    static final String VERSION = "1.0.13";
    static final String SUPPORTED_VERSIONS = "1.0.9 / 1.0.13";
    static final String BUILD_ID = "7c463c12553bab2d98dd6d579d60af0700000000";
    static final String[][] SUPPORTED_BUILDS = {
        {"1.0.13", "7c463c12553bab2d98dd6d579d60af0700000000"},
        {"1.0.9", "eaa1edbeaef508545ce51e3a39ad367d00000000"},
    };

    static String versionForBuild(String buildId) {
        for (String[] entry : SUPPORTED_BUILDS) {
            if (entry[1].equals(buildId)) return entry[0];
        }
        return null;
    }
    static final String ROMFS_MARKER = "Data/globalgamemanagers";  // relative to the RomFS root
    static final String UPDATE_MARKER = null;  // only present with the update applied (null: not checked)
    static final String DLC_MARKER = null;  // in the root of each DLC RomFS (null: game without DLC)

    private Game() {}
}
