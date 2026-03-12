import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SplitterTest {

    @Test
    void testSorting() throws InterruptedException {
        Buffer incommingbelt = new Buffer(10, 1);
        Buffer beerBelt = new Buffer(10, 1);
        Buffer sodabelt = new Buffer(10, 1);

        Splitter splitter = new Splitter(incommingbelt, beerBelt, sodabelt);

        incommingbelt.put("øl1");
        incommingbelt.put("sodavand2");

        Thread threadSplitter = new Thread(splitter);

        threadSplitter.start();
        Thread.sleep(100);

        assertEquals(0, incommingbelt.getSize());
        assertEquals(1, beerBelt.getSize());
        assertEquals(1, sodabelt.getSize());

        threadSplitter.interrupt();
    }

    @Test
    void testSortingWrongItem() throws InterruptedException {
        Buffer incommingbelt = new Buffer(10, 1);
        Buffer beerBelt = new Buffer(10, 1);
        Buffer sodabelt = new Buffer(10, 1);

        Splitter splitter = new Splitter(incommingbelt, beerBelt, sodabelt);

        incommingbelt.put("mælk");

        Thread threadSplitter = new Thread(splitter);

        threadSplitter.start();
        Thread.sleep(100);

        assertEquals(0, incommingbelt.getSize());
        assertEquals(0, beerBelt.getSize());
        assertEquals(0, sodabelt.getSize());

        threadSplitter.interrupt();
    }




}