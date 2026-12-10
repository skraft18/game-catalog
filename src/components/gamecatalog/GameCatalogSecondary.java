package components.gamecatalog;

import java.util.Objects;

import components.set.Set;
import components.set.Set1L;

/**
 * Layered implementations of secondary methods for {@code GameCatalog}.
 *
 * @author Sean Kraft
 */
public abstract class GameCatalogSecondary implements GameCatalog {

    /*
     * Nested immutable record implementation ---------------------------------
     */

    /**
     * Immutable implementation of {@code GameCatalogKernel.GameRecord}.
     */
    protected static final class SimpleGameRecord implements GameRecord {

        /**
         * Unique game identifier.
         */
        private final String id;

        /**
         * Game title.
         */
        private final String title;

        /**
         * Console or system name.
         */
        private final String console;

        /**
         * Local file path stored as data.
         */
        private final String filePath;

        /**
         * Favorite status flag.
         */
        private final boolean favorite;

        /**
         * Constructs a {@code SimpleGameRecord} with the given fields.
         *
         * @param id
         *            the unique game identifier
         * @param title
         *            the game title
         * @param console
         *            the console/system name
         * @param filePath
         *            the local file path string
         * @param favorite
         *            the favorite status
         * @requires <pre>
         * id is not null and |id| > 0 and
         * title is not null and |title| > 0 and
         * console is not null and |console| > 0 and
         * filePath is not null and |filePath| > 0
         * </pre>
         * @ensures <pre>
         * this = (id, title, console, filePath, favorite)
         * </pre>
         */
        public SimpleGameRecord(String id, String title, String console,
                String filePath, boolean favorite) {
            assert id != null : "Violation of: id is not null";
            assert !id.isEmpty() : "Violation of: |id| > 0";
            assert title != null : "Violation of: title is not null";
            assert !title.isEmpty() : "Violation of: |title| > 0";
            assert console != null : "Violation of: console is not null";
            assert !console.isEmpty() : "Violation of: |console| > 0";
            assert filePath != null : "Violation of: filePath is not null";
            assert !filePath.isEmpty() : "Violation of: |filePath| > 0";

            this.id = id;
            this.title = title;
            this.console = console;
            this.filePath = filePath;
            this.favorite = favorite;
        }

        @Override
        public String id() {
            return this.id;
        }

        @Override
        public String title() {
            return this.title;
        }

        @Override
        public String console() {
            return this.console;
        }

        @Override
        public String filePath() {
            return this.filePath;
        }

        @Override
        public boolean isFavorite() {
            return this.favorite;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            if (!(obj instanceof GameRecord)) {
                return false;
            }
            GameRecord other = (GameRecord) obj;
            return this.id.equals(other.id())
                    && this.title.equals(other.title())
                    && this.console.equals(other.console())
                    && this.filePath.equals(other.filePath())
                    && this.favorite == other.isFavorite();
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.id, this.title, this.console,
                    this.filePath, this.favorite);
        }

