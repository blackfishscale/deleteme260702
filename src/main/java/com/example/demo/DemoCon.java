package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

/**
 * UI を提供するコントローラークラス。
 */
@Controller
public class DemoCon {

    /**
     * {@code GET /hello} へのリクエストを処理し、あいさつ文を返します。
     *
     * @param param あいさつの対象となる名前。リクエストパラメータ {@code param} で指定する。
     *              省略時は既定値 {@code "World"} を使用する。
     * @return 表示するテンプレート名
     */
    @GetMapping("/hello")
    public String getMethodName(@RequestParam(value = "param", defaultValue = "World") String param, Model model) {
        model.addAttribute("message", String.format("Hello %s! ", param));
        return "hello";
    }
}