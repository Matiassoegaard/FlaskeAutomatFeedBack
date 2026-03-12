import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BufferTest {

    @Test
    void testFifo() throws InterruptedException {
        Buffer buffer = new Buffer(5,1);

        buffer.put("øl1");
        buffer.put("sodavand2");
        buffer.put("sodavand3");

        String firstBottle = buffer.take();
        assertEquals("øl1",  firstBottle, "første flaske skal være øl1");
        String secondBottle = buffer.take();
        assertEquals("sodavand2", secondBottle, "anden flaske skal være sodavand2");
        String thirdBottle = buffer.take();
        assertEquals("sodavand3", thirdBottle, "tredje flaske skal være sodavand3");


    }

    @Test
    void testMaxCapacity() throws InterruptedException {
        Buffer buffer = new Buffer(5,1);

        for (int i = 0; i < 5; i++) {
            buffer.put("Flaske" + i);
        }

        assertEquals(5,buffer.getSize());

        Thread testThread = new Thread(() ->{
            try {
                buffer.put("Flaske6");
            }catch (InterruptedException e){

            }
        });
        testThread.start();
        testThread.sleep(100);
        assertEquals(5,buffer.getSize());
        testThread.interrupt();
    }


}