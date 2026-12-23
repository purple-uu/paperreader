<template>
  <el-container class="layout">
    <el-header class="header">
      <div class="brand">PaperReader</div>
      <el-menu mode="horizontal" router :default-active="$route.path" :ellipsis="false" class="menu">
        <el-menu-item index="/users">用户管理</el-menu-item>
        <el-menu-item index="/documents">论文文档</el-menu-item>
      </el-menu>
    </el-header>
    <el-main>
      <router-view />
    </el-main>
  </el-container>
</template>

<style>
/* 全局字体：思源黑体 Noto Sans SC（CDN 引入），覆盖 Element Plus 字体变量 */
:root {
  --el-font-family: 'Noto Sans SC', 'PingFang SC', 'Microsoft YaHei', 'Helvetica Neue', Arial, sans-serif;
}
body {
  margin: 0;
  font-family: var(--el-font-family);
  -webkit-font-smoothing: antialiased;
}
.layout {
  min-height: 100vh;
}
.header {
  display: flex;
  align-items: center;
  border-bottom: 1px solid var(--el-border-color);
  background: #fff;
}
.brand {
  font-weight: 700;
  font-size: 18px;
  margin-right: 24px;
  color: #409eff;
}
.menu {
  flex: 1;
  border-bottom: none;
}
</style>
