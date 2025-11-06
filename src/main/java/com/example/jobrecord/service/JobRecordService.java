package com.example.jobrecord.service;

import com.example.jobrecord.entity.JobRecord;
import java.util.List;

/**
 * 岗位记录服务接口
 * 定义岗位记录相关的业务逻辑方法
 * @author 陈俊霖
 */
public interface JobRecordService {
    
    /**
     * 保存岗位记录
     * @param jobRecord 岗位记录对象
     * @return 保存后的岗位记录对象
     */
    JobRecord saveJobRecord(JobRecord jobRecord);
    
    /**
     * 根据ID获取岗位记录
     * @param id 岗位记录ID
     * @return 岗位记录对象，如果不存在则返回null
     */
    JobRecord getJobRecordById(Long id);
    
    /**
     * 获取所有岗位记录
     * @return 岗位记录列表
     */
    List<JobRecord> getAllJobRecords();
    
    /**
     * 根据ID删除岗位记录
     * @param id 岗位记录ID
     */
    void deleteJobRecord(Long id);
    
    /**
     * 根据企业名称模糊查询岗位记录
     * @param companyName 企业名称
     * @return 符合条件的岗位记录列表
     */
    List<JobRecord> searchByCompanyName(String companyName);
    
    /**
     * 根据岗位名称模糊查询岗位记录
     * @param jobName 岗位名称
     * @return 符合条件的岗位记录列表
     */
    List<JobRecord> searchByJobName(String jobName);
    
    /**
     * 根据企业名称和岗位名称模糊查询岗位记录
     * @param companyName 企业名称
     * @param jobName 岗位名称
     * @return 符合条件的岗位记录列表
     */
    List<JobRecord> searchByCompanyAndJob(String companyName, String jobName);
}