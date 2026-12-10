package components.gamecatalog;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import components.gamecatalog.GameCatalogKernel.GameRecord;
import components.set.Set;
import components.set.Set1L;

/**
 * Systematic JUnit test fixture for {@code GameCatalogSecondary}'s secondary
 * methods, common {@code Object} methods, and {@code GameRecord} behavior.
 *
 * @author Sean Kraft
 */
public class GameCatalogTest {

    /**
     * Expected catalog size of three for testing.
     */
    private static final int THREE = 3;

    /**
     * Expected catalog size of four for testing.
     */
    private static final int FOUR = 4;

    /**
     * Helper method to create an empty {@code GameCatalog}.
     *
     * @return a new empty {@code GameCatalog}
     */
    private GameCatalog createCatalog() {
        return new GameCatalog1L();
    }

    /**
     * Helper method to create a populated {@code GameCatalog} with multiple
     * consoles and mixed favorite statuses.
     *
     * @return a populated {@code GameCatalog}
     */
    private GameCatalog createPopulatedCatalog() {
        GameCatalog c = this.createCatalog();
        c.addGame("gcn-melee", "Super Smash Bros. Melee", "GameCube",
                "/roms/gcn/melee.iso");
        c.addGame("gcn-sunshine", "Super Mario Sunshine", "GameCube",
                "/roms/gcn/sunshine.iso");
        c.addGame("n64-oot", "The Legend of Zelda: Ocarina of Time", "N64",
                "/roms/n64/oot.z64");
        c.addGame("snes-ct", "Chrono Trigger", "SNES", "/roms/snes/ct.sfc");

        c.setFavorite("gcn-melee", true);
        c.setFavorite("snes-ct", true);
        return c;
    }

    /*
     * Secondary method tests -------------------------------------------------
     */

    /**
     * Test {@code isFavorite} on both favorite and non-favorite games, ensuring
     * the catalog is restored.
     */
    @Test
    public final void testIsFavorite() {
        GameCatalog c = this.createPopulatedCatalog();
        GameCatalog cExpected = this.createPopulatedCatalog();

        assertTrue(c.isFavorite("gcn-melee"));
        assertFalse(c.isFavorite("gcn-sunshine"));
        assertTrue(c.isFavorite("snes-ct"));
        assertEquals(cExpected, c);
    }

    /**
     * Test {@code toggleFavorite} flips false to true and true to false.
     */
    @Test
    public final void testToggleFavorite() {
        GameCatalog c = this.createPopulatedCatalog();

        c.toggleFavorite("gcn-sunshine");
        assertTrue(c.isFavorite("gcn-sunshine"));

        c.toggleFavorite("gcn-melee");
        assertFalse(c.isFavorite("gcn-melee"));

        c.toggleFavorite("gcn-sunshine");
        assertFalse(c.isFavorite("gcn-sunshine"));
        assertEquals(FOUR, c.size());
    }

    /**
     * Test {@code allGames} on an empty catalog.
     */
    @Test
    public final void testAllGamesEmpty() {
        GameCatalog c = this.createCatalog();
        Set<GameRecord> games = c.allGames();

        assertEquals(0, games.size());
        assertEquals(0, c.size());
    }

    /**
     * Test {@code allGames} on a populated catalog returns every record and
     * preserves the catalog's state.
     */
    @Test
    public final void testAllGamesNonEmpty() {
        GameCatalog c = this.createPopulatedCatalog();
        GameCatalog cExpected = this.createPopulatedCatalog();

        Set<GameRecord> games = c.allGames();

        Set<GameRecord> expected = new Set1L<>();
        expected.add(cExpected.game("gcn-melee"));
        expected.add(cExpected.game("gcn-sunshine"));
        expected.add(cExpected.game("n64-oot"));
        expected.add(cExpected.game("snes-ct"));

        assertEquals(expected, games);
        assertEquals(cExpected, c);
    }

    /**
     * Test {@code gamesByConsole} on an empty catalog.
     */
    @Test
    public final void testGamesByConsoleEmpty() {
        GameCatalog c = this.createCatalog();
        Set<GameRecord> result = c.gamesByConsole("GameCube");

        assertEquals(0, result.size());
        assertEquals(0, c.size());
    }

    /**
     * Test {@code gamesByConsole} when no games match the requested console.
     */
    @Test
    public final void testGamesByConsoleNoMatch() {
        GameCatalog c = this.createPopulatedCatalog();
        GameCatalog cExpected = this.createPopulatedCatalog();

        Set<GameRecord> result = c.gamesByConsole("Dreamcast");

        assertEquals(0, result.size());
        assertEquals(cExpected, c);
    }

    /**
     * Test {@code gamesByConsole} when multiple games match the console.
     */
    @Test
    public final void testGamesByConsoleMultipleMatches() {
        GameCatalog c = this.createPopulatedCatalog();
        GameCatalog cExpected = this.createPopulatedCatalog();

        Set<GameRecord> result = c.gamesByConsole("GameCube");

        Set<GameRecord> expected = new Set1L<>();
        expected.add(cExpected.game("gcn-melee"));
        expected.add(cExpected.game("gcn-sunshine"));

        assertEquals(expected, result);
        assertEquals(cExpected, c);
    }

