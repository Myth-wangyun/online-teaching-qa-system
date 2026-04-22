// frontend/src/store/index.js
import Vue from 'vue'
import Vuex from 'vuex'
import axios from 'axios'

Vue.use(Vuex)

const store = new Vuex.Store({
  state: {
    isAiPanelOpen: false,
    userQuestion: '',
    aiAnswer: ''
  },
  mutations: {
    OPEN_AI_PANEL(state) {
      state.isAiPanelOpen = true
    },
    CLOSE_AI_PANEL(state) {
      state.isAiPanelOpen = false
    },
    SET_USER_QUESTION(state, question) {
      state.userQuestion = question
    },
    SET_AI_ANSWER(state, answer) {
      state.aiAnswer = answer
    }
  },
  actions: {
    async sendQuestionToAi({ commit }, question) {
      const response = await axios.post('/ai/chat', { question: question })
      console.log(response.data)
      commit('SET_AI_ANSWER', response.data)
    }
  }
})

export default store