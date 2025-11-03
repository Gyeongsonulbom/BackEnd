package com.library.gyeongsonulbom.service;

import com.library.gyeongsonulbom.dto.info.InfoDetailListResponseDto;
import com.library.gyeongsonulbom.dto.info.InfoDetailResponseDto;
import com.library.gyeongsonulbom.dto.info.InfoListResponseDto;

import java.util.List;

public interface InfoServiceInterface {

    // 도움말 목록
    List<InfoListResponseDto> infoList();

    // 도움말 더보기 목록
    List<InfoDetailListResponseDto> infoDetailList();

    // 도움말 상세
    InfoDetailResponseDto infoDetail(Long id);
}
