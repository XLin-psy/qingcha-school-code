<template>
  <div class="company-policy-container">
    <div class="policy-header">
      <h3>最新医药公司政策</h3>
      <a href="?#/manage/company/policy" target="_blank" class="more-link">More&gt;&gt;</a>
    </div>
    <div class="policy-list">
      <div v-for="(item, index) in policys" :key="'company-' + index" class="policy-item">
        <p class="policy-text">{{ item.notice }}</p>
        <span class="policy-date">{{ item.date }}</span>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: "CompanyPolicy",
  props: {
    policys: {
      type: Array,
      default: () => []
    }
  }
};
</script>

<style scoped>
.company-policy-container {
  background: #ffffff;
  border-radius: 8px;
  padding: 16px;
  border: 1px solid #e8eaed;
}

.policy-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
  padding-bottom: 12px;
  border-bottom: 1px solid #f0f2f5;
}

.policy-header h3 {
  margin: 0;
  font-size: 16px;
  font-weight: 600;
  color: #333;
}

.more-link {
  color: #1890ff;
  font-size: 14px;
  text-decoration: none;
}

.more-link:hover {
  text-decoration: underline;
}

.policy-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.policy-item {
  padding: 8px 0;
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-bottom: 1px solid #f5f5f5;
}

.policy-item:last-child {
  border-bottom: none;
}

.policy-item:hover {
  background-color: #fafafa;
}

.policy-text {
  margin: 0;
  font-size: 14px;
  color: #666;
  flex: 1;
}

.policy-date {
  font-size: 12px;
  color: #999;
  margin-left: 16px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .policy-item {
    flex-direction: column;
    align-items: flex-start;
    gap: 4px;
  }
  
  .policy-date {
    margin-left: 0;
  }
}

.company-item:hover {
  transform: translateX(4px);
  background: rgba(255, 255, 255, 0.9);
  border-color: rgba(46, 204, 113, 0.5);
  box-shadow: 0 4px 16px rgba(46, 204, 113, 0.12);
}

.company-item::before {
  content: '';
  position: absolute;
  left: 0;
  top: 0;
  height: 100%;
  width: 3px;
  background: linear-gradient(180deg, #2ecc71 0%, #27ae60 100%);
  opacity: 0;
  transition: opacity 0.3s ease;
}

.company-item:hover::before {
  opacity: 1;
}

.policy-badge {
  min-width: 24px;
  height: 24px;
  border-radius: 6px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
  margin-top: 2px;
}

.company-badge {
  background: rgba(46, 204, 113, 0.1);
}

.badge-number {
  font-size: 12px;
  font-weight: 700;
}

.company-number {
  color: #27ae60;
}

.policy-detail {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.policy-text {
  margin: 0;
  font-size: 14px;
  line-height: 1.6;
  color: #2d3748;
  font-weight: 500;
}

.policy-date {
  font-size: 12px;
  color: #a0aec0;
  font-weight: 400;
}

.policy-indicator {
  width: 6px;
  height: 6px;
  border-radius: 50%;
  flex-shrink: 0;
  margin-top: 10px;
  transition: all 0.3s ease;
}

.company-indicator {
  background: rgba(46, 204, 113, 0.3);
}

.company-item:hover .company-indicator {
  background: #27ae60;
  transform: scale(1.3);
}

/* 响应式设计 */
@media (max-width: 768px) {
  .company-policy-container {
    padding: 16px;
  }
  
  .policy-header-new h3 {
    font-size: 16px;
  }
  
  .more-btn-company {
    padding: 4px 12px;
    font-size: 12px;
  }
  
  .policy-item {
    padding: 12px;
  }
  
  .policy-text {
    font-size: 13px;
  }
}
</style>