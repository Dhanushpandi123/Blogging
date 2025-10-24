package com.blogging.service;

import com.blogging.dto.BloggingDTO;
import com.blogging.entity.BloggingEntity;
import com.blogging.repository.BloggingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BloggingService {

    private final BloggingRepository bloggingRepository;

    public BloggingDTO add(BloggingDTO bloggingDTO){
        BloggingEntity bloggingEntity = BloggingEntity.builder()
                .id(bloggingDTO.getId())
                .title(bloggingDTO.getTitle())
                .content(bloggingDTO.getContent())
                .tags(bloggingDTO.getTags())
                .category(bloggingDTO.getCategory())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        bloggingRepository.save(bloggingEntity);

        return BloggingDTO.builder()
                .id(bloggingEntity.getId())
                .title(bloggingEntity.getTitle())
                .content(bloggingEntity.getContent())
                .tags(bloggingEntity.getTags())
                .category(bloggingEntity.getCategory())
                .createdAt(bloggingEntity.getCreatedAt())
                .updatedAt(bloggingEntity.getUpdatedAt())
                .build();
    }

    public BloggingDTO update(String id , BloggingDTO bloggingDTO){
        BloggingEntity bloggingEntity = bloggingRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "id not found"));

        bloggingEntity.setTitle(bloggingDTO.getTitle());
        bloggingEntity.setContent(bloggingDTO.getContent());
        bloggingEntity.setTags(bloggingDTO.getTags());
        bloggingEntity.setCategory(bloggingDTO.getCategory());
        bloggingEntity.setUpdatedAt(bloggingDTO.getUpdatedAt());

        bloggingRepository.save(bloggingEntity);

        return BloggingDTO.builder()
                .id(bloggingEntity.getId())
                .title(bloggingEntity.getTitle())
                .content(bloggingEntity.getContent())
                .tags(bloggingEntity.getTags())
                .category(bloggingEntity.getCategory())
                .createdAt(bloggingEntity.getCreatedAt())
                .updatedAt(bloggingEntity.getUpdatedAt())
                .build();
    }

    public BloggingDTO getById(String id){
        BloggingEntity bloggingEntity = bloggingRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "id not found"));

        return BloggingDTO.builder()
                .id(bloggingEntity.getId())
                .title(bloggingEntity.getTitle())
                .content(bloggingEntity.getContent())
                .tags(bloggingEntity.getTags())
                .category(bloggingEntity.getCategory())
                .createdAt(bloggingEntity.getCreatedAt())
                .updatedAt(bloggingEntity.getUpdatedAt())
                .build();

    }

    public List<BloggingDTO> getAll(){
        List<BloggingEntity> entityList = bloggingRepository.findAll();
        List<BloggingDTO> dtoList = new ArrayList<>();
        for(BloggingEntity bloggingEntity : entityList){
            BloggingDTO bloggingDTO = BloggingDTO.builder()
                    .id(bloggingEntity.getId())
                    .title(bloggingEntity.getTitle())
                    .content(bloggingEntity.getContent())
                    .tags(bloggingEntity.getTags())
                    .createdAt(bloggingEntity.getCreatedAt())
                    .updatedAt(bloggingEntity.getUpdatedAt())
                    .build();
            dtoList.add(bloggingDTO);

        }
        return dtoList;
    }

    public String delete (String id){
        BloggingEntity bloggingEntity = bloggingRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "id not found"));
        bloggingRepository.delete(bloggingEntity);
        return "Delete Successfully";
    }

    public List<BloggingDTO> search(String term){
        List<BloggingEntity>  bloggingEntities = bloggingRepository.findByTitleContainingIgnoreCaseOrContentContainingIgnoreCaseOrCategoryContainingIgnoreCase(term,term,term);

        List<BloggingDTO> dtoList = new ArrayList<>();
        for(BloggingEntity bloggingEntity : bloggingEntities){
            BloggingDTO bloggingDTO = BloggingDTO.builder()
                    .id(bloggingEntity.getId())
                    .title(bloggingEntity.getTitle())
                    .content(bloggingEntity.getContent())
                    .tags(bloggingEntity.getTags())
                    .createdAt(bloggingEntity.getCreatedAt())
                    .updatedAt(bloggingEntity.getUpdatedAt())
                    .build();
            dtoList.add(bloggingDTO);

        }
        return dtoList;
    }
}

