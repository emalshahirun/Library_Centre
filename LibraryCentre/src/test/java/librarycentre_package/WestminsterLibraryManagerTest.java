package librarycentre_package;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WestminsterLibraryManagerTest {
    @Test
    public void testAddedItems(){
        DVD dvd = new DVD("horowpathaana","ISBN001");
        assertEquals("horowpathaana",dvd.getTitle());
    }
    @Test
    public void checkSize(){
        WestminsterLibraryManager manager = new WestminsterLibraryManager(5);
        DVD dvd = new DVD("Sandil","ISBN009");
        manager.addItemToList(dvd);
        assertEquals(1,manager.itemList.size());
    }
}