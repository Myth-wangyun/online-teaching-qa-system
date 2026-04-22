//智能助手面板，展示对话历史和输入框。
<template>
  <div v-if="isAiPanelOpen" class="ai-panel">
    <div class="ai-header">
      <h3>智能助手</h3>
      <button @click="close">关闭</button>
    </div>
    <div class="ai-content">
      <div class="history">
        <div v-for="(message, index) in history" :key="index" class="message">
          <span v-if="message.sender === 'user'">我：</span>
          <span v-else>助手：</span>
          {{ message.text }}
        </div>
      </div>
      <div class="input-section">
        <input v-model="currentQuestion" placeholder="请输入问题..." />
        <button @click="sendMessage">发送</button>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      currentQuestion: '',
      history: []
    }
  },
  methods: {
    sendMessage() {
      if (this.currentQuestion.trim() === '') return
      this.history.push({ sender: 'user', text: this.currentQuestion })
      this.$store.dispatch('sendQuestionToAi', this.currentQuestion)
        .then((answer) => {
          this.history.push({ sender: 'ai', text: answer })
          this.currentQuestion = ''
        })
        .catch((error) => {
          console.error('Error:', error)
        })
    },
    close() {
      this.$store.commit('CLOSE_AI_PANEL')
    }
  }
}
</script>