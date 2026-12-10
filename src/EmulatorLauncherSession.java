import components.gamecatalog.GameCatalog;
import components.gamecatalog.GameCatalog1L;
import components.gamecatalog.GameCatalogKernel.GameRecord;
import components.sequence.Sequence;
import components.sequence.Sequence1L;
import components.set.Set;
import components.set.Set1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Use Case 2: Models a UI-independent retro emulator launcher session that uses
 * {@code GameCatalog} as part of its private representation. Tracks active
 * console/favorite filters, the currently highlighted game, and a launch
 * history log without coupling to JavaFX, Dolphin, or the filesystem.
 *
 * @author Sean Kraft
 */
public final class EmulatorLauncherSession {

    /**
     * Filter constant indicating that all consoles should be shown.
     */
    private static final String ALL_CONSOLES = "";

    /**
     * Underlying catalog of registered games.
     */
    private final GameCatalog catalog;

    /**
     * Active console filter, or {@code ALL_CONSOLES} for no console filter.
     */
    private String consoleFilter;

    /**
     * Whether the session currently shows only favorite games.
     */
    private boolean favoritesOnly;

    /**
     * Currently selected game ID, or empty string if none is selected.
     */
    private String selectedGameId;

    /**
     * Ordered history of launched game records (most recent at the end).
     */
    private final Sequence<GameRecord> launchHistory;

    /**
     * Constructs an empty {@code EmulatorLauncherSession} with no active
     * filters or selection.
     */
    public EmulatorLauncherSession() {
        this.catalog = new GameCatalog1L();
        this.consoleFilter = ALL_CONSOLES;
        this.favoritesOnly = false;
        this.selectedGameId = "";
        this.launchHistory = new Sequence1L<>();
    }

    /**
     * Registers a game into the launcher's catalog.
     *
     * @param id
     *            unique game identifier
     * @param title
     *            game title
     * @param console
     *            console/system name
     * @param filePath
     *            local ROM/ISO path stored as data
     * @requires <pre>
     * |id| > 0 and |title| > 0 and |console| > 0 and |filePath| > 0 and
     * not this.hasGame(id)
     * </pre>
     */
    public void registerGame(String id, String title, String console,
            String filePath) {
        this.catalog.addGame(id, title, console, filePath);
    }

    /**
     * Reports whether a game with {@code id} exists in this session.
     *
     * @param id
     *            the game identifier
     * @return {@code true} if present, {@code false} otherwise
     */
    public boolean hasGame(String id) {
        return this.catalog.hasGame(id);
    }

    /**
     * Removes a game from the launcher's catalog and clears selection if that
     * game was selected.
     *
     * @param id
     *            the game identifier to remove
     * @requires this.hasGame(id)
     */
    public void unregisterGame(String id) {
        assert this.catalog.hasGame(id) : "Violation of: id is in catalog";
        this.catalog.removeGame(id);
        if (this.selectedGameId.equals(id)) {
            this.selectedGameId = "";
        }
    }

    /**
     * Sets the active console filter (pass empty string to show all consoles).
     *
     * @param console
     *            the console name to filter by, or {@code ""} for all
     */
    public void setConsoleFilter(String console) {
        assert console != null : "Violation of: console is not null";
        this.consoleFilter = console;
    }

    /**
     * Enables or disables favorites-only filtering.
     *
     * @param onlyFavorites
     *            {@code true} to show only favorites, {@code false} otherwise
     */
    public void setFavoritesOnly(boolean onlyFavorites) {
        this.favoritesOnly = onlyFavorites;
    }

    /**
     * Toggles the favorite status of the specified game.
     *
     * @param id
     *            the game identifier
     * @requires this.hasGame(id)
     */
    public void toggleFavorite(String id) {
        assert this.catalog.hasGame(id) : "Violation of: id is in catalog";
        this.catalog.toggleFavorite(id);
    }

    /**
     * Selects a game as the active title in the launcher.
     *
     * @param id
     *            the game identifier to select
     * @requires this.hasGame(id)
     */
    public void selectGame(String id) {
        assert this.catalog.hasGame(id) : "Violation of: id is in catalog";
        this.selectedGameId = id;
    }

    /**
     * Returns the set of games visible under the current console and
     * favorites-only filters.
     *
     * @return the filtered set of visible {@code GameRecord} entries
     */
    public Set<GameRecord> visibleGames() {
        Set<GameRecord> base;
        if (this.consoleFilter.equals(ALL_CONSOLES)) {
            if (this.favoritesOnly) {
                base = this.catalog.favoriteGames();
            } else {
                base = this.catalog.allGames();
            }
        } else {
            base = this.catalog.gamesByConsole(this.consoleFilter);
            if (this.favoritesOnly) {
                Set<GameRecord> filtered = new Set1L<>();
                while (base.size() > 0) {
                    GameRecord r = base.removeAny();
                    if (r.isFavorite()) {
                        filtered.add(r);
                    }
                }
                base = filtered;
            }
        }
        return base;
    }

    /**
     * Simulates launching the currently selected game by recording it in launch
     * history and returning the launch target record.
     *
     * @return the {@code GameRecord} of the launched game
     * @requires a game is currently selected and present in the catalog
     */
    public GameRecord launchSelected() {
        assert !this.selectedGameId
                .isEmpty() : "Violation of: a game is selected";
        assert this.catalog.hasGame(
                this.selectedGameId) : "Violation of: selected game is in catalog";

        GameRecord target = this.catalog.game(this.selectedGameId);
        this.launchHistory.add(this.launchHistory.length(), target);
        return target;
    }

    /**
     * Reports how many games have been launched during this session.
     *
     * @return the number of launches recorded
     */
    public int launchCount() {
        return this.launchHistory.length();
    }

    /**
     * Main method demonstrating {@code EmulatorLauncherSession} driving a
     * simulated retro frontend workflow.
     *
     * @param args
     *            the command-line arguments (unused)
     */
    public static void main(String[] args) {
        SimpleWriter out = new SimpleWriter1L();
        EmulatorLauncherSession session = new EmulatorLauncherSession();

        session.registerGame("wii-sports", "Wii Sports", "Wii",
                "/roms/wii/wii_sports.wbfs");
        session.registerGame("wii-sluggers", "Mario Super Sluggers", "Wii",
                "/roms/wii/mario_super_sluggers.wbfs");
        session.registerGame("wii-bass", "SEGA Bass Fishing", "Wii",
                "/roms/wii/sega_bass_fishing.wbfs");
        session.registerGame("gcn-melee", "Super Smash Bros. Melee", "GameCube",
                "/roms/gcn/melee.iso");

        session.toggleFavorite("wii-sports");
        session.toggleFavorite("wii-sluggers");

        session.setConsoleFilter("Wii");
        session.setFavoritesOnly(true);

        out.println("Visible (Wii + Favorites Only):");
        for (GameRecord g : session.visibleGames()) {
            out.println("  * " + g.title() + " -> " + g.filePath());
        }

        session.selectGame("wii-sluggers");
        GameRecord launched = session.launchSelected();
        out.println();
        out.println("Launching: " + launched.title() + " (" + launched.console()
                + ") from " + launched.filePath());

        session.setConsoleFilter(ALL_CONSOLES);
        session.setFavoritesOnly(false);
        session.selectGame("gcn-melee");
        GameRecord secondLaunch = session.launchSelected();
        out.println("Launching: " + secondLaunch.title() + " ("
                + secondLaunch.console() + ") from " + secondLaunch.filePath());
        out.println("Total launches this session: " + session.launchCount());

        out.close();
    }
}
