package com.example.jobrecord.repository;

import com.example.jobrecord.entity.JobRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 岗位记录数据访问层
 * 提供对job_record表的CRUD操作
 * @author 陈俊霖
 */
@Repository
public interface JobRecordRepository extends JpaRepository<JobRecord, Long> {
    
    /**
     * 根据企业名称模糊查询
     * @param companyName 企业名称
     * @return 符合条件的岗位记录列表
     */
    List<JobRecord> findByCompanyNameContaining(String companyName);
    
    /**
     * 根据岗位名称模糊查询
     * @param jobName 岗位名称
     * @return 符合条件的岗位记录列表
     */
    List<JobRecord> findByJobNameContaining(String jobName);
    
    /**
     * 根据企业名称和岗位名称模糊查询
     * @param companyName 企业名称
     * @param jobName 岗位名称
     * @return 符合条件的岗位记录列表
     */
    List<JobRecord> findByCompanyNameContainingAndJobNameContaining(String companyName, String jobName);
}