    /**
     * Test {@code favoriteGames} on an empty catalog and a catalog with no
     * favorites.
     */
    @Test
    public final void testFavoriteGamesNone() {
        GameCatalog empty = this.createCatalog();
        assertEquals(0, empty.favoriteGames().size());

        GameCatalog noFavs = this.createCatalog();
        noFavs.addGame("n64-mk64", "Mario Kart 64", "N64", "/roms/mk64.z64");
        GameCatalog noFavsExpected = this.createCatalog();
        noFavsExpected.addGame("n64-mk64", "Mario Kart 64", "N64",
                "/roms/mk64.z64");

        assertEquals(0, noFavs.favoriteGames().size());
        assertEquals(noFavsExpected, noFavs);
    }

    /**
     * Test {@code favoriteGames} returns only favorited records and restores
     * the catalog.
     */
    @Test
    public final void testFavoriteGamesSome() {
        GameCatalog c = this.createPopulatedCatalog();
        GameCatalog cExpected = this.createPopulatedCatalog();

        Set<GameRecord> favs = c.favoriteGames();

        Set<GameRecord> expected = new Set1L<>();
        expected.add(cExpected.game("gcn-melee"));
        expected.add(cExpected.game("snes-ct"));

        assertEquals(expected, favs);
        assertEquals(cExpected, c);
    }

    /**
     * Test {@code countByConsole} on empty, zero-match, single-match, and
     * multi-match cases while preserving catalog state.
     */
    @Test
    public final void testCountByConsole() {
        GameCatalog empty = this.createCatalog();
        assertEquals(0, empty.countByConsole("GameCube"));

        GameCatalog c = this.createPopulatedCatalog();
        GameCatalog cExpected = this.createPopulatedCatalog();

        assertEquals(2, c.countByConsole("GameCube"));
        assertEquals(1, c.countByConsole("N64"));
        assertEquals(1, c.countByConsole("SNES"));
        assertEquals(0, c.countByConsole("PS2"));
        assertEquals(cExpected, c);
    }

    /**
     * Test {@code merge} with an empty source catalog.
     */
    @Test
    public final void testMergeWithEmptyOther() {
        GameCatalog dest = this.createPopulatedCatalog();
        GameCatalog destExpected = this.createPopulatedCatalog();
        GameCatalog other = this.createCatalog();

        dest.merge(other);

        assertEquals(destExpected, dest);
        assertEquals(0, other.size());
    }

    /**
     * Test {@code merge} into an empty destination catalog preserves favorites
     * and clears source.
     */
    @Test
    public final void testMergeIntoEmptyDest() {
        GameCatalog dest = this.createCatalog();
        GameCatalog other = this.createPopulatedCatalog();
        GameCatalog destExpected = this.createPopulatedCatalog();

        dest.merge(other);

        assertEquals(destExpected, dest);
        assertEquals(0, other.size());
    }

    /**
     * Test {@code merge} combining two non-empty disjoint catalogs preserves
     * all records and favorite statuses and clears {@code other}.
     */
    @Test
    public final void testMergeTwoNonEmptyCatalogs() {
        GameCatalog dest = this.createCatalog();
        dest.addGame("gcn-melee", "Super Smash Bros. Melee", "GameCube",
                "/roms/gcn/melee.iso");
        dest.setFavorite("gcn-melee", true);

        GameCatalog other = this.createCatalog();
        other.addGame("wii-sports", "Wii Sports", "Wii",
                "/roms/wii/wii_sports.wbfs");
        other.setFavorite("wii-sports", true);
        other.addGame("wii-sluggers", "Mario Super Sluggers", "Wii",
                "/roms/wii/mario_super_sluggers.wbfs");
        other.addGame("wii-bass", "SEGA Bass Fishing", "Wii",
                "/roms/wii/sega_bass_fishing.wbfs");

        dest.merge(other);

        assertEquals(0, other.size());
        assertEquals(FOUR, dest.size());
        assertTrue(dest.isFavorite("gcn-melee"));
        assertTrue(dest.isFavorite("wii-sports"));
        assertFalse(dest.isFavorite("wii-sluggers"));
        assertFalse(dest.isFavorite("wii-bass"));
    }

