package com.example.uremic.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.uremic.entity.Knowledge;
import com.example.uremic.mapper.KnowledgeMapper;
import com.example.uremic.service.KnowledgeService;
import org.springframework.stereotype.Service;

@Service
public class KnowledgeServiceImpl extends ServiceImpl<KnowledgeMapper, Knowledge> implements KnowledgeService {} 