package com.example.demo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.hamcrest.Matchers.containsString;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

/**
 * {@link DemoCon} の Web レイヤーを検証するテストクラス。
 * {@code @WebMvcTest} により対象コントローラーだけを読み込み、
 * {@link MockMvc} で実サーバーを起動せずに HTTP リクエストを模擬する。
 */
@WebMvcTest(DemoCon.class)
class DemoConTest {

    @Autowired
    private MockMvc mockMvc;

    /**
     * {@code param} を指定した場合、その値があいさつ文に反映されることを確認する。
     */
    @Test
    void hello_パラメータ指定あり() throws Exception {
        mockMvc.perform(get("/hello").param("param", "Taro"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Hello Taro! ")))
                .andExpect(content().string(containsString("<header>")))
                .andExpect(content().string(containsString("<footer>")))
                .andExpect(content().string(containsString("ページを再読み込み")));
    }

    /**
     * {@code param} を省略した場合、既定値 {@code World} が使われることを確認する。
     */
    @Test
    void hello_パラメータ省略時は既定値() throws Exception {
        mockMvc.perform(get("/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Hello World! ")))
                .andExpect(content().string(containsString("background-color: navy")))
                .andExpect(content().string(containsString("color: white")));
    }
}
