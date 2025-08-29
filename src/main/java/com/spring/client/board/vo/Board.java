package com.spring.client.board.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Board {
    private int boardNumber;
    private String boardName;
    private String boardTitle;
    private String boardContent;
    private String boardDate;
    private String boardPasswd;
    private int boardReadcnt;
}
