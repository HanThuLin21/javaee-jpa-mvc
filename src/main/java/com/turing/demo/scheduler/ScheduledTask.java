package com.turing.demo.scheduler;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ScheduledTask {
	
	private static final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
	
//	@Scheduled(fixedRate = 5000)
//	public void reportCurrentTime() {
//		System.out.println("The time is now " + dateFormat.format(new Date()));
//	}
	
//	@Scheduled(initialDelay = 1000 ,fixedRate = 5000)
//	public void initialDelay() {
//		System.out.println("The fixed delay 1s, time is now " + dateFormat.format(new Date()));
//	}
	
//	@Scheduled(cron="*/5 * * * * WED-FRI")
	@Scheduled(cron="*/5 * 20 * * WED-FRI")
	public void cronTask() {
		System.out.println("cron */5 * * * * MON-FRI seconds now " +dateFormat.format(new Date()));
	}

}
