package org.example.threads;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class UseMyThread {
    public static void main(String[] args) {

        //This creates 10 separate threads:

        //start at 0 and increment by 1
        List<MyThread> threads = Stream.iterate(0, n-> n+1)
                //creates a stream of numbers (0 to 9) - Also invoke MyThread constructor:
                .map(MyThread::new)
                .limit(10)
                .collect(Collectors.toList());
        threads.forEach(MyThread::start);
    }
}
