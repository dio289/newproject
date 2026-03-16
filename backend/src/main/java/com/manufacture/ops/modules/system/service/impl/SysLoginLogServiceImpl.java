package com.manufacture.ops.modules.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.manufacture.ops.modules.system.entity.SysLoginLog;
import com.manufacture.ops.modules.system.mapper.SysLoginLogMapper;
import com.manufacture.ops.modules.system.service.SysLoginLogService;
import org.springframework.stereotype.Service;

@Service
public class SysLoginLogServiceImpl extends ServiceImpl<SysLoginLogMapper, SysLoginLog> implements SysLoginLogService {
}
