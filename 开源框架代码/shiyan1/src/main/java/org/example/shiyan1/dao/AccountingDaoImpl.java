package org.example.shiyan1.dao;


import org.example.shiyan1.entity.AccountCategory;
import org.example.shiyan1.entity.AccountRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AccountingDaoImpl implements AccountingDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // 账目分类操作
    @Override
    public void addCategory(AccountCategory category) {
        String sql = "INSERT INTO account_category (name) VALUES (?)";
        jdbcTemplate.update(sql, category.getName());
    }

    @Override
    public void updateCategory(AccountCategory category) {
        String sql = "UPDATE account_category SET name = ? WHERE id = ?";
        jdbcTemplate.update(sql, category.getName(), category.getId());
    }

    @Override
    public void deleteCategory(int categoryId) {
        String sql = "DELETE FROM account_category WHERE id = ?";
        jdbcTemplate.update(sql, categoryId);
    }

    @Override
    public AccountCategory getCategoryById(int categoryId) {
        String sql = "SELECT * FROM account_category WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(AccountCategory.class), categoryId);
    }

    @Override
    public List<AccountCategory> getAllCategories() {
        String sql = "SELECT * FROM account_category";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(AccountCategory.class));
    }

    // 记账记录操作
    @Override
    public void addRecord(AccountRecord record) {
        String sql = "INSERT INTO account_record (description, amount, date, category_id) VALUES (?,?,?,?)";
        jdbcTemplate.update(sql, record.getDescription(), record.getAmount(), record.getDate(), record.getCategoryId());
    }

    @Override
    public void updateRecord(AccountRecord record) {
        String sql = "UPDATE account_record SET description = ?, amount = ?, date = ?, category_id = ? WHERE id = ?";
        jdbcTemplate.update(sql, record.getDescription(), record.getAmount(), record.getDate(), record.getCategoryId(), record.getId());
    }

    @Override
    public void deleteRecord(int recordId) {
        String sql = "DELETE FROM account_record WHERE id = ?";
        jdbcTemplate.update(sql, recordId);
    }

    @Override
    public AccountRecord getRecordById(int recordId) {
        String sql = "SELECT * FROM account_record WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(AccountRecord.class), recordId);
    }

    @Override
    public List<AccountRecord> getAllRecords() {
        String sql = "SELECT * FROM account_record";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(AccountRecord.class));
    }
}