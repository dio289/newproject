package com.manufacture.ops.modules.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.manufacture.ops.modules.system.entity.SysOperationLog;
import com.manufacture.ops.modules.system.mapper.SysOperationLogMapper;
import com.manufacture.ops.modules.system.service.SysOperationLogService;
import org.springframework.stereotype.Service;

@Service
public class SysOperationLogServiceImpl extends ServiceImpl<SysOperationLogMapper, SysOperationLog> implements SysOperationLogService {
}
