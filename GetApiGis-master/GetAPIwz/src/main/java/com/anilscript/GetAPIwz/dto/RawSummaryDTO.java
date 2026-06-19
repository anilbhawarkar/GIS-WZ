package com.anilscript.GetAPIwz.dto;


public record RawSummaryDTO(
  String circleName,
  String divisionName,
  String dcName,
  String structureType,
  String structureCode,
  Long totalCount
) {}
