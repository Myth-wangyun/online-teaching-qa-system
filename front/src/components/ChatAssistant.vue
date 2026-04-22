
//实现聊天窗口的 UI 和基本交互逻辑。

<template>
  <div class="chat-assistant">
    <div class="chat-window">
      <div class="messages">
        <div v-for="(message, index) in messages" :key="index" class="message">
          <span>{{ message }}</span>
        </div>
      </div>
      <div class="input-area">
        <input
          v-model="userInput"
          @keyup.enter="sendMessage"
          placeholder="Type your question..."
        />
        <button @click="sendMessage">Send</button>
      </div>
    </div>
    <button class="close-button" @click="$emit('close')">关闭</button>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  data() {
    return {
      userInput: '', // 用户输入的内容
      messages: [], // 对话历史
      siliconflowUrl: 'https://api.siliconflow.cn/v1/chat/completions', // SiliconFlow API 地址
      siliconflowKey: 'sk-amhwozdklvkmigchdemhpcorttbsileofqybvlhrjbnekksh', // SiliconFlow API 密钥
    };
  },
  methods: {
    async sendMessage() {
      if (!this.userInput.trim()) return; // 如果输入为空，直接返回

      // 添加用户消息到对话历史
      this.messages.push(`You: ${this.userInput}`);

      // 构建请求体
      const requestBody = {
        model: "deepseek-ai/DeepSeek-V3",
        messages: [{ role: 'user', content: this.userInput }],
      };

      // 设置请求头
      const headers = {
        'Content-Type': 'application/json',
        Authorization: `Bearer ${this.siliconflowKey}`,
      };

      try {
        // 调用 SiliconFlow API
        const response = await axios.post(this.siliconflowUrl, requestBody, { headers });

        // 获取助手的回复
        const assistantReply = response.data.choices[0].message.content.trim();

        // 添加助手消息到对话历史
        this.messages.push(`Assistant: ${assistantReply}`);
      } catch (error) {
        console.error('Error:', error);
        this.messages.push('Assistant: Error occurred. Please try again.');
      }

      // 清空输入框
      this.userInput = '';
    },
  },
};
</script>

<style scoped>
.chat-assistant {
  width: 400px;
  border: 1px solid #ccc;
  border-radius: 5px;
  padding: 10px;
  margin: 20px auto;
  position: relative;
}

.chat-window {
  height: 300px;
  border: 1px solid #ddd;
  border-radius: 5px;
  overflow: auto;
  padding: 10px;
}

.messages {
  padding: 5px;
}

.message {
  margin-bottom: 10px;
  padding: 5px;
  background-color: #f5f5f5;
  border-radius: 3px;
}

.input-area {
  display: flex;
  margin-top: 10px;
}

.input-area input {
  flex: 1;
  padding: 5px;
  border: 1px solid #ddd;
  border-radius: 3px;
  margin-right: 5px;
}

.input-area button {
  padding: 5px 10px;
  background-color: #007bff;
  color: white;
  border: none;
  border-radius: 3px;
  cursor: pointer;
}

.input-area button:hover {
  background-color: #0056b3;
}

.close-button {
  position: absolute;
  top: 10px;
  right: 10px;
  background-color: #ff4d4d;
  color: white;
  border: none;
  border-radius: 3px;
  cursor: pointer;
}

.close-button:hover {
  background-color: #ff1a1a;
}
</style>