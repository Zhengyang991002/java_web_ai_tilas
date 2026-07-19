<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage, ElMessageBox } from 'element-plus';

const router = useRouter()
const currentUser = ref();
const getCurrentUser = () => { 
  const result = JSON.parse(localStorage.getItem('LoginInfo'));
  if (result && result.name) {
    currentUser.value = result.name;
  }
}

const logout = () => { 
  ElMessageBox.confirm(
    '您确定要退出登录吗?',
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning',
    }
  ).then(async () => {
      ElMessage.success("退出登录成功")
      // 1. 删除登陆信息
      localStorage.removeItem('LoginInfo');
      // 2. 跳转到登录页面
      router.push('/login');
  }).catch(() => {
    ElMessage({
      type: 'info',
      message: '取消退出登录',
    })
  })
}

onMounted(() => { 
  getCurrentUser();
})


</script>

<template>
  <div class="common-layout">
    <el-container>
      <!-- Header 区域 -->
      <el-header class="header">
        <span class="title">Tlias智能学习辅助系统</span>
        <span class="right_tool">
          <a href="">
            <el-icon><EditPen /></el-icon> 修改密码 &nbsp;&nbsp;&nbsp; |  &nbsp;&nbsp;&nbsp;
          </a>
          <a href="javascript:void(0)" @click="logout">
            <el-icon><SwitchButton /></el-icon> 退出登录 【{{ currentUser }}】
          </a>
        </span>
      </el-header>
      
      <el-container>
        <!-- 左侧菜单 -->
        <el-aside width="200px" class="aside">
          <el-menu router>
            <el-menu-item index="/index">
              <el-icon><House /></el-icon>
              <span>首页</span>
            </el-menu-item>

            <el-sub-menu index="/manage">
              <template #title>
                <el-icon><Menu /></el-icon>
                <span>班级学员管理</span>
              </template> 
                <el-menu-item index="/clazz"><el-icon><HomeFilled /></el-icon>
                  班级管理</el-menu-item>
                <el-menu-item index="/stu"><el-icon><User /></el-icon>
                  学员管理</el-menu-item>
            </el-sub-menu>

            <el-sub-menu index="/system">
              <template #title>
                <el-icon><Tools /></el-icon>
                <span>系统信息管理</span>
              </template> 
                <el-menu-item index="/dept"><el-icon><Management /></el-icon>
                  部门管理</el-menu-item>
                <el-menu-item index="/emp"><el-icon><Avatar /></el-icon>
                  员工管理</el-menu-item>
            </el-sub-menu>
            <el-sub-menu index="/report">
              <template #title>
                <el-icon><Histogram /></el-icon>
                <span>数据统计管理</span>
              </template> 
                <el-menu-item index="/empReport"><el-icon><Avatar /></el-icon>
                  员工信息统计</el-menu-item>
                <el-menu-item index="/stuReport"><el-icon><User /></el-icon>
                  学员信息统计</el-menu-item>
                <el-menu-item index="/log"><el-icon><Notebook /></el-icon>
                  日志信息统计</el-menu-item>
            </el-sub-menu>
          </el-menu>
        </el-aside>
        
        <el-main>
          <router-view></router-view>
        </el-main>
      </el-container>
      
    </el-container>
  </div>
</template>

<style scoped>
.header {
  background-image: linear-gradient(to right, #00547d, #007fa4, #00aaa0, #00d072, #a8eb12);
}

.title {
  color: white;
  font-size: 40px;
  font-family: 楷体;
  line-height: 60px;
  font-weight: bolder;
}

.right_tool{
  float: right;
  line-height: 60px;
}

a {
  color: white;
  text-decoration: none;
}

.aside {
  width: 220px;
  border-right: 1px solid #ccc;
  height: 730px;
}
</style>
