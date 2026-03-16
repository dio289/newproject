package com.manufacture.ops.modules.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.manufacture.ops.modules.system.entity.SysDept;
import com.manufacture.ops.modules.system.mapper.SysDeptMapper;
import com.manufacture.ops.modules.system.service.SysDeptService;
import org.springframework.stereotype.Service;

@Service
public class SysDeptServiceImpl extends ServiceImpl<SysDeptMapper, SysDept> implements SysDeptService {
}
