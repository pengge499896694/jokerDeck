import { createApp } from 'vue'
import { createPinia } from 'pinia'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import './styles/main.css'
import './styles/tutorial-shared.css'
import App from './App.vue'
import router from './router'
import { useTheme } from './composables/useTheme'

useTheme().init()

createApp(App).use(createPinia()).use(router).use(ElementPlus).mount('#app')
