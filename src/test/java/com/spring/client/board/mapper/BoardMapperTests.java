package com.spring.client.board.mapper;

import com.spring.client.board.vo.Board;
import com.spring.common.dto.RequestDTO;
import lombok.Builder;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.Request;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

@SpringBootTest
@Slf4j
public class BoardMapperTests {
    @Autowired
    private BoardMapper boardMapper;

    @Test
    public void boardListTest() {
        RequestDTO requestDTO = new RequestDTO();
        boardMapper.boardList(requestDTO).stream().forEach(boardData -> log.info(boardData.toString()));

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

    @Test
    public void readCntUpdateTest() {
        int boardNumber = 1;
        int count = boardMapper.readCntUpdate(boardNumber);
        log.info("수정된 행의 수 : {}", count);
    }

    @Test
    public void boardDetailTest() {
        int boardNumber = 3;
        Optional<Board> board = boardMapper.boardDetail(boardNumber);
        log.info("데이터 존재 여부 : {}", board.isPresent());
        log.info("데이터 조회 : {}", board.toString());
    }

    @Test
    public void boardUpdateTest() {
        Board board = Board.builder()
                .boardTitle("용기가 필요할 때 수정~")
                .boardContent("당신이 할 수 있다고 믿든, 할 수 없다고 믿든, 믿는 대로 될 것이다.~")
                .boardPasswd("4321")
                .boardNumber(6).build();

        int count = boardMapper.boardUpdate(board);
        log.info("게시판 수정된 행의 수 : {}", count);

    }

    @Test
    public void boardDeleteTest() {
        int boardNumber = 6; //각자의 게시판 번호로 명시.
        log.info("게시판 삭제된 행의 수 : {}", boardMapper.boardDelete(boardNumber));
    }

    @Test
    public void testPwdConfirm() {
        Board board = Board.builder().boardNumber(1).boardPasswd("1234").build();
        int result = boardMapper.pwdConfirm(board);
        log.info("결과 : {}", result);
        log.info("일치 여부 : {}", ((result == 1) ? "일치" : "불일치"));
    }

    @Test
    public void boardSearchListTest() {
        RequestDTO requestDTO = RequestDTO.builder()
                .search("b_title").keyword("왕찬웅").build();
        boardMapper.boardList(requestDTO).stream().forEach(board -> log.info(board.toString()));
    }
    

}
