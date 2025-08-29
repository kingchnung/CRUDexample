package com.spring.client.board.mapper;

import com.spring.client.board.vo.Board;
import lombok.Builder;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
public class BoardMapperTests {
    @Autowired
    private BoardMapper boardMapper;

    @Test
    public void boardListTest() {
        Board board = null;
        boardMapper.boardList(board).stream().forEach(boardData -> log.info(boardData.toString()));

    }
    @Test
    public void boardInsert() {
        Board board = Board.builder()
                .boardName("김철수")
                .boardTitle("화이팅")
                .boardContent("화이팅입니다~")
                .boardPasswd("1818").build();
        int count = boardMapper.boardInsert(board);
        log.info("입력된 행의 수 : {}", count);
    }
}
