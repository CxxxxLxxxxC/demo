package com.carrental.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.carrental.entity.Store;
import com.carrental.mapper.StoreMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StoreService {

    private final StoreMapper storeMapper;

    public List<Store> list() {
        return storeMapper.selectList(new LambdaQueryWrapper<Store>().orderByAsc(Store::getId));
    }

    public Store getById(Long id) {
        return storeMapper.selectById(id);
    }

    public void save(Store store) {
        storeMapper.insert(store);
    }

    public void update(Store store) {
        storeMapper.updateById(store);
    }

    public void delete(Long id) {
        storeMapper.deleteById(id);
    }
}
