package components.gamecatalog;

import components.standard.Standard;

/**
 * Game catalog kernel component with primary methods.
 *
 * <p>
 * {@code GameCatalogKernel} models an unordered finite collection of game
 * records keyed by unique game IDs. Each record stores a game's ID, title,
 * console/system name, local file path (as data only), and favorite status.
 * </p>
 *
 * @mathsubtypes <pre>
 * GAME_RECORD is (
 *   id: string of character,
 *   title: string of character,
 *   console: string of character,
 *   filePath: string of character,
 *   favorite: boolean
 * )
 *  exemplar r
 *  constraint
 *   |r.id| > 0 and |r.title| > 0 and |r.console| > 0 and |r.filePath| > 0
 * </pre>
 * @mathmodel type GameCatalogKernel is modeled by finite set of GAME_RECORD
 *            with unique {@code id} fields
 * @initially <pre>
 * ():
 *  ensures
 *   this = {}
 * </pre>
 *
 * @author Sean Kraft
 */
public interface GameCatalogKernel extends Standard<GameCatalog> {

    /**
     * An immutable record representing a single game entry in a
     * {@code GameCatalog}.
     */
    interface GameRecord {

        /**
         * Returns the unique identifier of this game record.
         *
         * @return the game's unique ID
         * @ensures id = this.id
         */
        String id();

        /**
         * Returns the title of this game record.
         *
         * @return the game's title
         * @ensures title = this.title
         */
        String title();

        /**
         * Returns the console or system name of this game record.
         *
         * @return the game's console/system name
         * @ensures console = this.console
         */
        String console();

        /**
         * Returns the local file path stored for this game record.
         *
         * @return the game's file path string
         * @ensures filePath = this.filePath
         */
        String filePath();

        /**
         * Reports whether this game record is marked as a favorite.
         *
         * @return {@code true} if the game is a favorite, {@code false}
         *         otherwise
         * @ensures isFavorite = this.favorite
         */
        boolean isFavorite();
    }

    /**
     * Registers a new game in {@code this} with favorite status initially set
     * to {@code false}.
     *
     * @param id
     *            the unique identifier for the game
     * @param title
     *            the display title of the game
     * @param console
     *            the console or system name for the game
     * @param filePath
     *            the local file path string stored as data
     * @updates this
     * @requires <pre>
     * |id| > 0 and |title| > 0 and |console| > 0 and |filePath| > 0 and
     * not (there exists r: GAME_RECORD where (r is in this and r.id = id))
     * </pre>
     * @ensures <pre>
     * this = #this union {(id, title, console, filePath, false)}
     * </pre>
     */
    void addGame(String id, String title, String console, String filePath);

    /**
     * Removes and returns the game record with the given {@code id} from
     * {@code this}. Removing a game also removes its favorite status.
     *
     * @param id
     *            the unique identifier of the game to remove
     * @return the removed {@code GameRecord}
     * @updates this
     * @requires <pre>
     * there exists r: GAME_RECORD where (r is in this and r.id = id)
     * </pre>
     * @ensures <pre>
     * removeGame is in #this and removeGame.id = id and
     * this = #this \ {removeGame}
     * </pre>
     */
    GameRecord removeGame(String id);

    /**
     * Removes and returns an arbitrary game record from {@code this}.
     *
     * @return an arbitrary {@code GameRecord} removed from {@code this}
     * @updates this
     * @requires |this| > 0
     * @ensures removeAny is in #this and this = #this \ {removeAny}
     */
    GameRecord removeAny();

    /**
     * Reports whether a game with the given {@code id} is in {@code this}.
     *
     * @param id
     *            the game ID to look up
     * @return {@code true} if a game with {@code id} is in {@code this},
     *         {@code false} otherwise
     * @ensures <pre>
     * hasGame = (there exists r: GAME_RECORD where
     *   (r is in this and r.id = id))
     * </pre>
     */
    boolean hasGame(String id);

    /**
     * Returns the immutable {@code GameRecord} associated with {@code id}
     * without modifying {@code this}.
     *
     * @param id
     *            the unique identifier of the game to retrieve
     * @return the {@code GameRecord} with identifier {@code id}
     * @requires <pre>
     * there exists r: GAME_RECORD where (r is in this and r.id = id)
     * </pre>
     * @ensures game is in this and game.id = id
     */
    GameRecord game(String id);

    /**
     * Updates the favorite status of the game with identifier {@code id}.
     *
     * @param id
     *            the unique identifier of the game to update
     * @param favorite
     *            the new favorite status for the game
     * @updates this
     * @requires <pre>
     * there exists r: GAME_RECORD where (r is in this and r.id = id)
     * </pre>
     * @ensures <pre>
     * there exists old, updated: GAME_RECORD where (
     *   old is in #this and old.id = id and
     *   updated = (old.id, old.title, old.console, old.filePath, favorite) and
     *   this = (#this \ {old}) union {updated}
     * )
     * </pre>
     */
    void setFavorite(String id, boolean favorite);

    /**
     * Reports the number of games in {@code this}.
     *
     * @return the size of {@code this}
     * @ensures size = |this|
     */
    int size();
}