    /**
     * Test filtering and counting a collection of Wii titles including Wii
     * Sports, Mario Super Sluggers, and SEGA Bass Fishing.
     */
    @Test
    public final void testWiiGamesFilteringAndCount() {
        GameCatalog c = this.createCatalog();
        c.addGame("wii-sports", "Wii Sports", "Wii",
                "/roms/wii/wii_sports.wbfs");
        c.addGame("wii-sluggers", "Mario Super Sluggers", "Wii",
                "/roms/wii/mario_super_sluggers.wbfs");
        c.addGame("wii-bass", "SEGA Bass Fishing", "Wii",
                "/roms/wii/sega_bass_fishing.wbfs");
        c.addGame("gcn-melee", "Super Smash Bros. Melee", "GameCube",
                "/roms/gcn/melee.iso");

        c.setFavorite("wii-sports", true);
        c.setFavorite("wii-sluggers", true);

        assertEquals(THREE, c.countByConsole("Wii"));
        assertEquals(THREE, c.gamesByConsole("Wii").size());
        assertEquals(2, c.favoriteGames().size());
        assertTrue(c.isFavorite("wii-sports"));
        assertTrue(c.isFavorite("wii-sluggers"));
        assertFalse(c.isFavorite("wii-bass"));
    }

    /*
     * Common Object method tests ---------------------------------------------
     */

    /**
     * Test {@code equals} for reflexivity, order independence, null, wrong
     * type, different size, and different favorite status.
     */
    @Test
    public final void testEquals() {
        GameCatalog c1 = this.createCatalog();
        c1.addGame("a", "Alpha", "NES", "/a.nes");
        c1.addGame("b", "Beta", "SNES", "/b.sfc");
        c1.setFavorite("a", true);

        /*
         * Insert in reverse order to verify unordered equality.
         */
        GameCatalog c2 = this.createCatalog();
        c2.addGame("b", "Beta", "SNES", "/b.sfc");
        c2.addGame("a", "Alpha", "NES", "/a.nes");
        c2.setFavorite("a", true);

        GameCatalog diffFav = this.createCatalog();
        diffFav.addGame("a", "Alpha", "NES", "/a.nes");
        diffFav.addGame("b", "Beta", "SNES", "/b.sfc");

        GameCatalog diffSize = this.createCatalog();
        diffSize.addGame("a", "Alpha", "NES", "/a.nes");
        diffSize.setFavorite("a", true);

        Object notACatalog = "not a catalog";

        assertTrue(c1.equals(c1));
        assertTrue(c1.equals(c2));
        assertTrue(c2.equals(c1));
        assertFalse(c1.equals(diffFav));
        assertFalse(c1.equals(diffSize));
        assertFalse(c1.equals(null));
        assertFalse(c1.equals(notACatalog));
    }

    /**
     * Test {@code hashCode} consistency with {@code equals} regardless of
     * insertion order and verify state is preserved.
     */
    @Test
    public final void testHashCode() {
        GameCatalog empty1 = this.createCatalog();
        GameCatalog empty2 = this.createCatalog();
        assertEquals(empty1.hashCode(), empty2.hashCode());

        GameCatalog c1 = this.createCatalog();
        c1.addGame("a", "Alpha", "NES", "/a.nes");
        c1.addGame("b", "Beta", "SNES", "/b.sfc");
        c1.setFavorite("b", true);

        GameCatalog c2 = this.createCatalog();
        c2.addGame("b", "Beta", "SNES", "/b.sfc");
        c2.addGame("a", "Alpha", "NES", "/a.nes");
        c2.setFavorite("b", true);

        assertEquals(c1.hashCode(), c2.hashCode());
        assertEquals(2, c1.size());
        assertEquals(c1, c2);
    }

    /**
     * Test {@code toString} on empty, single-element, and multi-element
     * catalogs while preserving state.
     */
    @Test
    public final void testToString() {
        GameCatalog empty = this.createCatalog();
        assertEquals("{}", empty.toString());

        GameCatalog single = this.createCatalog();
        single.addGame("n64-sm64", "Super Mario 64", "N64", "/roms/sm64.z64");
        assertEquals("{(n64-sm64, Super Mario 64, N64, /roms/sm64.z64, "
                + "favorite=false)}", single.toString());
        assertEquals(1, single.size());

        GameCatalog multi = this.createPopulatedCatalog();
        GameCatalog multiExpected = this.createPopulatedCatalog();
        String text = multi.toString();
        assertTrue(text.startsWith("{"));
        assertTrue(text.endsWith("}"));
        assertTrue(text.contains("gcn-melee"));
        assertTrue(text.contains("snes-ct"));
        assertEquals(multiExpected, multi);
    }

    /**
     * Test {@code GameRecord} equality, hashCode, and immutability semantics.
     */
    @Test
    public final void testGameRecordCommonMethods() {
        GameCatalog c = this.createCatalog();
        c.addGame("gcn-melee", "Super Smash Bros. Melee", "GameCube",
                "/roms/gcn/melee.iso");
        GameRecord beforeFav = c.game("gcn-melee");

        c.setFavorite("gcn-melee", true);
        GameRecord afterFav = c.game("gcn-melee");

        /*
         * Previously retrieved record remains immutable even after catalog
         * state updates.
         */
        Object notARecord = "string";

        assertFalse(beforeFav.isFavorite());
        assertTrue(afterFav.isFavorite());
        assertNotEquals(beforeFav, afterFav);
        assertFalse(beforeFav.equals(null));
        assertFalse(beforeFav.equals(notARecord));
    }
}
