package com.example.uremic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.uremic.entity.Knowledge;
import com.example.uremic.service.KnowledgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/knowledge")
public class KnowledgeController {
    @Autowired
    private KnowledgeService knowledgeService;

    // 新增健康知识
    @PostMapping("")
    public boolean add(@RequestBody Knowledge knowledge) {
        return knowledgeService.save(knowledge);
    }

    // 修改健康知识
    @PutMapping("")
    public boolean update(@RequestBody Knowledge knowledge) {
        return knowledgeService.updateById(knowledge);
    }

    // 删除健康知识
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return knowledgeService.removeById(id);
    }

    // 查询所有健康知识
    @GetMapping("/all")
    public List<Knowledge> listAll() {
        return knowledgeService.list(new QueryWrapper<Knowledge>().orderByDesc("create_time"));
    }

    // 查询单条健康知识
    @GetMapping("/{id}")
    public Knowledge getById(@PathVariable Long id) {
        return knowledgeService.getById(id);
    }
} 