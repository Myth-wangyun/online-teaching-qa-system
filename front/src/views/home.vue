<template>
  <div>
    <h1>欢迎使用线上解惑系统</h1>
 
    <button @click="openDialog">打开对话框</button>
    <ChatAssistant v-if="showDialog" />
  </div>
</template>

<script>
import ChatAssistant from '@/components/ChatAssistant.vue';

export default {
  components: {
    ChatAssistant,
  },
  data() {
    return {
      showDialog: false,
    };
  },
  methods: {
    openDialog() {
      this.showDialog = true;
    },
  },
};
</script>

<style scoped>
.content {
  display: flex;
  align-items: center;
  flex-direction: column;
  width: 100%;
  height: 100%;
  min-height: 500px;
  text-align: center;
  .main-text {
    font-size: 38px;
    font-weight: bold;
    margin-top: 15%;
  }
  .text {
    font-size: 24px;
    font-weight: bold;
    color: #333;
  }
}
</style>