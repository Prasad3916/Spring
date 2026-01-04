package com.image.mysql.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.image.mysql.model.Image;

public interface ImageRepo extends JpaRepository<Image, Integer>{

}
