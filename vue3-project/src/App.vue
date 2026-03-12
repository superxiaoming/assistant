<template>
  <router-view />
</template>

<script>
import { getUserInfo } from './api/auth'
import { useStore } from 'vuex'

export default {
  name: 'App',
  async mounted() {
    const store = useStore()
    const token = localStorage.getItem('token')
    const isAuthenticated = localStorage.getItem('isAuthenticated')

    if (token && isAuthenticated === 'true') {
      try {
        const res = await getUserInfo()
        if (res.code === 200 && res.data) {
          const userData = res.data
          const user = {
            username: userData.username,
            userId: userData.id,
            email: userData.email,
            roleId: userData.roleId,
            roleName: userData.roleName,
            token: token,
          }
          localStorage.setItem('userInfo', JSON.stringify(user))
          store.dispatch('login', user)
        }
      } catch (error) {
        console.error('刷新用户信息失败:', error)
      }
    }
  },
}
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body,
html {
  width: 100%;
  height: 100%;
}

#app {
  width: 100%;
  height: 100%;
}
</style>
