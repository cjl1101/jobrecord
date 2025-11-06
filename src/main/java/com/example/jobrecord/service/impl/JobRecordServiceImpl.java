package com.example.jobrecord.service.impl;

import com.example.jobrecord.entity.JobRecord;
import com.example.jobrecord.repository.JobRecordRepository;
import com.example.jobrecord.service.JobRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 岗位记录服务实现类
 * 实现岗位记录相关的业务逻辑
 * @author 陈俊霖
 */
@Service
public class JobRecordServiceImpl implements JobRecordService {
    
    private final JobRecordRepository jobRecordRepository;
    
    @Autowired
    public JobRecordServiceImpl(JobRecordRepository jobRecordRepository) {
        this.jobRecordRepository = jobRecordRepository;
    }
    
    @Override
    public JobRecord saveJobRecord(JobRecord jobRecord) {
        return jobRecordRepository.save(jobRecord);
    }
    
    @Override
    public JobRecord getJobRecordById(Long id) {
        return jobRecordRepository.findById(id).orElse(null);
    }
    
    @Override
    public List<JobRecord> getAllJobRecords() {
        return jobRecordRepository.findAll();
    }
    
    @Override
    public void deleteJobRecord(Long id) {
        jobRecordRepository.deleteById(id);
    }
    
    @Override
    public List<JobRecord> searchByCompanyName(String companyName) {
        return jobRecordRepository.findByCompanyNameContaining(companyName);
    }
    
    @Override
    public List<JobRecord> searchByJobName(String jobName) {
        return jobRecordRepository.findByJobNameContaining(jobName);
    }
    
    @Override
    public List<JobRecord> searchByCompanyAndJob(String companyName, String jobName) {
        return jobRecordRepository.findByCompanyNameContainingAndJobNameContaining(companyName, jobName);
    }
}