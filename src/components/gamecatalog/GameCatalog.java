package components.gamecatalog;

import components.set.Set;

/**
 * {@code GameCatalogKernel} enhanced with secondary methods for querying,
 * filtering, managing favorites, and combining catalogs.
 *
 * @author Sean Kraft
 */
public interface GameCatalog extends GameCatalogKernel {

    /**
     * Reports whether the game with identifier {@code id} is marked as a
     * favorite.
     *
     * @param id
     *            the unique identifier of the game
     * @return {@code true} if the game is a favorite, {@code false} otherwise
     * @requires <pre>
     * there exists r: GAME_RECORD where (r is in this and r.id = id)
     * </pre>
     * @ensures <pre>
     * there exists r: GAME_RECORD where
     *   (r is in this and r.id = id and isFavorite = r.favorite)
     * </pre>
     */
    boolean isFavorite(String id);

    /**
     * Toggles the favorite status of the game with identifier {@code id}.
     *
     * @param id
     *            the unique identifier of the game
     * @updates this
     * @requires <pre>
     * there exists r: GAME_RECORD where (r is in this and r.id = id)
     * </pre>
     * @ensures <pre>
     * there exists old, updated: GAME_RECORD where (
     *   old is in #this and old.id = id and
     *   updated = (old.id, old.title, old.console, old.filePath,
     *     not old.favorite) and
     *   this = (#this \ {old}) union {updated}
     * )
     * </pre>
     */
    void toggleFavorite(String id);

    /**
     * Returns a {@code Set} containing all game records in {@code this}.
     *
     * @return a set of all {@code GameRecord} entries in {@code this}
     * @ensures allGames = this
     */
    Set<GameRecord> allGames();

    /**
     * Returns a {@code Set} containing all game records in {@code this} whose
     * console matches {@code console}.
     *
     * @param console
     *            the console/system name to filter by
     * @return a set of all matching {@code GameRecord} entries
     * @requires |console| > 0
     * @ensures <pre>
     * for all r: GAME_RECORD
     *   (r is in gamesByConsole iff (r is in this and r.console = console))
     * </pre>
     */
    Set<GameRecord> gamesByConsole(String console);

    /**
     * Returns a {@code Set} containing all game records in {@code this} that
     * are marked as favorites.
     *
     * @return a set of all favorite {@code GameRecord} entries
     * @ensures <pre>
     * for all r: GAME_RECORD
     *   (r is in favoriteGames iff (r is in this and r.favorite))
     * </pre>
     */
    Set<GameRecord> favoriteGames();

    /**
     * Reports the number of games in {@code this} whose console matches
     * {@code console}.
     *
     * @param console
     *            the console/system name to count
     * @return the number of games for {@code console} in {@code this}
     * @requires |console| > 0
     * @ensures <pre>
     * countByConsole = |{r: GAME_RECORD where
     *   (r is in this and r.console = console)}|
     * </pre>
     */
    int countByConsole(String console);

    /**
     * Moves all game records (preserving their favorite statuses) from
     * {@code other} into {@code this}, clearing {@code other}.
     *
     * @param other
     *            the catalog whose games are moved into {@code this}
     * @updates this
     * @clears other
     * @requires <pre>
     * other /= this and
     * for all r1, r2: GAME_RECORD where (r1 is in this and r2 is in other)
     *   (r1.id /= r2.id)
     * </pre>
     * @ensures this = #this union #other
     */
    void merge(GameCatalog other);
}
