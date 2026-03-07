package com.hmdp;

import com.hmdp.service.impl.ShopServiceImpl;
import com.hmdp.utils.RedisIdWorker;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SpringBootTest
public class HmDianPingApplicationTests {

//    @Test
//    public void test(){
//        System.out.println("Hello World");
//    }
    @Autowired
    private ShopServiceImpl shopServiceImpl;

    @Resource
    private RedisIdWorker redisIdWorker;

    private ExecutorService es = Executors.newFixedThreadPool(500);



    @Test
    public void testRedisIdWorker() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(30);

        Runnable tesk = () ->{
           for (int i = 0; i < 100; i++) {
               long id = redisIdWorker.nextId("order");
               System.out.println("id:" + id);
           }
           latch.countDown();
       };
        long begin = System.currentTimeMillis();
        for(int i = 0 ; i < 30 ; i++){
           es.submit(tesk);
       }
        latch.await();
        long end = System.currentTimeMillis();
        System.out.println("time = "+(end - begin)+"ms");
    }

}
