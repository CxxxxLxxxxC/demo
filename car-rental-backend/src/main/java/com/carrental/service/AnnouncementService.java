package com.carrental.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.carrental.entity.Announcement;
import com.carrental.mapper.AnnouncementMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnnouncementService {

    private final AnnouncementMapper announcementMapper;

    public List<Announcement> listVisible() {
        return announcementMapper.selectList(
                new LambdaQueryWrapper<Announcement>()
                        .eq(Announcement::getStatus, 1)
                        .orderByDesc(Announcement::getCreateTime)
        );
    }

    public Page<Announcement> adminPage(Long current, Long size) {
        return announcementMapper.selectPage(new Page<>(current, size),
                new LambdaQueryWrapper<Announcement>().orderByDesc(Announcement::getCreateTime));
    }

    public Announcement getById(Long id) {
        return announcementMapper.selectById(id);
    }

    public void save(Announcement announcement) {
        announcementMapper.insert(announcement);
    }

    public void update(Announcement announcement) {
        announcementMapper.updateById(announcement);
    }

    public void delete(Long id) {
        announcementMapper.deleteById(id);
    }
}
