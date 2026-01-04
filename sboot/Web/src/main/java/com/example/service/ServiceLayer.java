package com.example.service;

import java.util.List;

import com.example.model.Electronics;
public interface ServiceLayer {

    public List<Electronics> getElectronics();
    public Electronics addElectronic(Electronics e);
    public Electronics getElectronicById(long id);
    public Electronics updateElectronic(Electronics e);
    public String deleteElectronicById(long id);
    
}
