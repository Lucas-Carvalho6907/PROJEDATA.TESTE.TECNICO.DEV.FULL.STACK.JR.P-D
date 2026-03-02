<template>
  <div>
    <h1>Industrial Production Optimizer PRO</h1>
    <button @click="optimize">Optimize Production</button>
    <pre>{{ result }}</pre>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import axios from 'axios'
const result = ref('')

async function optimize(){
  const response = await axios.get('http://localhost:8080/production/optimize')
  result.value = JSON.stringify(response.data,null,2)
}
</script>