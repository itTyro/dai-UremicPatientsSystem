package com.example.uremic.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.uremic.entity.Message;
import com.example.uremic.mapper.MessageMapper;
import com.example.uremic.service.MessageService;
import org.springframework.stereotype.Service;

@Service
public class MessageServiceImpl extends ServiceImpl<MessageMapper, Message> implements MessageService {}
