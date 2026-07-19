package com.entity;

import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName Shipin
 * @Description mybatis持久层数据操作早教课程表搜索条件及排序封装扩展类
 */
public class ShipinExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public ShipinExample() {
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

        public Criteria andBiaotiIsNull() {
            addCriterion("biaoti is null");
            return (Criteria) this;
        }

        public Criteria andBiaotiIsNotNull() {
            addCriterion("biaoti is not null");
            return (Criteria) this;
        }

        public Criteria andBiaotiEqualTo(String value) {
            addCriterion("biaoti =", value, "biaoti");
            return (Criteria) this;
        }

        public Criteria andBiaotiNotEqualTo(String value) {
            addCriterion("biaoti <>", value, "biaoti");
            return (Criteria) this;
        }

        public Criteria andBiaotiGreaterThan(String value) {
            addCriterion("biaoti >", value, "biaoti");
            return (Criteria) this;
        }

        public Criteria andBiaotiGreaterThanOrEqualTo(String value) {
            addCriterion("biaoti >=", value, "biaoti");
            return (Criteria) this;
        }

        public Criteria andBiaotiLessThan(String value) {
            addCriterion("biaoti <", value, "biaoti");
            return (Criteria) this;
        }

        public Criteria andBiaotiLessThanOrEqualTo(String value) {
            addCriterion("biaoti <=", value, "biaoti");
            return (Criteria) this;
        }

        public Criteria andBiaotiLike(String value) {
            addCriterion("biaoti like", value, "biaoti");
            return (Criteria) this;
        }

        public Criteria andBiaotiNotLike(String value) {
            addCriterion("biaoti not like", value, "biaoti");
            return (Criteria) this;
        }

        public Criteria andBiaotiIn(List<String> values) {
            addCriterion("biaoti in", values, "biaoti");
            return (Criteria) this;
        }

        public Criteria andBiaotiNotIn(List<String> values) {
            addCriterion("biaoti not in", values, "biaoti");
            return (Criteria) this;
        }

        public Criteria andBiaotiBetween(String value1, String value2) {
            addCriterion("biaoti between", value1, value2, "biaoti");
            return (Criteria) this;
        }

        public Criteria andBiaotiNotBetween(String value1, String value2) {
            addCriterion("biaoti not between", value1, value2, "biaoti");
            return (Criteria) this;
        }
        public Criteria andImageIsNull() {
            addCriterion("image is null");
            return (Criteria) this;
        }

        public Criteria andImageIsNotNull() {
            addCriterion("image is not null");
            return (Criteria) this;
        }

        public Criteria andImageEqualTo(String value) {
            addCriterion("image =", value, "image");
            return (Criteria) this;
        }

        public Criteria andImageNotEqualTo(String value) {
            addCriterion("image <>", value, "image");
            return (Criteria) this;
        }

        public Criteria andImageGreaterThan(String value) {
            addCriterion("image >", value, "image");
            return (Criteria) this;
        }

        public Criteria andImageGreaterThanOrEqualTo(String value) {
            addCriterion("image >=", value, "image");
            return (Criteria) this;
        }

        public Criteria andImageLessThan(String value) {
            addCriterion("image <", value, "image");
            return (Criteria) this;
        }

        public Criteria andImageLessThanOrEqualTo(String value) {
            addCriterion("image <=", value, "image");
            return (Criteria) this;
        }

        public Criteria andImageLike(String value) {
            addCriterion("image like", value, "image");
            return (Criteria) this;
        }

        public Criteria andImageNotLike(String value) {
            addCriterion("image not like", value, "image");
            return (Criteria) this;
        }

        public Criteria andImageIn(List<String> values) {
            addCriterion("image in", values, "image");
            return (Criteria) this;
        }

        public Criteria andImageNotIn(List<String> values) {
            addCriterion("image not in", values, "image");
            return (Criteria) this;
        }

        public Criteria andImageBetween(String value1, String value2) {
            addCriterion("image between", value1, value2, "image");
            return (Criteria) this;
        }

        public Criteria andImageNotBetween(String value1, String value2) {
            addCriterion("image not between", value1, value2, "image");
            return (Criteria) this;
        }
        public Criteria andVideoIsNull() {
            addCriterion("video is null");
            return (Criteria) this;
        }

