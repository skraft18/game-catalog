package components.gamecatalog;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import components.gamecatalog.GameCatalogKernel.GameRecord;

/**
 * Systematic JUnit test fixture for {@code GameCatalog1L}'s constructor,
 * {@code Standard} methods, and kernel methods.
 *
 * @author Sean Kraft
 */
public class GameCatalog1LTest {

    /**
     * Expected catalog size of three for testing.
     */
    private static final int THREE = 3;

    /**
     * Helper method to create an empty {@code GameCatalog1L}.
     *
     * @return a new empty {@code GameCatalog}
     */
    private GameCatalog createCatalog() {
        return new GameCatalog1L();
    }

    /**
     * Helper method to create a {@code GameCatalog1L} populated with three
     * sample retro games.
     *
     * @return a populated {@code GameCatalog}
     */
    private GameCatalog createSampleCatalog() {
        GameCatalog c = this.createCatalog();
        c.addGame("gcn-melee", "Super Smash Bros. Melee", "GameCube",
                "/roms/gcn/melee.iso");
        c.addGame("n64-oot", "The Legend of Zelda: Ocarina of Time", "N64",
                "/roms/n64/oot.z64");
        c.addGame("snes-smw", "Super Mario World", "SNES",
                "/roms/snes/smw.sfc");
        return c;
    }

    /*
     * Constructor tests ------------------------------------------------------
     */

    /**
     * Test no-argument constructor produces an empty catalog.
     */
    @Test
    public final void testNoArgumentConstructor() {
        GameCatalog c = this.createCatalog();
        assertEquals(0, c.size());
        assertFalse(c.hasGame("gcn-melee"));
    }

    /*
     * Standard method tests --------------------------------------------------
     */

    /**
     * Test {@code newInstance} returns an empty instance of the same dynamic
     * type without modifying the receiver.
     */
    @Test
    public final void testNewInstance() {
        GameCatalog c = this.createSampleCatalog();
        GameCatalog cExpected = this.createSampleCatalog();
        GameCatalog fresh = c.newInstance();

        assertEquals(0, fresh.size());
        assertEquals(c.getClass(), fresh.getClass());
        assertEquals(cExpected, c);
    }

    /**
     * Test {@code clear} on an empty catalog.
     */
    @Test
    public final void testClearEmpty() {
        GameCatalog c = this.createCatalog();
        GameCatalog cExpected = this.createCatalog();
        c.clear();

        assertEquals(0, c.size());
        assertEquals(cExpected, c);
    }

    /**
     * Test {@code clear} on a non-empty catalog with favorites.
     */
    @Test
    public final void testClearNonEmpty() {
        GameCatalog c = this.createSampleCatalog();
        c.setFavorite("gcn-melee", true);
        GameCatalog cExpected = this.createCatalog();
        c.clear();

        assertEquals(0, c.size());
        assertFalse(c.hasGame("gcn-melee"));
        assertEquals(cExpected, c);
    }

    /**
     * Test {@code transferFrom} from a non-empty catalog into an empty catalog.
     */
    @Test
    public final void testTransferFromNonEmptyToEmpty() {
        GameCatalog dest = this.createCatalog();
        GameCatalog src = this.createSampleCatalog();
        src.setFavorite("n64-oot", true);

        GameCatalog destExpected = this.createSampleCatalog();
        destExpected.setFavorite("n64-oot", true);
        GameCatalog srcExpected = this.createCatalog();

        dest.transferFrom(src);

        assertEquals(destExpected, dest);
        assertEquals(srcExpected, src);
    }

    /**
     * Test {@code transferFrom} from an empty catalog into a non-empty catalog.
     */
    @Test
    public final void testTransferFromEmptyToNonEmpty() {
        GameCatalog dest = this.createSampleCatalog();
        GameCatalog src = this.createCatalog();

        GameCatalog empty = this.createCatalog();
        dest.transferFrom(src);

        assertEquals(empty, dest);
        assertEquals(empty, src);
    }