        @Override
        public String toString() {
            return "(" + this.id + ", " + this.title + ", " + this.console
                    + ", " + this.filePath + ", favorite=" + this.favorite
                    + ")";
        }
    }

    /*
     * Private helper methods -------------------------------------------------
     */

    /**
     * Re-inserts {@code record} into {@code target}, preserving its favorite
     * status, using only kernel methods.
     *
     * @param target
     *            the catalog to insert into
     * @param record
     *            the game record to insert
     * @updates target
     * @requires <pre>
     * target is not null and record is not null and
     * not target.hasGame(record.id())
     * </pre>
     * @ensures target = #target union {record}
     */
    private static void restoreRecord(GameCatalog target, GameRecord record) {
        target.addGame(record.id(), record.title(), record.console(),
                record.filePath());
        if (record.isFavorite()) {
            target.setFavorite(record.id(), true);
        }
    }

    /*
     * Common methods (from Object) -------------------------------------------
     */

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof GameCatalog)) {
            return false;
        }
        GameCatalog other = (GameCatalog) obj;
        if (this.size() != other.size()) {
            return false;
        }

        boolean isEqual = true;
        GameCatalog temp = this.newInstance();
        while (this.size() > 0) {
            GameRecord current = this.removeAny();
            if (isEqual) {
                if (!other.hasGame(current.id())
                        || !other.game(current.id()).equals(current)) {
                    isEqual = false;
                }
            }
            restoreRecord(temp, current);
        }
        this.transferFrom(temp);
        return isEqual;
    }

    @Override
    public final int hashCode() {
        int hash = 0;
        GameCatalog temp = this.newInstance();
        while (this.size() > 0) {
            GameRecord current = this.removeAny();
            /*
             * Addition is commutative and associative, so hashCode is
             * order-independent and consistent with equals.
             */
            hash += current.hashCode();
            restoreRecord(temp, current);
        }
        this.transferFrom(temp);
        return hash;
    }

    @Override
    public final String toString() {
        StringBuilder result = new StringBuilder("{");
        GameCatalog temp = this.newInstance();
        boolean first = true;
        while (this.size() > 0) {
            GameRecord current = this.removeAny();
            if (!first) {
                result.append(", ");
            }
            result.append(current.toString());
            first = false;
            restoreRecord(temp, current);
        }
        this.transferFrom(temp);
        result.append("}");
        return result.toString();
    }

    /*
     * Other non-kernel methods -----------------------------------------------
     */

    @Override
    public final boolean isFavorite(String id) {
        assert id != null : "Violation of: id is not null";
        assert this.hasGame(id) : "Violation of: id is in this";

        return this.game(id).isFavorite();
    }

    @Override
    public final void toggleFavorite(String id) {
        assert id != null : "Violation of: id is not null";
        assert this.hasGame(id) : "Violation of: id is in this";

        boolean currentStatus = this.game(id).isFavorite();
        this.setFavorite(id, !currentStatus);
    }

    @Override
    public final Set<GameRecord> allGames() {
        Set<GameRecord> result = new Set1L<>();
        GameCatalog temp = this.newInstance();
        while (this.size() > 0) {
            GameRecord current = this.removeAny();
            result.add(current);
            restoreRecord(temp, current);
        }
        this.transferFrom(temp);
        return result;
    }

    @Override
    public final Set<GameRecord> gamesByConsole(String console) {
        assert console != null : "Violation of: console is not null";
        assert !console.isEmpty() : "Violation of: |console| > 0";

        Set<GameRecord> result = new Set1L<>();
        GameCatalog temp = this.newInstance();
        while (this.size() > 0) {
            GameRecord current = this.removeAny();
            if (current.console().equals(console)) {
                result.add(current);
            }
            restoreRecord(temp, current);
        }
        this.transferFrom(temp);
        return result;
    }

    @Override
    public final Set<GameRecord> favoriteGames() {
        Set<GameRecord> result = new Set1L<>();
        GameCatalog temp = this.newInstance();
        while (this.size() > 0) {
            GameRecord current = this.removeAny();
            if (current.isFavorite()) {
                result.add(current);
            }
            restoreRecord(temp, current);
        }
        this.transferFrom(temp);
        return result;
    }

    @Override
    public final int countByConsole(String console) {
        assert console != null : "Violation of: console is not null";
        assert !console.isEmpty() : "Violation of: |console| > 0";

        int count = 0;
        GameCatalog temp = this.newInstance();
        while (this.size() > 0) {
            GameRecord current = this.removeAny();
            if (current.console().equals(console)) {
                count++;
            }
            restoreRecord(temp, current);
        }
        this.transferFrom(temp);
        return count;
    }

    @Override
    public final void merge(GameCatalog other) {
        assert other != null : "Violation of: other is not null";
        assert other != this : "Violation of: other is not this";

        while (other.size() > 0) {
            GameRecord current = other.removeAny();
            assert !this.hasGame(current
                    .id()) : "Violation of: IDs in this and other are disjoint";
            restoreRecord(this, current);
        }
    }
}
