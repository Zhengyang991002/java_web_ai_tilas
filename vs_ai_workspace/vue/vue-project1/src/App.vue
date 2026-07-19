<!-- define js, control data and behavior of the component using the Composition API in Vue 3. The `ref` function is used to create a reactive reference to the `message` variable, which can be updated and will automatically trigger reactivity in the template. The template displays the value of `message` inside an `<h1>` tag. The `<style scoped>` section is included for component-specific styles, but it is currently empty. -->
<script setup>
  // declare const message: Ref<string>;
  import { ref } from 'vue';
  // import ApiDemo from './views/ApiDemo.vue';
  import EmpList from './views/EmpList.vue';
</script>

<!-- html: structure of the page -->
<template>
  <EmpList />
</template>

<!-- css style: define styles for the component, scoped to avoid affecting other components -->
<style scoped>

</style>