    /**
     * Test {@code transferFrom} replaces existing contents in destination.
     */
    @Test
    public final void testTransferFromNonEmptyToNonEmpty() {
        GameCatalog dest = this.createCatalog();
        dest.addGame("gba-metroid", "Metroid Fusion", "GBA",
                "/roms/gba/fusion.gba");

        GameCatalog src = this.createSampleCatalog();
        GameCatalog destExpected = this.createSampleCatalog();
        GameCatalog srcExpected = this.createCatalog();

        dest.transferFrom(src);

        assertEquals(destExpected, dest);
        assertEquals(srcExpected, src);
    }

    /*
     * Kernel method tests ----------------------------------------------------
     */

    /**
     * Test {@code addGame} on an empty catalog.
     */
    @Test
    public final void testAddGameEmpty() {
        GameCatalog c = this.createCatalog();
        c.addGame("gcn-ww", "The Legend of Zelda: The Wind Waker", "GameCube",
                "/roms/gcn/windwaker.iso");

        assertEquals(1, c.size());
        assertTrue(c.hasGame("gcn-ww"));
        GameRecord r = c.game("gcn-ww");
        assertEquals("gcn-ww", r.id());
        assertEquals("The Legend of Zelda: The Wind Waker", r.title());
        assertEquals("GameCube", r.console());
        assertEquals("/roms/gcn/windwaker.iso", r.filePath());
        assertFalse(r.isFavorite());
    }

    /**
     * Test {@code addGame} allows different games to share the same title as
     * long as their IDs are unique.
     */
    @Test
    public final void testAddGameDuplicateTitleDistinctIds() {
        GameCatalog c = this.createCatalog();
        c.addGame("gcn-tp", "The Legend of Zelda: Twilight Princess",
                "GameCube", "/roms/gcn/tp.iso");
        c.addGame("wii-tp", "The Legend of Zelda: Twilight Princess", "Wii",
                "/roms/wii/tp.wbfs");

        assertEquals(2, c.size());
        assertTrue(c.hasGame("gcn-tp"));
        assertTrue(c.hasGame("wii-tp"));
        assertEquals("GameCube", c.game("gcn-tp").console());
        assertEquals("Wii", c.game("wii-tp").console());
    }

    /**
     * Test {@code removeGame} removes the only game in a catalog.
     */
    @Test
    public final void testRemoveGameSingle() {
        GameCatalog c = this.createCatalog();
        c.addGame("gcn-melee", "Super Smash Bros. Melee", "GameCube",
                "/roms/gcn/melee.iso");

        GameRecord removed = c.removeGame("gcn-melee");

        assertEquals("gcn-melee", removed.id());
        assertEquals("Super Smash Bros. Melee", removed.title());
        assertEquals(0, c.size());
        assertFalse(c.hasGame("gcn-melee"));
    }

    /**
     * Test {@code removeGame} on a favorited game removes the game and its
     * favorite status, and re-adding the ID starts with favorite false.
     */
    @Test
    public final void testRemoveGameClearsFavoriteStatus() {
        GameCatalog c = this.createSampleCatalog();
        c.setFavorite("gcn-melee", true);

        GameRecord removed = c.removeGame("gcn-melee");
        assertTrue(removed.isFavorite());
        assertEquals(2, c.size());
        assertFalse(c.hasGame("gcn-melee"));

        c.addGame("gcn-melee", "Super Smash Bros. Melee", "GameCube",
                "/roms/gcn/melee.iso");
        assertFalse(c.game("gcn-melee").isFavorite());
    }

    /**
     * Test {@code removeAny} on a single-element catalog.
     */
    @Test
    public final void testRemoveAnySingle() {
        GameCatalog c = this.createCatalog();
        c.addGame("n64-sm64", "Super Mario 64", "N64", "/roms/n64/sm64.z64");

        GameRecord removed = c.removeAny();

        assertEquals("n64-sm64", removed.id());
        assertEquals(0, c.size());
        assertFalse(c.hasGame("n64-sm64"));
    }

