package com.example.mysns;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*; //assertNotNull
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@SpringBootTest
class MysnsApplicationTests {

	@Autowired
	private FeedDAO feedDAO;

	@Test
	void contextLoads() {
	}


	FeedVO insertSample(){

		FeedVO feed = new FeedVO();
		feed.setContent("test");
		feed.setUserId("testUser");
		feed.setCreatedAt(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

		feedDAO.insertFeed(feed);

		return feed;
	}


	@Test
	void FeedInsertTest(){
		FeedVO feed = insertSample();

		System.out.println(feed.getNo());
		assertNotNull(feed.getNo(), "insert 후 feedNo가 null이 나오면 안됨");
	}



	// db에 값을 넣어 보고,
	// 그 db가 어떻게 채워져 있는 지를 생각을 해서 테스트 해보는 코드를
	// 작성 하는 것

	@Test
	void selectAllFeedTest(){

		FeedInsertTest();

		List<FeedVO> feeds = feedDAO.selectAllFeed();

		assertNotNull(feeds);
		assertFalse(feeds.isEmpty());


	}


	@Test
	void selectFeedTest() {
		FeedVO feed = insertSample();
		System.out.println(feed.getNo());

		FeedVO feed2 = feedDAO.selectFeed(feed.getNo());
		assertEquals(feed.getNo(),feed2.getNo());
	}

	@Test
	void deleteFeedTest(){
		FeedVO feed = insertSample();

		feedDAO.deleteFeed(feed.getNo());

		FeedVO feed2 = feedDAO.selectFeed(feed.getNo());
		assertNull(feed2, "삭제 후 NULL이어야 합니다");
	}


}