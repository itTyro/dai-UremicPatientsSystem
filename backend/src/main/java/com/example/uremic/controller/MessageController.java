package com.example.uremic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.uremic.entity.Message;
import com.example.uremic.entity.User;
import com.example.uremic.dto.MessageDTO;
import com.example.uremic.dto.WarningDTO;
import com.example.uremic.service.MessageService;
import com.example.uremic.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/message")
public class MessageController {
    @Autowired
    private MessageService messageService;
    
    @Autowired
    private UserService userService;

    // 新增消息
    @PostMapping("")
    public boolean add(@RequestBody Message message) {
        return messageService.save(message);
    }

    // 删除消息
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return messageService.removeById(id);
    }

    // 查询某用户的所有消息
    @GetMapping("/user/{userId}")
    public List<Message> listByUser(@PathVariable Long userId) {
        return messageService.list(new QueryWrapper<Message>().eq("user_id", userId).orderByDesc("create_time"));
    }

    // 查询未读消息
    @GetMapping("/user/{userId}/unread")
    public List<Message> listUnread(@PathVariable Long userId) {
        return messageService.list(new QueryWrapper<Message>().eq("user_id", userId).eq("read_flag", 0));
    }

    // 标记消息为已读
    @PutMapping("/read/{id}")
    public boolean markRead(@PathVariable Long id) {
        Message msg = messageService.getById(id);
        if (msg != null) {
            msg.setReadFlag(1);
            return messageService.updateById(msg);
        }
        return false;
    }

    // 管理端：查询所有消息
    @GetMapping("/all")
    public List<MessageDTO> listAll() {
        List<Message> messages = messageService.list();
        List<User> users = userService.list();
        Map<Long, String> userMap = users.stream()
            .collect(Collectors.toMap(User::getId, User::getName));
            
        return messages.stream().map(msg -> {
            MessageDTO dto = new MessageDTO();
            dto.setId(msg.getId());
            dto.setUserId(msg.getUserId());
            dto.setType(msg.getType());
            dto.setContent(msg.getContent());
            dto.setCreateTime(msg.getCreateTime());
            dto.setReadFlag(msg.getReadFlag());
            dto.setUserName(userMap.get(msg.getUserId()));
            return dto;
        }).collect(Collectors.toList());
    }

    // 管理端：查询所有预警消息
    @GetMapping("/warnings")
    public List<WarningDTO> listWarnings() {
        List<Message> messages = messageService.list(new QueryWrapper<Message>().eq("type", 1));
        List<User> users = userService.list();
        Map<Long, String> userMap = users.stream()
            .collect(Collectors.toMap(User::getId, User::getName));
            
        return messages.stream().map(msg -> {
            WarningDTO dto = new WarningDTO();
            dto.setId(msg.getId());
            dto.setUserId(msg.getUserId());
            dto.setType(msg.getType());
            dto.setContent(msg.getContent());
            dto.setCreateTime(msg.getCreateTime());
            dto.setReadFlag(msg.getReadFlag());
            dto.setUserName(userMap.get(msg.getUserId()));
            
            // 解析预警内容，提取预警类型和值
            String content = msg.getContent();
            if (content != null && content.contains("：")) {
                String[] parts = content.split("：");
                if (parts.length >= 2) {
                    dto.setWarningType(parts[0]);
                    try {
                        dto.setValue(Double.parseDouble(parts[1].replaceAll("[^0-9.]", "")));
                    } catch (NumberFormatException e) {
                        dto.setValue(null);
                    }
                }
            }
            
            return dto;
        }).collect(Collectors.toList());
    }
} 