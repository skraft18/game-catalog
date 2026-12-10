import components.gamecatalog.GameCatalog;
import components.gamecatalog.GameCatalog1L;
import components.gamecatalog.GameCatalogKernel.GameRecord;
import components.set.Set;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Use Case 1: Standalone client application demonstrating {@code GameCatalog}
 * directly to organize, favorite, filter, update, and merge a retro game
 * collection.
 *
 * @author Sean Kraft
 */
public final class RetroCatalogDemo {

        /**
         * Private constructor to prevent instantiation of utility class.
         */
        private RetroCatalogDemo() {
        }

        /**
         * Prints a labeled list of {@code GameRecord} entries to {@code out}.
         *
         * @param out
         *                the output stream
         * @param heading
         *                the section heading
         * @param games
         *                the set of game records to display
         * @updates out.content
         * @requires out.is_open
         */
        private static void printGames(SimpleWriter out, String heading,
                        Set<GameRecord> games) {
                out.println("=== " + heading + " (" + games.size() + ") ===");
                if (games.size() == 0) {
                        out.println("  (none)");
                } else {
                        for (GameRecord g : games) {
                                String star = "";
                                if (g.isFavorite()) {
                                        star = " [FAV]";
                                }
                                out.println("  - [" + g.console() + "] "
                                                + g.title() + " (id=" + g.id()
                                                + ", path=" + g.filePath() + ")"
                                                + star);
                        }
                }
                out.println();
        }

        /**
         * Main method demonstrating standalone {@code GameCatalog} operations.
         *
         * @param args
         *                the command-line arguments (unused)
         */
        public static void main(String[] args) {
                SimpleWriter out = new SimpleWriter1L();

                GameCatalog catalog = new GameCatalog1L();

                /*
                 * Register games across multiple systems, including two games
                 * that share the same title on different consoles.
                 */
                catalog.addGame("gcn-melee", "Super Smash Bros. Melee",
                                "GameCube", "/roms/gcn/melee.iso");
                catalog.addGame("gcn-tp",
                                "The Legend of Zelda: Twilight Princess",
                                "GameCube", "/roms/gcn/twilight_princess.iso");
                catalog.addGame("wii-tp",
                                "The Legend of Zelda: Twilight Princess", "Wii",
                                "/roms/wii/twilight_princess.wbfs");
                catalog.addGame("wii-sports", "Wii Sports", "Wii",
                                "/roms/wii/wii_sports.wbfs");

                /*
                 * Mark and toggle favorites.
                 */
                catalog.setFavorite("gcn-melee", true);
                catalog.toggleFavorite("wii-sports");

                out.println("Total games registered: " + catalog.size());
                out.println("Wii count: " + catalog.countByConsole("Wii"));
                out.println();

                printGames(out, "All Games", catalog.allGames());
                printGames(out, "Wii Games", catalog.gamesByConsole("Wii"));
                printGames(out, "Favorite Games", catalog.favoriteGames());

                /*
                 * Merge a separate Wii/SNES pack into the main catalog.
                 */
                GameCatalog bonusPack = new GameCatalog1L();
                bonusPack.addGame("wii-sluggers", "Mario Super Sluggers", "Wii",
                                "/roms/wii/mario_super_sluggers.wbfs");
                bonusPack.addGame("wii-bass", "SEGA Bass Fishing", "Wii",
                                "/roms/wii/sega_bass_fishing.wbfs");
                bonusPack.setFavorite("wii-sluggers", true);

                catalog.merge(bonusPack);
                out.println("After merging bonus pack -> main size: "
                                + catalog.size() + ", bonusPack size: "
                                + bonusPack.size());
                out.println();

                /*
                 * Remove a favorited game and verify its favorite status is
                 * gone too.
                 */
                GameRecord removed = catalog.removeGame("wii-sports");
                out.println("Removed game: " + removed.title()
                                + " (was favorite=" + removed.isFavorite()
                                + ")");
                out.println();

                printGames(out, "Updated Favorite Games",
                                catalog.favoriteGames());

                out.close();
        }
}
