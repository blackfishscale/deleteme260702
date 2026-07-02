package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot アプリケーションのエントリーポイントとなるクラス。
 * {@code @SpringBootApplication} により、自動設定・コンポーネントスキャン・
 * 設定クラスの登録がまとめて有効化されます。
 */
@SpringBootApplication
public class DemoApplication {

	/**
	 * アプリケーションを起動するメインメソッド。
	 *
	 * @param args コマンドライン引数
	 */
	public static void main(String[] args) {
		// Spring Boot アプリケーションを起動する
		SpringApplication.run(DemoApplication.class, args);
	}

}
