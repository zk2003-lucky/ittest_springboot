<template>
  <div class="navbar-container">
    <div class="navbar-left">
      <Toggle></Toggle>
      <breab-crumb></breab-crumb>
    </div>
    <div class="navbar-right">
      
      <Personal></Personal>
 
    </div>
  </div>
</template>

<script setup lang="ts">
import Toggle from './components/toggle.vue';
import BreabCrumb from './components/bread-crumb.vue'
import Personal from './components/personal.vue';







</script>

<style scoped lang="scss">
.navbar-container {
  width: 100%;
  height: 50px;
  line-height: 50px;
  display: flex;
  justify-content: space-between;
  border-bottom: 1px solid $theme-border-right-color;

  .navbar-left {
    height: 100%;
    display: flex;
    align-items: center;
  }

  .navbar-right {
    height: 100%;
    display: flex;
    align-items: center;

  }
}
</style>