    /**
     * Test {@code removeAny} on a multi-element catalog removes one valid
     * record and leaves the rest intact.
     */
    @Test
    public final void testRemoveAnyMultiple() {
        GameCatalog c = this.createSampleCatalog();
        GameCatalog cOrig = this.createSampleCatalog();

        GameRecord removed = c.removeAny();

        assertEquals(2, c.size());
        assertFalse(c.hasGame(removed.id()));
        assertTrue(cOrig.hasGame(removed.id()));
        assertEquals(cOrig.game(removed.id()), removed);
    }

    /**
     * Test {@code hasGame} when empty, present, and absent, verifying the
     * catalog is not modified.
     */
    @Test
    public final void testHasGame() {
        GameCatalog empty = this.createCatalog();
        assertFalse(empty.hasGame("missing"));
        assertEquals(0, empty.size());

        GameCatalog c = this.createSampleCatalog();
        GameCatalog cCopy = this.createSampleCatalog();

        assertTrue(c.hasGame("gcn-melee"));
        assertTrue(c.hasGame("n64-oot"));
        assertFalse(c.hasGame("ps1-ff7"));
        assertEquals(cCopy, c);
    }

    /**
     * Test {@code game} retrieves the expected record without mutating the
     * catalog.
     */
    @Test
    public final void testGameRetrievalRestoresState() {
        GameCatalog c = this.createSampleCatalog();
        c.setFavorite("snes-smw", true);
        GameCatalog cCopy = this.createSampleCatalog();
        cCopy.setFavorite("snes-smw", true);

        GameRecord r = c.game("snes-smw");

        assertEquals("snes-smw", r.id());
        assertEquals("Super Mario World", r.title());
        assertEquals("SNES", r.console());
        assertEquals("/roms/snes/smw.sfc", r.filePath());
        assertTrue(r.isFavorite());
        assertEquals(cCopy, c);
    }

    /**
     * Test {@code setFavorite} toggling from false to true, idempotent true to
     * true, and back to false without changing other fields or records.
     */
    @Test
    public final void testSetFavoriteTransitions() {
        GameCatalog c = this.createSampleCatalog();

        assertFalse(c.game("gcn-melee").isFavorite());

        c.setFavorite("gcn-melee", true);
        assertTrue(c.game("gcn-melee").isFavorite());
        assertEquals("Super Smash Bros. Melee", c.game("gcn-melee").title());
        assertFalse(c.game("n64-oot").isFavorite());

        c.setFavorite("gcn-melee", true);
        assertTrue(c.game("gcn-melee").isFavorite());

        c.setFavorite("gcn-melee", false);
        assertFalse(c.game("gcn-melee").isFavorite());
        assertEquals(THREE, c.size());
    }

    /**
     * Test {@code size} across empty, additions, and removals.
     */
    @Test
    public final void testSize() {
        GameCatalog c = this.createCatalog();
        assertEquals(0, c.size());

        c.addGame("wii-sports", "Wii Sports", "Wii",
                "/roms/wii/wii_sports.wbfs");
        assertEquals(1, c.size());

        c.addGame("wii-sluggers", "Mario Super Sluggers", "Wii",
                "/roms/wii/mario_super_sluggers.wbfs");
        assertEquals(2, c.size());

        c.addGame("wii-bass", "SEGA Bass Fishing", "Wii",
                "/roms/wii/sega_bass_fishing.wbfs");
        assertEquals(THREE, c.size());

        c.removeGame("wii-sports");
        assertEquals(2, c.size());

        c.removeAny();
        assertEquals(1, c.size());

        c.removeAny();
        assertEquals(0, c.size());
    }
}
