package com.example.demo;

//import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST API を提供するコントローラークラス。
 * {@code @RestController} を付与しているため、各メソッドの戻り値が
 * そのまま HTTP レスポンスボディとして返されます。
 */
@RestController
//@Controller
public class DemoCon {

    /**
     * {@code GET /hello} へのリクエストを処理し、あいさつ文を返します。
     *
     * @param param あいさつの対象となる名前。リクエストパラメータ {@code param} で指定する。
     *              省略時は既定値 {@code "World"} を使用する。
     * @return "Hello <param>! " 形式の文字列
     */
    @GetMapping("/hello")
    public String getMethodName(@RequestParam(value="param", defaultValue = "World") String param) {
        // 受け取ったパラメータを埋め込んだあいさつ文を生成して返す
        return String.format("Hello %s! ", param);
    }
}