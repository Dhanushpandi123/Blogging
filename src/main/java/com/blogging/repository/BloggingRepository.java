package com.blogging.repository;

import com.blogging.entity.BloggingEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface BloggingRepository extends MongoRepository<BloggingEntity , String> {


    List<BloggingEntity> findByTitleContainingIgnoreCaseOrContentContainingIgnoreCaseOrCategoryContainingIgnoreCase(String title, String Content , String Category);
}
