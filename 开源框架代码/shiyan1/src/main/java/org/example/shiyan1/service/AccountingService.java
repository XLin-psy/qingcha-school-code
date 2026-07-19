package org.example.shiyan1.service;


import org.example.shiyan1.entity.AccountCategory;
import org.example.shiyan1.entity.AccountRecord;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

public interface AccountingService {
    // 账目分类操作
    void addCategory(AccountCategory category);
    void updateCategory(AccountCategory category);
    void deleteCategory(int categoryId);
    AccountCategory getCategoryById(int categoryId);
    List<AccountCategory> getAllCategories();

    // 记账记录操作
    void addRecord(AccountRecord record);
    void updateRecord(AccountRecord record);
    void deleteRecord(int recordId);
    AccountRecord getRecordById(int recordId);
    List<AccountRecord> getAllRecords();
}