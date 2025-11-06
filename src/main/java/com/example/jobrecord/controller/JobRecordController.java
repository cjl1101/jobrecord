package com.example.jobrecord.controller;

import com.example.jobrecord.entity.JobRecord;
import com.example.jobrecord.service.JobRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 岗位记录控制器
 * 处理岗位记录相关的HTTP请求
 * @author 陈俊霖
 */
@Controller
@RequestMapping("/job")
public class JobRecordController {
    
    private final JobRecordService jobRecordService;
    
    @Autowired
    public JobRecordController(JobRecordService jobRecordService) {
        this.jobRecordService = jobRecordService;
    }
    
    /**
     * 跳转到岗位列表页面
     */
    @GetMapping("/list")
    public String listJobs(Model model) {
        model.addAttribute("jobs", jobRecordService.getAllJobRecords());
        model.addAttribute("author", "陈俊霖");
        return "job/list";
    }
    
    /**
     * 跳转到添加岗位页面
     */
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("job", new JobRecord());
        model.addAttribute("author", "陈俊霖");
        return "job/add";
    }
    
    /**
     * 添加岗位记录
     */
    @PostMapping("/add")
    public String addJob(@ModelAttribute JobRecord jobRecord) {
        jobRecordService.saveJobRecord(jobRecord);
        return "redirect:/job/list";
    }
    
    /**
     * 跳转到编辑岗位页面
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        JobRecord jobRecord = jobRecordService.getJobRecordById(id);
        if (jobRecord == null) {
            return "redirect:/job/list";
        }
        model.addAttribute("job", jobRecord);
        model.addAttribute("author", "陈俊霖");
        return "job/edit";
    }
    
    /**
     * 更新岗位记录
     */
    @PostMapping("/update")
    public String updateJob(@ModelAttribute JobRecord jobRecord) {
        jobRecordService.saveJobRecord(jobRecord);
        return "redirect:/job/list";
    }
    
    /**
     * 删除岗位记录
     */
    @GetMapping("/delete/{id}")
    public String deleteJob(@PathVariable Long id) {
        jobRecordService.deleteJobRecord(id);
        return "redirect:/job/list";
    }
    
    /**
     * 搜索岗位记录
     */
    @GetMapping("/search")
    public String searchJobs(@RequestParam(required = false) String companyName, 
                            @RequestParam(required = false) String jobName, 
                            Model model) {
        if ((companyName != null && !companyName.isEmpty()) && (jobName != null && !jobName.isEmpty())) {
            model.addAttribute("jobs", jobRecordService.searchByCompanyAndJob(companyName, jobName));
        } else if (companyName != null && !companyName.isEmpty()) {
            model.addAttribute("jobs", jobRecordService.searchByCompanyName(companyName));
        } else if (jobName != null && !jobName.isEmpty()) {
            model.addAttribute("jobs", jobRecordService.searchByJobName(jobName));
        } else {
            model.addAttribute("jobs", jobRecordService.getAllJobRecords());
        }
        model.addAttribute("companyName", companyName);
        model.addAttribute("jobName", jobName);
        model.addAttribute("author", "陈俊霖");
        return "job/list";
    }
}