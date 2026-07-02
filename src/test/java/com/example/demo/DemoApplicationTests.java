package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * アプリケーションの基本的な動作を確認するテストクラス。
 * {@code @SpringBootTest} により、テスト実行時に Spring の
 * アプリケーションコンテキストが読み込まれます。
 */
@SpringBootTest
class DemoApplicationTests {

	/**
	 * アプリケーションコンテキストが正常に起動できることを確認するテスト。
	 * コンテキストの読み込みに失敗した場合はこのテストが失敗する。
	 */
	@Test
	void contextLoads() {
	}

}
