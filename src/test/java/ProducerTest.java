import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProducerTest {


    @Test
    void producerTest() {
        Buffer incommingBelt = new Buffer(3,1);

        Producer producer = new Producer(incommingBelt);

        Thread producerThread = new Thread(producer);
        producerThread.start();
        try {
            producerThread.sleep(100);

            String flaske1 = incommingBelt.take();
            String flaske2 = incommingBelt.take();
            String flaske3 = incommingBelt.take();

            int id1 = Integer.parseInt(flaske1.replaceAll("[^0-9]",""));
            int id2 = Integer.parseInt(flaske2.replaceAll("[^0-9]",""));
            int id3 = Integer.parseInt(flaske3.replaceAll("[^0-9]",""));

            assertEquals(1,id1);
            assertEquals(2,id2);
            assertEquals(3,id3);

        }catch(InterruptedException e){}

        producerThread.interrupt();





    }


}