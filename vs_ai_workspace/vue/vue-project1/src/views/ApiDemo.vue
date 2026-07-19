<script setup>
import { ref, onMounted } from 'vue'

const count = ref(0)
const message = ref('Hello, Vue!')

function increment() {
  count.value++
}

onMounted(() => {
  console.log('Vue mounted! Count is:', count.value)
})
</script>

<template>
  <div class="api-demo">
    <h1>API Demo</h1>
    <p>This is a demo of using the Composition API in Vue 3.</p>
    <button @click="increment">count:{{ count }}</button>
  </div>
</template>

<style scoped>

</style>