        public Criteria andVideoIsNotNull() {
            addCriterion("video is not null");
            return (Criteria) this;
        }

        public Criteria andVideoEqualTo(String value) {
            addCriterion("video =", value, "video");
            return (Criteria) this;
        }

        public Criteria andVideoNotEqualTo(String value) {
            addCriterion("video <>", value, "video");
            return (Criteria) this;
        }

        public Criteria andVideoGreaterThan(String value) {
            addCriterion("video >", value, "video");
            return (Criteria) this;
        }

        public Criteria andVideoGreaterThanOrEqualTo(String value) {
            addCriterion("video >=", value, "video");
            return (Criteria) this;
        }

        public Criteria andVideoLessThan(String value) {
            addCriterion("video <", value, "video");
            return (Criteria) this;
        }

        public Criteria andVideoLessThanOrEqualTo(String value) {
            addCriterion("video <=", value, "video");
            return (Criteria) this;
        }

        public Criteria andVideoLike(String value) {
            addCriterion("video like", value, "video");
            return (Criteria) this;
        }

        public Criteria andVideoNotLike(String value) {
            addCriterion("video not like", value, "video");
            return (Criteria) this;
        }

        public Criteria andVideoIn(List<String> values) {
            addCriterion("video in", values, "video");
            return (Criteria) this;
        }

        public Criteria andVideoNotIn(List<String> values) {
            addCriterion("video not in", values, "video");
            return (Criteria) this;
        }

        public Criteria andVideoBetween(String value1, String value2) {
            addCriterion("video between", value1, value2, "video");
            return (Criteria) this;
        }

        public Criteria andVideoNotBetween(String value1, String value2) {
            addCriterion("video not between", value1, value2, "video");
            return (Criteria) this;
        }
        public Criteria andLeibieidIsNull() {
            addCriterion("leibieid is null");
            return (Criteria) this;
        }

        public Criteria andLeibieidIsNotNull() {
            addCriterion("leibieid is not null");
            return (Criteria) this;
        }

        public Criteria andLeibieidEqualTo(Integer value) {
            addCriterion("leibieid =", value, "leibieid");
            return (Criteria) this;
        }

        public Criteria andLeibieidNotEqualTo(Integer value) {
            addCriterion("leibieid <>", value, "leibieid");
            return (Criteria) this;
        }

        public Criteria andLeibieidGreaterThan(Integer value) {
            addCriterion("leibieid >", value, "leibieid");
            return (Criteria) this;
        }

        public Criteria andLeibieidGreaterThanOrEqualTo(Integer value) {
            addCriterion("leibieid >=", value, "leibieid");
            return (Criteria) this;
        }

        public Criteria andLeibieidLessThan(Integer value) {
            addCriterion("leibieid <", value, "leibieid");
            return (Criteria) this;
        }

        public Criteria andLeibieidLessThanOrEqualTo(Integer value) {
            addCriterion("leibieid <=", value, "leibieid");
            return (Criteria) this;
        }

        public Criteria andLeibieidLike(Integer value) {
            addCriterion("leibieid like", value, "leibieid");
            return (Criteria) this;
        }

        public Criteria andLeibieidNotLike(Integer value) {
            addCriterion("leibieid not like", value, "leibieid");
            return (Criteria) this;
        }

        public Criteria andLeibieidIn(List<Integer> values) {
            addCriterion("leibieid in", values, "leibieid");
            return (Criteria) this;
        }

        public Criteria andLeibieidNotIn(List<Integer> values) {
            addCriterion("leibieid not in", values, "leibieid");
            return (Criteria) this;
        }

        public Criteria andLeibieidBetween(Integer value1, Integer value2) {
            addCriterion("leibieid between", value1, value2, "leibieid");
            return (Criteria) this;
        }

