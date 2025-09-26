package com.msnake.cbd.service.entity;

import com.msnake.cbd.dao.model.entity.CbSurveyResultEntity;
import com.msnake.cbd.dao.repository.CbSurveyResultR2dbcRepository;
import com.msnake.cbd.mapper.entity.CbSurveyResultEntityMapper;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CbSurveyResultService extends BaseEntityService<CbSurveyResultEntity, UUID> {

    public CbSurveyResultService(CbSurveyResultR2dbcRepository repository, CbSurveyResultEntityMapper entityMapper) {
        super(repository, entityMapper);
    }
}
