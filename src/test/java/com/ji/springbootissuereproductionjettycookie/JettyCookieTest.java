package com.ji.springbootissuereproductionjettycookie;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class JettyCookieTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void testStateless() {
        // 첫 번째 요청
        ResponseEntity<String> resp1 = restTemplate.getForEntity("/", String.class);
        assertEquals("New User", resp1.getBody());

        // 두 번째 요청 (원래는 "New User"가 나와야 정상인데, Jetty는 쿠키를 들고가서 "Old User"가 나옴)
        ResponseEntity<String> resp2 = restTemplate.getForEntity("/", String.class);

        // 여기서 에러(빨간줄)가 터져야 함!
        assertEquals("New User", resp2.getBody(), "Jetty client should be stateless but it's keeping cookies!");
    }
}