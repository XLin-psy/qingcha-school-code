package com.entity;

import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName Chengzhang
 * @Description mybatis持久层数据操作成长记录表搜索条件及排序封装扩展类
 */
public class ChengzhangExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public ChengzhangExample() {
        oredCriteria = new ArrayList<Criteria>();
    }

    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isDistinct() {
        return distinct;
    }

    public List<Criteria> getOredCriteria() {
        return oredCriteria;
    }

    public void or(Criteria criteria) {
        oredCriteria.add(criteria);
    }

    public Criteria or() {
        Criteria criteria = createCriteriaInternal();
        oredCriteria.add(criteria);
        return criteria;
    }

    public Criteria createCriteria() {
        Criteria criteria = createCriteriaInternal();
        if (oredCriteria.size() == 0) {
            oredCriteria.add(criteria);
        }
        return criteria;
    }

    protected Criteria createCriteriaInternal() {
        Criteria criteria = new Criteria();
        return criteria;
    }

    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
    }

    protected abstract static class GeneratedCriteria {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            super();
            criteria = new ArrayList<Criterion>();
        }

        public boolean isValid() {
            return criteria.size() > 0;
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("Value for condition cannot be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value));
        }

        protected void addCriterion(String condition, Object value1, Object value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value1, value2));
        }

        public Criteria andIdIsNull() {
            addCriterion("id is null");
            return (Criteria) this;
        }

        public Criteria andIdIsNotNull() {
            addCriterion("id is not null");
            return (Criteria) this;
        }

        public Criteria andIdEqualTo(Integer value) {
            addCriterion("id =", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotEqualTo(Integer value) {
            addCriterion("id <>", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThan(Integer value) {
            addCriterion("id >", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("id >=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThan(Integer value) {
            addCriterion("id <", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThanOrEqualTo(Integer value) {
            addCriterion("id <=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdIn(List<Integer> values) {
            addCriterion("id in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotIn(List<Integer> values) {
            addCriterion("id not in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdBetween(Integer value1, Integer value2) {
            addCriterion("id between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotBetween(Integer value1, Integer value2) {
            addCriterion("id not between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andYingeridIsNull() {
            addCriterion("yingerid is null");
            return (Criteria) this;
        }

        public Criteria andYingeridIsNotNull() {
            addCriterion("yingerid is not null");
            return (Criteria) this;
        }

        public Criteria andYingeridEqualTo(Integer value) {
            addCriterion("yingerid =", value, "yingerid");
            return (Criteria) this;
        }

        public Criteria andYingeridNotEqualTo(Integer value) {
            addCriterion("yingerid <>", value, "yingerid");
            return (Criteria) this;
        }

        public Criteria andYingeridGreaterThan(Integer value) {
            addCriterion("yingerid >", value, "yingerid");
            return (Criteria) this;
        }

        public Criteria andYingeridGreaterThanOrEqualTo(Integer value) {
            addCriterion("yingerid >=", value, "yingerid");
            return (Criteria) this;
        }

        public Criteria andYingeridLessThan(Integer value) {
            addCriterion("yingerid <", value, "yingerid");
            return (Criteria) this;
        }

        public Criteria andYingeridLessThanOrEqualTo(Integer value) {
            addCriterion("yingerid <=", value, "yingerid");
            return (Criteria) this;
        }

        public Criteria andYingeridLike(Integer value) {
            addCriterion("yingerid like", value, "yingerid");
            return (Criteria) this;
        }

        public Criteria andYingeridNotLike(Integer value) {
            addCriterion("yingerid not like", value, "yingerid");
            return (Criteria) this;
        }

        public Criteria andYingeridIn(List<Integer> values) {
            addCriterion("yingerid in", values, "yingerid");
            return (Criteria) this;
        }

        public Criteria andYingeridNotIn(List<Integer> values) {
            addCriterion("yingerid not in", values, "yingerid");
            return (Criteria) this;
        }

        public Criteria andYingeridBetween(Integer value1, Integer value2) {
            addCriterion("yingerid between", value1, value2, "yingerid");
            return (Criteria) this;
        }

        public Criteria andYingeridNotBetween(Integer value1, Integer value2) {
            addCriterion("yingerid not between", value1, value2, "yingerid");
            return (Criteria) this;
        }
        public Criteria andShengaoIsNull() {
            addCriterion("shengao is null");
            return (Criteria) this;
        }

        public Criteria andShengaoIsNotNull() {
            addCriterion("shengao is not null");
            return (Criteria) this;
        }

        public Criteria andShengaoEqualTo(String value) {
            addCriterion("shengao =", value, "shengao");
            return (Criteria) this;
        }

        public Criteria andShengaoNotEqualTo(String value) {
            addCriterion("shengao <>", value, "shengao");
            return (Criteria) this;
        }

        public Criteria andShengaoGreaterThan(String value) {
            addCriterion("shengao >", value, "shengao");
            return (Criteria) this;
        }

        public Criteria andShengaoGreaterThanOrEqualTo(String value) {
            addCriterion("shengao >=", value, "shengao");
            return (Criteria) this;
        }

        public Criteria andShengaoLessThan(String value) {
            addCriterion("shengao <", value, "shengao");
            return (Criteria) this;
        }

        public Criteria andShengaoLessThanOrEqualTo(String value) {
            addCriterion("shengao <=", value, "shengao");
            return (Criteria) this;
        }

        public Criteria andShengaoLike(String value) {
            addCriterion("shengao like", value, "shengao");
            return (Criteria) this;
        }

        public Criteria andShengaoNotLike(String value) {
            addCriterion("shengao not like", value, "shengao");
            return (Criteria) this;
        }

        public Criteria andShengaoIn(List<String> values) {
            addCriterion("shengao in", values, "shengao");
            return (Criteria) this;
        }

        public Criteria andShengaoNotIn(List<String> values) {
            addCriterion("shengao not in", values, "shengao");
            return (Criteria) this;
        }

        public Criteria andShengaoBetween(String value1, String value2) {
            addCriterion("shengao between", value1, value2, "shengao");
            return (Criteria) this;
        }

        public Criteria andShengaoNotBetween(String value1, String value2) {
            addCriterion("shengao not between", value1, value2, "shengao");
            return (Criteria) this;
        }
        public Criteria andTizhongIsNull() {
            addCriterion("tizhong is null");
            return (Criteria) this;
        }

        public Criteria andTizhongIsNotNull() {
            addCriterion("tizhong is not null");
            return (Criteria) this;
        }

        public Criteria andTizhongEqualTo(String value) {
            addCriterion("tizhong =", value, "tizhong");
            return (Criteria) this;
        }

        public Criteria andTizhongNotEqualTo(String value) {
            addCriterion("tizhong <>", value, "tizhong");
            return (Criteria) this;
        }

        public Criteria andTizhongGreaterThan(String value) {
            addCriterion("tizhong >", value, "tizhong");
            return (Criteria) this;
        }

        public Criteria andTizhongGreaterThanOrEqualTo(String value) {
            addCriterion("tizhong >=", value, "tizhong");
            return (Criteria) this;
        }

        public Criteria andTizhongLessThan(String value) {
            addCriterion("tizhong <", value, "tizhong");
            return (Criteria) this;
        }

        public Criteria andTizhongLessThanOrEqualTo(String value) {
            addCriterion("tizhong <=", value, "tizhong");
            return (Criteria) this;
        }

        public Criteria andTizhongLike(String value) {
            addCriterion("tizhong like", value, "tizhong");
            return (Criteria) this;
        }

        public Criteria andTizhongNotLike(String value) {
            addCriterion("tizhong not like", value, "tizhong");
            return (Criteria) this;
        }

        public Criteria andTizhongIn(List<String> values) {
            addCriterion("tizhong in", values, "tizhong");
            return (Criteria) this;
        }

        public Criteria andTizhongNotIn(List<String> values) {
            addCriterion("tizhong not in", values, "tizhong");
            return (Criteria) this;
        }

        public Criteria andTizhongBetween(String value1, String value2) {
            addCriterion("tizhong between", value1, value2, "tizhong");
            return (Criteria) this;
        }

        public Criteria andTizhongNotBetween(String value1, String value2) {
            addCriterion("tizhong not between", value1, value2, "tizhong");
            return (Criteria) this;
        }
        public Criteria andNeirongIsNull() {
            addCriterion("neirong is null");
            return (Criteria) this;
        }

        public Criteria andNeirongIsNotNull() {
            addCriterion("neirong is not null");
            return (Criteria) this;
        }

        public Criteria andNeirongEqualTo(String value) {
            addCriterion("neirong =", value, "neirong");
            return (Criteria) this;
        }

        public Criteria andNeirongNotEqualTo(String value) {
            addCriterion("neirong <>", value, "neirong");
            return (Criteria) this;
        }

        public Criteria andNeirongGreaterThan(String value) {
            addCriterion("neirong >", value, "neirong");
            return (Criteria) this;
        }

        public Criteria andNeirongGreaterThanOrEqualTo(String value) {
            addCriterion("neirong >=", value, "neirong");
            return (Criteria) this;
        }

        public Criteria andNeirongLessThan(String value) {
            addCriterion("neirong <", value, "neirong");
            return (Criteria) this;
        }

        public Criteria andNeirongLessThanOrEqualTo(String value) {
            addCriterion("neirong <=", value, "neirong");
            return (Criteria) this;
        }

        public Criteria andNeirongLike(String value) {
            addCriterion("neirong like", value, "neirong");
            return (Criteria) this;
        }

        public Criteria andNeirongNotLike(String value) {
            addCriterion("neirong not like", value, "neirong");
            return (Criteria) this;
        }

        public Criteria andNeirongIn(List<String> values) {
            addCriterion("neirong in", values, "neirong");
            return (Criteria) this;
        }

        public Criteria andNeirongNotIn(List<String> values) {
            addCriterion("neirong not in", values, "neirong");
            return (Criteria) this;
        }

        public Criteria andNeirongBetween(String value1, String value2) {
            addCriterion("neirong between", value1, value2, "neirong");
            return (Criteria) this;
        }

        public Criteria andNeirongNotBetween(String value1, String value2) {
            addCriterion("neirong not between", value1, value2, "neirong");
            return (Criteria) this;
        }
        public Criteria andRiqiIsNull() {
            addCriterion("riqi is null");
            return (Criteria) this;
        }

        public Criteria andRiqiIsNotNull() {
            addCriterion("riqi is not null");
            return (Criteria) this;
        }

        public Criteria andRiqiEqualTo(String value) {
            addCriterion("riqi =", value, "riqi");
            return (Criteria) this;
        }

        public Criteria andRiqiNotEqualTo(String value) {
            addCriterion("riqi <>", value, "riqi");
            return (Criteria) this;
        }

        public Criteria andRiqiGreaterThan(String value) {
            addCriterion("riqi >", value, "riqi");
            return (Criteria) this;
        }

        public Criteria andRiqiGreaterThanOrEqualTo(String value) {
            addCriterion("riqi >=", value, "riqi");
            return (Criteria) this;
        }

        public Criteria andRiqiLessThan(String value) {
            addCriterion("riqi <", value, "riqi");
            return (Criteria) this;
        }

        public Criteria andRiqiLessThanOrEqualTo(String value) {
            addCriterion("riqi <=", value, "riqi");
            return (Criteria) this;
        }

        public Criteria andRiqiLike(String value) {
            addCriterion("riqi like", value, "riqi");
            return (Criteria) this;
        }

        public Criteria andRiqiNotLike(String value) {
            addCriterion("riqi not like", value, "riqi");
            return (Criteria) this;
        }

        public Criteria andRiqiIn(List<String> values) {
            addCriterion("riqi in", values, "riqi");
            return (Criteria) this;
        }

        public Criteria andRiqiNotIn(List<String> values) {
            addCriterion("riqi not in", values, "riqi");
            return (Criteria) this;
        }

        public Criteria andRiqiBetween(String value1, String value2) {
            addCriterion("riqi between", value1, value2, "riqi");
            return (Criteria) this;
        }

        public Criteria andRiqiNotBetween(String value1, String value2) {
            addCriterion("riqi not between", value1, value2, "riqi");
            return (Criteria) this;
        }
        public Criteria andUsersidIsNull() {
            addCriterion("usersid is null");
            return (Criteria) this;
        }

        public Criteria andUsersidIsNotNull() {
            addCriterion("usersid is not null");
            return (Criteria) this;
        }

        public Criteria andUsersidEqualTo(Integer value) {
            addCriterion("usersid =", value, "usersid");
            return (Criteria) this;
        }

        public Criteria andUsersidNotEqualTo(Integer value) {
            addCriterion("usersid <>", value, "usersid");
            return (Criteria) this;
        }

        public Criteria andUsersidGreaterThan(Integer value) {
            addCriterion("usersid >", value, "usersid");
            return (Criteria) this;
        }

        public Criteria andUsersidGreaterThanOrEqualTo(Integer value) {
            addCriterion("usersid >=", value, "usersid");
            return (Criteria) this;
        }

        public Criteria andUsersidLessThan(Integer value) {
            addCriterion("usersid <", value, "usersid");
            return (Criteria) this;
        }

        public Criteria andUsersidLessThanOrEqualTo(Integer value) {
            addCriterion("usersid <=", value, "usersid");
            return (Criteria) this;
        }

        public Criteria andUsersidLike(Integer value) {
            addCriterion("usersid like", value, "usersid");
            return (Criteria) this;
        }

        public Criteria andUsersidNotLike(Integer value) {
            addCriterion("usersid not like", value, "usersid");
            return (Criteria) this;
        }

        public Criteria andUsersidIn(List<Integer> values) {
            addCriterion("usersid in", values, "usersid");
            return (Criteria) this;
        }

        public Criteria andUsersidNotIn(List<Integer> values) {
            addCriterion("usersid not in", values, "usersid");
            return (Criteria) this;
        }

        public Criteria andUsersidBetween(Integer value1, Integer value2) {
            addCriterion("usersid between", value1, value2, "usersid");
            return (Criteria) this;
        }

        public Criteria andUsersidNotBetween(Integer value1, Integer value2) {
            addCriterion("usersid not between", value1, value2, "usersid");
            return (Criteria) this;
        }

    }

    public static class Criteria extends GeneratedCriteria {

        protected Criteria() {
            super();
        }
    }

    public static class Criterion {
        private String condition;

        private Object value;

        private Object secondValue;

        private boolean noValue;

        private boolean singleValue;

        private boolean betweenValue;

        private boolean listValue;

        private String typeHandler;

        public String getCondition() {
            return condition;
        }

        public Object getValue() {
            return value;
        }

        public Object getSecondValue() {
            return secondValue;
        }

        public boolean isNoValue() {
            return noValue;
        }

        public boolean isSingleValue() {
            return singleValue;
        }

        public boolean isBetweenValue() {
            return betweenValue;
        }

        public boolean isListValue() {
            return listValue;
        }

        public String getTypeHandler() {
            return typeHandler;
        }

        protected Criterion(String condition) {
            super();
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
            } else {
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.secondValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object value, Object secondValue) {
            this(condition, value, secondValue, null);
        }
    }
}
