package com.example.point_service.mapper;

import com.example.point_service.model.dto.PointsTransactionDTO;
import com.example.point_service.model.entity.PointsTransaction;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PointsMapper {

    PointsTransactionDTO toDto(PointsTransaction transaction);

    List<PointsTransactionDTO> toDtoList(List<PointsTransaction> transactions);
}
