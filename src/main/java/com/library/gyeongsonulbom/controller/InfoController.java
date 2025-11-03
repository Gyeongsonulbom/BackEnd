package com.library.gyeongsonulbom.controller;

import com.library.gyeongsonulbom.dto.Response;
import com.library.gyeongsonulbom.dto.info.InfoDetailListResponseDto;
import com.library.gyeongsonulbom.dto.info.InfoDetailResponseDto;
import com.library.gyeongsonulbom.dto.info.InfoListResponseDto;
import com.library.gyeongsonulbom.service.implement.InfoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/info")
public class InfoController {

    private final InfoService infoService;

    @GetMapping
    public ResponseEntity<Response<List<InfoListResponseDto>>> infoList() {
        List<InfoListResponseDto> infoList = infoService.infoList();
        return Response.ok(infoList);
    }

    @GetMapping("/detail-list")
    public ResponseEntity<Response<List<InfoDetailListResponseDto>>> infoDetailList() {
        List<InfoDetailListResponseDto> infoDetailList = infoService.infoDetailList();
        return Response.ok(infoDetailList);
    }

    @GetMapping("/{infoId}")
    public ResponseEntity<Response<InfoDetailResponseDto>> infoDetail(@PathVariable Long infoId) {
        InfoDetailResponseDto infoDetail = infoService.infoDetail(infoId);
        return Response.ok(infoDetail);
    }

}