        public Criteria andLeibieidNotBetween(Integer value1, Integer value2) {
            addCriterion("leibieid not between", value1, value2, "leibieid");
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
        public Criteria andDianjicishuIsNull() {
            addCriterion("dianjicishu is null");
            return (Criteria) this;
        }

        public Criteria andDianjicishuIsNotNull() {
            addCriterion("dianjicishu is not null");
            return (Criteria) this;
        }

        public Criteria andDianjicishuEqualTo(Integer value) {
            addCriterion("dianjicishu =", value, "dianjicishu");
            return (Criteria) this;
        }

        public Criteria andDianjicishuNotEqualTo(Integer value) {
            addCriterion("dianjicishu <>", value, "dianjicishu");
            return (Criteria) this;
        }

        public Criteria andDianjicishuGreaterThan(Integer value) {
            addCriterion("dianjicishu >", value, "dianjicishu");
            return (Criteria) this;
        }

        public Criteria andDianjicishuGreaterThanOrEqualTo(Integer value) {
            addCriterion("dianjicishu >=", value, "dianjicishu");
            return (Criteria) this;
        }

        public Criteria andDianjicishuLessThan(Integer value) {
            addCriterion("dianjicishu <", value, "dianjicishu");
            return (Criteria) this;
        }

        public Criteria andDianjicishuLessThanOrEqualTo(Integer value) {
            addCriterion("dianjicishu <=", value, "dianjicishu");
            return (Criteria) this;
        }

        public Criteria andDianjicishuLike(Integer value) {
            addCriterion("dianjicishu like", value, "dianjicishu");
            return (Criteria) this;
        }

        public Criteria andDianjicishuNotLike(Integer value) {
            addCriterion("dianjicishu not like", value, "dianjicishu");
            return (Criteria) this;
        }

        public Criteria andDianjicishuIn(List<Integer> values) {
            addCriterion("dianjicishu in", values, "dianjicishu");
            return (Criteria) this;
        }

        public Criteria andDianjicishuNotIn(List<Integer> values) {
            addCriterion("dianjicishu not in", values, "dianjicishu");
            return (Criteria) this;
        }

        public Criteria andDianjicishuBetween(Integer value1, Integer value2) {
            addCriterion("dianjicishu between", value1, value2, "dianjicishu");
            return (Criteria) this;
        }

        public Criteria andDianjicishuNotBetween(Integer value1, Integer value2) {
            addCriterion("dianjicishu not between", value1, value2, "dianjicishu");
            return (Criteria) this;
        }
        public Criteria andShijianIsNull() {
            addCriterion("shijian is null");
            return (Criteria) this;
        }

        public Criteria andShijianIsNotNull() {
            addCriterion("shijian is not null");
            return (Criteria) this;
        }

        public Criteria andShijianEqualTo(String value) {
            addCriterion("shijian =", value, "shijian");
            return (Criteria) this;
        }

        public Criteria andShijianNotEqualTo(String value) {
            addCriterion("shijian <>", value, "shijian");
            return (Criteria) this;
        }

        public Criteria andShijianGreaterThan(String value) {
            addCriterion("shijian >", value, "shijian");
            return (Criteria) this;
        }

        public Criteria andShijianGreaterThanOrEqualTo(String value) {
            addCriterion("shijian >=", value, "shijian");
            return (Criteria) this;
        }

        public Criteria andShijianLessThan(String value) {
            addCriterion("shijian <", value, "shijian");
            return (Criteria) this;
        }

        public Criteria andShijianLessThanOrEqualTo(String value) {
            addCriterion("shijian <=", value, "shijian");
            return (Criteria) this;
        }

        public Criteria andShijianLike(String value) {
            addCriterion("shijian like", value, "shijian");
            return (Criteria) this;
        }

        public Criteria andShijianNotLike(String value) {
            addCriterion("shijian not like", value, "shijian");
            return (Criteria) this;
        }

        public Criteria andShijianIn(List<String> values) {
            addCriterion("shijian in", values, "shijian");
            return (Criteria) this;
        }

        public Criteria andShijianNotIn(List<String> values) {
            addCriterion("shijian not in", values, "shijian");
            return (Criteria) this;
        }

        public Criteria andShijianBetween(String value1, String value2) {
            addCriterion("shijian between", value1, value2, "shijian");
            return (Criteria) this;
        }

        public Criteria andShijianNotBetween(String value1, String value2) {
            addCriterion("shijian not between", value1, value2, "shijian");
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
