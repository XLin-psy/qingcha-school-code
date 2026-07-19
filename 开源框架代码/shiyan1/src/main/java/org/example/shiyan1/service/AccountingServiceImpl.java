package org.example.shiyan1.service;


import org.example.shiyan1.dao.AccountingDao;
import org.example.shiyan1.entity.AccountCategory;
import org.example.shiyan1.entity.AccountRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AccountingServiceImpl implements AccountingService {

    @Autowired
    private AccountingDao accountingDao;

    // 账目分类操作
    @Override
    @Transactional
    public void addCategory(AccountCategory category) {
        accountingDao.addCategory(category);
    }

    @Override
    @Transactional
    public void updateCategory(AccountCategory category) {
        accountingDao.updateCategory(category);
    }

    @Override
    @Transactional
    public void deleteCategory(int categoryId) {
        accountingDao.deleteCategory(categoryId);
    }

    @Override
    public AccountCategory getCategoryById(int categoryId) {
        return accountingDao.getCategoryById(categoryId);
    }

    @Override
    public List<AccountCategory> getAllCategories() {
        return accountingDao.getAllCategories();
    }

    // 记账记录操作
    @Override
    @Transactional
    public void addRecord(AccountRecord record) {
        accountingDao.addRecord(record);
    }

    @Override
    @Transactional
    public void updateRecord(AccountRecord record) {
        accountingDao.updateRecord(record);
    }

    @Override
    @Transactional
    public void deleteRecord(int recordId) {
        accountingDao.deleteRecord(recordId);
    }

    @Override
    public AccountRecord getRecordById(int recordId) {
        return accountingDao.getRecordById(recordId);
    }

    @Override
    public List<AccountRecord> getAllRecords() {
        return accountingDao.getAllRecords();
    }
}