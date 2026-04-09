<template>
  <div class="chat-page-wrapper">
    <div class="ai-chat-container">
      <!-- 头部 -->
      <div class="chat-header">
        <h2>🪶 刺绣智能助手</h2>
        <p class="subtitle">传承刺绣文化 · 智能问答</p>
      </div>

      <!-- 对话框（纯透明，只显示气泡） -->
      <div class="chat-messages" ref="msgContainer">
        <div v-if="messages.length === 0" class="empty-state">
          <p>💬 开始与助手对话吧</p>
        </div>

        <div v-for="(msg, index) in messages" :key="index" class="message-item">
          <div v-if="msg.role === 'user'" class="message user-message">
            <div class="content user-bubble">{{ msg.content }}</div>
          </div>
          <div v-else class="message ai-message">
            <div class="content ai-bubble">
              <span v-if="loading && index === messages.length - 1">思考中...</span>
              <span v-else>{{ msg.content }}</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 输入框区域（完全透明融入背景） -->
      <div class="chat-input-wrapper">
        <textarea
          v-model="inputText"
          @keyup.enter.exact="sendMessage"
          placeholder="你有什么要问的..."
          rows="1"
          class="chat-input"
          :disabled="loading"
        ></textarea>
        <button class="send-btn" @click="sendMessage" :disabled="loading || !inputText.trim()">
          {{ loading ? '发送中...' : '发送' }}
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, nextTick } from 'vue'
const API_KEY = 'sk-yiudfsfnztrezzvhjcxvrkkroglbntzcnrzixghmfxvygczx'
const MODEL_NAME = 'THUDM/GLM-Z1-9B-0414'
const API_URL = 'https://api.siliconflow.cn/v1/chat/completions'

const inputText = ref('')
const messages = ref([])
const loading = ref(false)
const msgContainer = ref(null)

const scrollToBottom = async () => {
  await nextTick()
  if (msgContainer.value) {
    msgContainer.value.scrollTop = msgContainer.value.scrollHeight
  }
}

const sendMessage = async () => {
  const content = inputText.value.trim()
  if (!content) return
  messages.value.push({ role: 'user', content })
  inputText.value = ''
  scrollToBottom()
  loading.value = true
  messages.value.push({ role: 'assistant', content: '' })

  try {
    const res = await fetch(API_URL, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        'Authorization': 'Bearer ' + API_KEY
      },
      body: JSON.stringify({
        model: MODEL_NAME,
        messages: messages.value.filter(m => m.content),
        temperature: 0.7,
        max_tokens: 2048
      })
    })
    const data = await res.json()
    const aiReply = data.choices?.[0]?.message?.content || '暂无回复'
    messages.value[messages.value.length - 1].content = aiReply
  } catch (err) {
    messages.value[messages.value.length - 1].content = '📜 刺绣小助手：' + content + '\n（演示模式）'
  } finally {
    loading.value = false
    scrollToBottom()
  }
}
</script>

<style scoped>
/* 整体大背景：只保留 bj1.jpg */
.chat-page-wrapper {
  width: 100vw;
  min-height: 100vh;
  background: url("/images/bj1.jpg") center/cover fixed;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

/* 主容器：完全透明，无任何背景 */
.ai-chat-container {
  max-width: 900px;
  width: 100%;
  height: 85vh;
  display: flex;
  flex-direction: column;
  background: transparent !important;
  border: none !important;
  box-shadow: none !important;
}

/* 头部：半透明古风 */
.chat-header {
  padding: 20px;
  background: rgba(168, 138, 105, 0.35);
  backdrop-filter: blur(6px);
  color: #fff;
  text-align: center;
  border-radius: 12px 12px 0 0;
}
.chat-header h2 {
  margin: 0;
  font-size: 22px;
}
.subtitle {
  margin-top: 4px;
  font-size: 14px;
}

/* 对话框：100%透明，只显示文字气泡 */
.chat-messages {
  flex: 1;
  padding: 30px;
  background: transparent !important;
  overflow-y: auto;
}
.empty-state {
  text-align: center;
  color: #fff;
  font-size: 16px;
  text-shadow: 0 1px 2px rgba(0,0,0,0.3);
}

/* 气泡样式：古风半透，完美融入背景 */
.message {
  max-width: 78%;
  margin-bottom: 16px;
}
.ai-message {
  margin-right: auto;
}
.user-message {
  margin-left: auto;
}
.content {
  padding: 12px 18px;
  border-radius: 12px;
  line-height: 1.6;
  font-size: 15px;
  background: rgba(255, 250, 245, 0.85);
  border: 1px solid rgba(212, 192, 168, 0.4);
  color: #3d352c;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

/* 输入框区域：完全透明，只显示输入框和按钮 */
.chat-input-wrapper {
  padding: 16px 20px;
  background: transparent !important;
  display: flex;
  gap: 12px;
  align-items: center;
}

/* 输入框：古风半透明 */
.chat-input {
  flex: 1;
  padding: 12px 16px;
  background: rgba(255,255,255,0.7);
  backdrop-filter: blur(4px);
  border: 1px solid rgba(212, 192, 168, 0.4);
  border-radius: 12px;
  outline: none;
  font-size: 15px;
  color: #3d352c;
  resize: none;
}
.chat-input::placeholder {
  color: #8c6f50;
}

/* 发送按钮 */
.send-btn {
  padding: 10px 22px;
  background: rgba(168, 138, 105, 0.8);
  color: #fff;
  border: none;
  border-radius: 12px;
  font-size: 15px;
  cursor: pointer;
  transition: 0.3s;
}
.send-btn:hover:not(:disabled) {
  background: rgba(140, 111, 80, 0.9);
}
.send-btn:disabled {
  background: rgba(180, 160, 140, 0.6);
}
</style>