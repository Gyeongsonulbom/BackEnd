package com.library.gyeongsonulbom.service.implement;

import com.library.gyeongsonulbom.common.ResponseCode;
import com.library.gyeongsonulbom.dto.info.InfoDetailListResponseDto;
import com.library.gyeongsonulbom.dto.info.InfoDetailResponseDto;
import com.library.gyeongsonulbom.dto.info.InfoListResponseDto;
import com.library.gyeongsonulbom.entity.Info;
import com.library.gyeongsonulbom.exception.info.DataMissingCustomException;
import com.library.gyeongsonulbom.repository.InfoRepository;
import com.library.gyeongsonulbom.service.InfoServiceInterface;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class InfoService implements InfoServiceInterface {

    private final InfoRepository infoRepository;

    @Transactional(readOnly = true)
    @Override
    public List<InfoListResponseDto> infoList() {
        List<Info> info = infoRepository.findAll();

        return info.stream()
                .map(InfoListResponseDto::from)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<InfoDetailListResponseDto> infoDetailList() {
        List<Info> info = infoRepository.findAll();

        return info.stream()
                .map(InfoDetailListResponseDto::from)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public InfoDetailResponseDto infoDetail(Long id) {
        Info info = infoRepository.findById(id)
                .orElseThrow(() -> new DataMissingCustomException(ResponseCode.ND));


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M월 d일");
        String formattedDate = info.getCreatedAt().toLocalDate().format(formatter);

        return InfoDetailResponseDto.builder()
                .infoName(info.getInfoName())
                .infoContent(info.getInfoContent())
                .createdAt(formattedDate)
                .infoWriterName(info.getUserId().getUserName())
                .infoViews(info.getInfoViews())
                .build();
    }

}
