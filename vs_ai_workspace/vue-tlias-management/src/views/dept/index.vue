<script setup>
  import { ref, onMounted } from 'vue'
  import axios from 'axios'
  import { queryAllApi, addApi, queryByIdApi, updateApi, deleteByIdApi } from '@/api/dept'
  import { ElMessage, ElMessageBox } from 'element-plus'
  'use strict'
  const search = async () => {
    // const result = await axios.get(`https://m1.apifoxmock.com/m1/8544105-8319661-default/depts`);
    // if (result.data.code == 1) {
    //   deptList.value = result.data.data;
    // }
    const result = await queryAllApi();
    if (result.code == 1) {
      deptList.value = result.data;
    }
  }

  onMounted(() => {
    search();
  })

  const saveDept = async () => {
    if (!deptFormRef.value) return;
    deptFormRef.value.validate(async (valid) => {
      if (valid) {
        let result
        if (dept.value.id) {
          result = await updateApi(dept.value);
        } else {
          result = await addApi(dept.value);
        }
        if (result.code == 1) {
            //提示信息
            ElMessage.success('保存成功');
            //关闭对话框
            dialogFormVisible.value = false;
            //重新查询部门列表
            search();
          } else {
            ElMessage.error(result.msg);
          }
      } else {
        ElMessage.error('表单验证失败');
      }
    });
  }

  const addDept = () => {
    dialogFormVisible.value = true;
    formTitle.value = '新增部门';
    dept.value = {
      name: ''
    }
    //清空表单验证状态
    if (deptFormRef.value) {
      deptFormRef.value.resetFields();
    }
  }
  // 编辑部门
  const editDept = async (id) => {
    //清空表单验证状态
    if (deptFormRef.value) {
      deptFormRef.value.resetFields();
    }
    dialogFormVisible.value = true;
    formTitle.value = '编辑部门';
    const result = await queryByIdApi(id);
    if (result.code == 1) {
      dept.value = result.data;
    } else {
      ElMessage.error(result.msg);
    }
  }

  // 表单验证规则
  const rules = ref({
  name: [
      { required: true, message: '部门名称是必填项', trigger: 'blur' },
      { min: 2, max: 10, message: '部门名称长度必须在2到10个字符之间', trigger: 'blur' },
    ]
  })

  // 删除部门
const deleteDept = async (id) => {
  ElMessageBox.confirm(
    '您确定要删除该部门吗?',
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning',
    }
  ).then(async () => {
    // 1. 等待删除接口执行完毕并拿到结果
    const result = await deleteByIdApi(id);
    
    // 2. 判断后端返回的状态码是否成功
    if (result.code === 1) {
      ElMessage({
        type: 'success',
        message: '删除部门完成',
      })
      // 3. 关键：重新查询列表，刷新页面表格数据！
      search();
    } else {
      ElMessage.error(result.msg || '删除失败');
    }
  }).catch(() => {
    ElMessage({
      type: 'info',
      message: '取消删除部门',
    })
  })
}

const deptList = ref([]);
const dialogFormVisible = ref(false);
const dept = ref({
  name: ''
})
const formTitle = ref('');
const deptFormRef = ref()

</script>

<template>
  <h3>部门管理</h3>
  <div class="dept">
    <el-button type="primary" @click="addDept">
      + 新增部门
    </el-button>
  </div>

  <div class="dept">
    <el-table :data="deptList" border style="width: 100%">
      <el-table-column type="index" label="序号" width="80" />
      <el-table-column prop="name" label="部门名称" width= "250" />
      <el-table-column prop="updateTime" label="最后操作时间" width= "300" />
      <el-table-column label="操作">  
        <template #default="scope">
        <el-button size="small" type="primary" @click="editDept(scope.row.id)">
          <el-icon><EditPen /></el-icon>
          编辑
        </el-button>
        <el-button size="small" type="danger" @click="deleteDept(scope.row.id)">
          <el-icon><Delete /></el-icon>
          删除
        </el-button>
      </template>
      </el-table-column> 
    </el-table>
  </div>

  <!-- 新增部门对话框 -->
   <el-dialog v-model="dialogFormVisible" :title="formTitle" width="500">
    <el-form :model="dept" :rules="rules" ref="deptFormRef">
      <el-form-item label="部门名称" label-width= "80px" prop="name">
        <el-input v-model="dept.name"/>
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogFormVisible = false">
          取消
        </el-button>
        <el-button type="primary" @click="saveDept">
          确认
        </el-button>
      </div>
    </template>
  </el-dialog>

  <!-- 删除部门弹窗 -->
  


</template>

<style scoped>
.dept {
  width: 80%;
  margin-top: 20px;
}

</style>
