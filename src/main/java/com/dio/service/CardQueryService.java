package com.dio.service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;

import com.dio.persistence.dao.CardDAO;
import com.dio.persistence.dto.CardDetailsDTO;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class CardQueryService {
  private Connection connection;

  public Optional<CardDetailsDTO> findById(final Long id) throws SQLException {
    var dao = new CardDAO(connection);
    return dao.findById(id);
  }
}