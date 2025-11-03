package com.project.Eum.service;

import com.project.Eum.dto.DefaultDto;
import com.project.Eum.dto.BoardDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BoardService {
    DefaultDto.CreateResDto create(BoardDto.CreateReqDto param);
    void update(BoardDto.UpdateReqDto param);
    void delete(BoardDto.UpdateReqDto param);
    BoardDto.DetailResDto detail(DefaultDto.DetailReqDto param);
    List<BoardDto.DetailResDto> list(BoardDto.ListReqDto param);
}
