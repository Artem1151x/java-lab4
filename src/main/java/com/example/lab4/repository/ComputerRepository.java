package com.example.lab4.repository;

import com.example.lab4.entity.Computer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComputerRepository extends JpaRepository<Computer, Integer>
{
  List<Computer> findByComputerModelContainingIgnoreCase(String computerModel);
}
