<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

// form data
const emp = ref({
  name: '',
  gender: '',
  job: '',
});

//table data
const tableData = ref([]);

const search = async () => {
  const result = await axios.get(`https://web-server.itheima.net/emps/list?name=${emp.value.name}&gender=${emp.value.gender}&job=${emp.value.job}`);
  tableData.value = result.data.data;
}

const onClear = () => {
  emp.value.name = ''
  emp.value.gender = ''
  emp.value.job = ''
  search()
}

onMounted(() => {
  search()
})


</script>


<template>
  <div id = "emp-demo">
    <el-form :inline="true" :model="emp" class="demo-form-inline" style="width: 100%">
      <el-form-item label="姓名">
        <el-input v-model="emp.name" placeholder="请输入姓名" />
      </el-form-item>

      <el-form-item label="性别">
        <el-select
          v-model="emp.gender"
          placeholder="请选择性别">
          <el-option label="男" value="1" />
          <el-option label="女" value="2" />
        </el-select>
      </el-form-item>

      <el-form-item label="职位">
        <el-select
          v-model="emp.job"
          placeholder="请选择职位"
        >
          <el-option label="班主任" value="1" />
          <el-option label="讲师" value="2" />
          <el-option label="学工主管" value="3" />
          <el-option label="教研主管" value="4" />
          <el-option label="咨询师" value="5" />
          <el-option label="其他" value="6" />
        </el-select>
      </el-form-item>

      <el-form-item>
        <el-button type="primary" @click="search">查询</el-button>
      </el-form-item>

      <el-form-item>
        <el-button type="primary" @click="onClear">清空</el-button>
      </el-form-item>
    </el-form>
  </div>

  <div id = "emp-demo">
      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="120" align="center"/>
        <el-table-column prop="name" label="姓名" width="120" align="center" />
        <el-table-column prop="image" label="头像" align="center"> 
           <template #default="scope">
            <el-image
              style="width: 50px"
              :src="scope.row.image"
              fit="cover"
            />
            </template>
        </el-table-column>
        <el-table-column prop="gender" label="性别" width="100" align="center"> <template #default="scope">
            <span v-if="scope.row.gender === 1">男</span>
            <span v-else-if="scope.row.gender === 2">女</span>
            <span v-else>未知</span>
          </template>
        </el-table-column>
        <el-table-column prop="job" label="职位" width="120" align="center">
          <template #default="scope">
            <span v-if="scope.row.job === '1'">班主任</span>
            <span v-else-if="scope.row.job === '2'">讲师</span>
            <span v-else-if="scope.row.job === '3'">学工主管</span>
            <span v-else-if="scope.row.job === '4'">教研主管</span>
            <span v-else-if="scope.row.job === '5'">咨询师</span>
            <span v-else>其他</span>
          </template>
        </el-table-column>
        <el-table-column prop="entrydate" label="入职日期" align="center" />
        <el-table-column prop="updatetime" label="更新时间" align="center" />
      </el-table>
  </div>

</template>



<style scoped>
.demo-form-inline .el-input {
  --el-input-width: 220px;
}

.demo-form-inline .el-select {
  --el-select-width: 220px;
}

#emp-demo {
  margin-left: 10%;
  margin-right: 10%;
  max-width: 80%;
  place-items: center;
  margin-top: 20px;
  margin-bottom: 20px;
}

</style>
