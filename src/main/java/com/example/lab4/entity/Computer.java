package com.example.lab4.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Computer")
public class Computer
{
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;
  
  @Column(name = "computer_model")
  private String computerModel;
  
  @Column(name = "cpu_model")
  private String cpuModel;
  
  @Column(name = "gpu_model")
  private String gpuModel;
  
  @Column(name = "memory_capacity")
  private int memoryCapacity;
  
  @Column(name = "psu_rating")
  private int psuRating;
  
  @Column(name = "price")
  private int price;
  
  public Computer() { }
  
  public Computer(Integer id, String cpuModel, String gpuModel, int memoryCapacity, int psuRating, int price)
  {
    this.id = id;
    this.cpuModel = cpuModel;
    this.gpuModel = gpuModel;
    this.memoryCapacity = memoryCapacity;
    this.psuRating = psuRating;
    this.price = price;
  }
  
  public Integer getId()
  {
    return id;
  }
  
  public void setId(Integer id)
  {
    this.id = id;
  }
  
  public String getComputerModel()
  {
    return computerModel;
  }
  
  public void setComputerModel(String computerModel)
  {
    this.computerModel = computerModel;
  }
  
  public String getCpuModel()
  {
    return cpuModel;
  }
  
  public void setCpuModel(String cpuModel)
  {
    this.cpuModel = cpuModel;
  }
  
  public String getGpuModel()
  {
    return gpuModel;
  }
  
  public void setGpuModel(String gpuModel)
  {
    this.gpuModel = gpuModel;
  }
  
  public int getMemoryCapacity()
  {
    return memoryCapacity;
  }
  
  public void setMemoryCapacity(int memoryCapacity)
  {
    this.memoryCapacity = memoryCapacity;
  }
  
  public int getPsuRating()
  {
    return psuRating;
  }
  
  public void setPsuRating(int psuRating)
  {
    this.psuRating = psuRating;
  }
  
  public int getPrice()
  {
    return price;
  }
  
  public void setPrice(int price)
  {
    this.price = price;
  }
}
