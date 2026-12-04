package com.example.lab4.controller;

import com.example.lab4.entity.Computer;
import com.example.lab4.repository.ComputerRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class ApplicationController
{
  private final ComputerRepository computerRepository;
  
  public ApplicationController(ComputerRepository computerRepository)
  {
    this.computerRepository = computerRepository;
  }
  
  @GetMapping("/")
  public String mainPage(Model model)
  {
    List<Computer> computers = computerRepository.findAll();
    model.addAttribute("computers", computers);
    return "index";
  }
  
  @GetMapping("/search")
  public String Search(@RequestParam("keyword") String keyword, Model model)
  {
    List<Computer> computers = computerRepository.findByComputerModelContainingIgnoreCase(keyword);
    model.addAttribute("computers", computers);
    model.addAttribute("keyword", keyword);
    return "index";
  }
  
  @GetMapping("/computers/sort/{name}")
  public String sortByName(@PathVariable("name") String name, Model model)
  {
    List<Computer> computers = computerRepository.findAll(Sort.by(Sort.Direction.ASC, name));
    model.addAttribute("computers", computers);
    return "index";
  }
  
  @PostMapping("/computers")
  public String saveComputer(@ModelAttribute("computer") Computer computer)
  {
    computerRepository.save(computer);
    return "redirect:/";
  }
  
  @GetMapping("/computers/delete/{id}")
  public String deleteComputer(@PathVariable int id)
  {
    computerRepository.deleteById(id);
    return "redirect:/";
  }
  
  @GetMapping("/computers/update/{id}")
  public String showFormForUpdate(@PathVariable("id") int id, Model model)
  {
    Computer computer = computerRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid computer ID: " + id));
    model.addAttribute("computers", computerRepository.findAll());
    model.addAttribute("computer", computer);
    return "index";
  }
}
