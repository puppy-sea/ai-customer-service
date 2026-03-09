<template>
  <el-card class="stat-card" shadow="hover">
    <div class="card-inner">
      <div class="meta">
        <p class="label">{{ label }}</p>
        <h3 class="value">{{ value }}</h3>
        <p class="sub">{{ sub }}</p>
      </div>
      <div class="icon-wrap" :style="{ background: iconBg }">
        <el-icon :size="22">
          <component :is="icon" />
        </el-icon>
      </div>
    </div>
  </el-card>
</template>

<script setup>
defineProps({
  label: {
    type: String,
    default: ''
  },
  value: {
    type: [String, Number],
    default: '--'
  },
  sub: {
    type: String,
    default: ''
  },
  icon: {
    type: Object,
    required: true
  },
  iconBg: {
    type: String,
    default: 'linear-gradient(135deg, #2f82ff, #74d3ff)'
  }
})
</script>

<style scoped>
.stat-card {
  border: 0;
}

.card-inner {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.label {
  margin: 0;
  font-size: 13px;
  color: var(--text-sub);
}

.value {
  margin: 6px 0 4px;
  color: var(--text-main);
  font-size: 30px;
  line-height: 1;
}

.sub {
  margin: 0;
  font-size: 12px;
  color: #7a96c8;
}

.icon-wrap {
  width: 48px;
  height: 48px;
  border-radius: 14px;
  color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 10px 20px rgba(25, 95, 224, 0.25);
}
</style>
