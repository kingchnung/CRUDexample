package com.spring.client.main.controller;

import com.spring.client.board.vo.Board;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
//@RequestMapping("/board")
public class MainController {


    @GetMapping("/")
    public String home() {
        return "client/template/main";
    }
}
