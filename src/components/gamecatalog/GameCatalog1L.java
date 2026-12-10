package components.gamecatalog;

import components.map.Map;
import components.map.Map1L;

/**
 * {@code GameCatalog} represented as an OSU {@code Map<String, GameRecord>}
 * with implementations of primary methods.
 *
 * @convention <pre>
 * $this.rep is not null and
 * for all (k, v) in $this.rep:
 *   k is not null and |k| > 0 and
 *   v is not null and
 *   v.id() = k and
 *   |v.title()| > 0 and |v.console()| > 0 and |v.filePath()| > 0
 * </pre>
 * @correspondence <pre>
 * this = {v: GAME_RECORD where there exists k: string of character
 *   such that (k, v) is in $this.rep}
 * </pre>
 *
 * @author Sean Kraft
 */
public class GameCatalog1L extends GameCatalogSecondary {

    /*
     * Private members --------------------------------------------------------
     */

    /**
     * Representation of {@code this}: maps each unique game ID to its immutable
     * {@code GameRecord}.
     */
    private Map<String, GameRecord> rep;

    /**
     * Creator of initial representation.
     */
    private void createNewRep() {
        this.rep = new Map1L<>();
    }

    /*
     * Constructors -----------------------------------------------------------
     */

    /**
     * No-argument constructor.
     */
    public GameCatalog1L() {
        this.createNewRep();
    }

    /*
     * Standard methods -------------------------------------------------------
     */

    @Override
    public final GameCatalog newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    @Override
    public final void clear() {
        this.createNewRep();
    }

    @Override
    public final void transferFrom(GameCatalog source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source instanceof GameCatalog1L : ""
                + "Violation of: source is of dynamic type GameCatalog1L";

        GameCatalog1L localSource = (GameCatalog1L) source;
        this.rep = localSource.rep;
        localSource.createNewRep();
    }

    /*
     * Kernel methods ---------------------------------------------------------
     */

    @Override
    public final void addGame(String id, String title, String console,
            String filePath) {
        assert id != null : "Violation of: id is not null";
        assert !id.isEmpty() : "Violation of: |id| > 0";
        assert title != null : "Violation of: title is not null";
        assert !title.isEmpty() : "Violation of: |title| > 0";
        assert console != null : "Violation of: console is not null";
        assert !console.isEmpty() : "Violation of: |console| > 0";
        assert filePath != null : "Violation of: filePath is not null";
        assert !filePath.isEmpty() : "Violation of: |filePath| > 0";
        assert !this.rep.hasKey(id) : "Violation of: id is not in this";

        GameRecord record = new SimpleGameRecord(id, title, console, filePath,
                false);
        this.rep.add(id, record);
    }

    @Override
    public final GameRecord removeGame(String id) {
        assert id != null : "Violation of: id is not null";
        assert this.rep.hasKey(id) : "Violation of: id is in this";

        return this.rep.remove(id).value();
    }

    @Override
    public final GameRecord removeAny() {
        assert this.rep.size() > 0 : "Violation of: |this| > 0";

        return this.rep.removeAny().value();
    }

    @Override
    public final boolean hasGame(String id) {
        assert id != null : "Violation of: id is not null";

        return this.rep.hasKey(id);
    }

    @Override
    public final GameRecord game(String id) {
        assert id != null : "Violation of: id is not null";
        assert this.rep.hasKey(id) : "Violation of: id is in this";

        return this.rep.value(id);
    }

    @Override
    public final void setFavorite(String id, boolean favorite) {
        assert id != null : "Violation of: id is not null";
        assert this.rep.hasKey(id) : "Violation of: id is in this";

        GameRecord current = this.rep.value(id);
        GameRecord updated = new SimpleGameRecord(current.id(), current.title(),
                current.console(), current.filePath(), favorite);
        this.rep.replaceValue(id, updated);
    }

    @Override
    public final int size() {
        return this.rep.size();
    }
}
