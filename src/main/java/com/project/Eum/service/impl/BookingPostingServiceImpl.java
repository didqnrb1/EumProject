package com.project.Eum.service.impl;

import com.project.Eum.domain.Posting;
import com.project.Eum.dto.DefaultDto;
import com.project.Eum.dto.PostingDto;
import com.project.Eum.mapper.PostingMapper;
import com.project.Eum.repository.BookingPostingRepository;
import com.project.Eum.service.BookingPostingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class BookingPostingServiceImpl implements BookingPostingService {

    final BookingPostingRepository bookingPostingRepository;
    final PostingMapper postingMapper;

    @Override
    public DefaultDto.CreateResDto create(PostingDto.CreateReqDto param) {
        return bookingPostingRepository.save(param.toEntity()).toCreateResDto();
    }

    @Override
    public void update(PostingDto.UpdateReqDto param) {
        Posting posting = bookingPostingRepository.findById(param.getId()).orElseThrow(() -> new RuntimeException("no data"));
        posting.update(param);
        bookingPostingRepository.save(posting);
    }

    @Override
    public void delete(PostingDto.UpdateReqDto param) {
        update(PostingDto.UpdateReqDto.builder().id(param.getId()).deleted(true).build());
    }

    public PostingDto.DetailResDto get(DefaultDto.DetailReqDto param) {

        PostingDto.DetailResDto res = postingMapper.detail(param.getId());
        return res;
    }

    @Override
    public PostingDto.DetailResDto detail(DefaultDto.DetailReqDto param) {
        return get(param);
    }

    public List<PostingDto.DetailResDto> addlist(List<PostingDto.DetailResDto> list) {
        List<PostingDto.DetailResDto> newList = new ArrayList<>();
        for (PostingDto.DetailResDto posting : list) {
            newList.add(get(DefaultDto.DetailReqDto.builder().id(posting.getId()).build()));
        }
        return newList;
    }

    @Override
    public List<PostingDto.DetailResDto> list(PostingDto.ListReqDto param) {
        List<PostingDto.DetailResDto> list = new ArrayList<>();
        List<PostingDto.DetailResDto> postings = postingMapper.list(param);
        return addlist(postings);
    }
    @Override
    public DefaultDto.PagedListResDto pagedList(PostingDto.PagedListReqDto param) {
        DefaultDto.PagedListResDto res = param.init(postingMapper.listCount(param));
        res.setList(addlist(postingMapper.pagedList(param)));
        return res;
    }

    @Override
    public List<PostingDto.DetailResDto> scrollList(PostingDto.ScrollListReqDto param) {
        return addlist(postingMapper.scrollList(param));
    }
}
