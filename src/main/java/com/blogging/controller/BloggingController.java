package com.blogging.controller;


import com.blogging.dto.BloggingDTO;
import com.blogging.service.BloggingService;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blogging")
@RequiredArgsConstructor
public class BloggingController {

    private  final BloggingService bloggingService;

    @PostMapping("/add")
    public BloggingDTO add(@RequestBody BloggingDTO bloggingDTO){
        return bloggingService.add(bloggingDTO);
    }

    @PutMapping("/update/{id}")
    public BloggingDTO update(@PathVariable String id , @RequestBody BloggingDTO bloggingDTO){
        return bloggingService.update(id,bloggingDTO);
    }

    @GetMapping("/get/{id}")
    public BloggingDTO getById(@PathVariable String id){
        return bloggingService.getById(id);
    }

    @DeleteMapping("/delete/{id}")
    public String delete (@PathVariable String id){
        return  bloggingService.delete(id);
    }

    @GetMapping("/getAll")
    public List<BloggingDTO> getAll(){
        return bloggingService.getAll();
    }

    @GetMapping("/search/{term}")
    public List<BloggingDTO> search (@RequestParam String term){
        return bloggingService.search(term);
    }

}
