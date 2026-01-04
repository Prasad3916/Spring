//package com.example.image.repository;
//
//import com.example.image.model.Image;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//@Repository
//public interface ImageRepo  extends JpaRepository<Image, Integer>{
//
//}


package com.example.image.repository;

import com.example.image.model.Image;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageRepository extends JpaRepository<Image, Integer> {
}
