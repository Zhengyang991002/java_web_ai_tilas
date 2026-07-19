<script setup>
import { ref, watch, onMounted} from 'vue';
import { queryPageApi, addApi, queryByIdApi, updateApi, deleteByIdsApi} from '@/api/emp'
import { queryAllApi as queryAllDeptApi} from '@/api/dept'
import { ElMessage, ElMessageBox } from 'element-plus'
//查询参数
const empQuery = ref({
  name: '',
  gender: '',
  date: [],
  begin: '',
  end: ''
})
//日期时间选择器
const size = ref('default')
const shortcuts = [
  {
    text: 'Last week',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 7)
      return [start, end]
    },
  },
  {
    text: 'Last month',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 30)
      return [start, end]
    },
  },
  {
    text: 'Last 3 months',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 90)
      return [start, end]
    },
  },
]

// 查询按钮
const search = async () => {
  const result = await queryPageApi(empQuery.value.name, empQuery.value.gender, empQuery.value.begin, empQuery.value.end, currentPage.value, pageSize.value);
  if (result.code) {
    empList.value = result.data.rows;
    total.value = result.data.total;
  }
}

//清空按钮

const clear = () => {
  empQuery.value = {
    name: '',
    gender: '',
    date: [],
    begin: '',
    end: ''
  };
  search();
}

//部门列表数据
const deptList = ref([])
//初始化部门列表
const queryAllDept = async () => {
  const result = await queryAllDeptApi();
  if (result.code) {
    deptList.value = result.data;
  }
}

onMounted(() => {
  queryAllDept();
  search();
  getToken();
})

//事件监听：empQuery.value.date

watch(() => empQuery.value.date, (newValue, oldValue) => {
  if (newValue && newValue.length == 2) {
    empQuery.value.begin = newValue[0];
    empQuery.value.end = newValue[1];
  } else if (newValue && newValue.length == 0) {
    empQuery.value.begin = '';
    empQuery.value.end = '';
  }
})

//pagination 
const currentPage = ref(1)
const pageSize = ref(10)
const background = ref(true)
const total = ref(0)

//分页
const handleSizeChange = (val) => {
  search();
}

//当前页
const handleCurrentChange = (val) => {
  search();
}

//员工表格数据
const empList = ref([])

//性别列表数据
const genders = ref([{ name: '男', value: 1 }, { name: '女', value: 2 }])

//职位列表数据
const jobs = ref([{ name: '班主任', value: 1 },{ name: '讲师', value: 2 },{ name: '学工主管', value: 3 },{ name: '教研主管', value: 4 },{ name: '咨询师', value: 5 },{ name: '其他', value: 6 }])

//新增/修改表单
const employee = ref({
  username: '',
  name: '',
  gender: '',
  phone: '',
  job: '',
  salary: '',
  deptId: '',
  entryDate: '',
  image: '',
  exprList: []
})

// 控制弹窗
const dialogVisible = ref(false)
const dialogTitle = ref('新增员工')

//添加员工
const addEmp = () => { 
  dialogVisible.value = true;
  dialogTitle.value = '新增员工'; 
  employee.value = { 
    username: '',
    name: '',
    gender: '',
    phone: '',
    job: '',
    salary: '',
    deptId: '',
    entryDate: '',
    image: '',
    exprList: []
  }
  //清空表单验证状态
  if (employeeFormRef.value) {
    employeeFormRef.value.resetFields();
  }
}

//文件上传
// 图片上传成功后触发
const handleAvatarSuccess = (response) => {
  console.log(response);
  employee.value.image = response.data;
}
// 文件上传之前触发
const beforeAvatarUpload = (rawFile) => {
  if (rawFile.type !== 'image/jpeg' && rawFile.type !== 'image/png') {
    ElMessage.error('只支持上传图片')
    return false
  } else if (rawFile.size / 1024 / 1024 > 10) {
    ElMessage.error('只能上传10M以内图片')
    return false
  }
  return true
}

// 添加工作经历

const addExpr = () => { 
  employee.value.exprList.push({
    company: '',
    job: '',
    begin: '',
    end: '',
    time: []
  })
}

// 删除工作经历
const delExprItem = (index) => { 
  employee.value.exprList.splice(index, 1)
}

// 工作经历时间(time)数据绑定
watch(
  () => employee.value.exprList,
  (newList) => {
    if (!newList) return;
    
    newList.forEach((expr) => {
      // 判断 time 是否有值（el-date-picker 清空时 time 可能会变成 null 或空数组）
      if (expr.time && expr.time.length === 2) {
        expr.begin = expr.time[0];
        expr.end = expr.time[1];
      } else {
        expr.begin = '';
        expr.end = '';
      }
    });
  },
  { deep: true } // 关键：必须开启深度监听
);

// 保存员工信息
const save = async () => {
  if (!employeeFormRef.value) return;
    employeeFormRef.value.validate(async (valid) => {
      if (valid) {
        let result;
        if (employee.value.id) {
          result = await updateApi(employee.value);
        } else {
          result = await addApi(employee.value);
        }
        if (result.code) {
          ElMessage.success('保存成功');
          dialogVisible.value = false;
          search();
        } else {
          ElMessage.error(result.msg);
        }
      } else {
      ElMessage.error('表单验证失败');
      } 
    });
}

//表单校验规则
const rules = ref({
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 2, max: 20, message: '用户名长度应在2到20个字符之间', trigger: 'blur' }
  ],
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' },
    { min: 2, max: 10, message: '姓名长度应在2到10个字符之间', trigger: 'blur' }
  ],
  gender: [
    { required: true, message: '请选择性别', trigger: 'change' }
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入有效的手机号', trigger: 'blur' }
  ]
});

const employeeFormRef = ref();

// 查询回显
const edit = async (id) => { 
  const result = await queryByIdApi(id);
  if (result.code) { 
    dialogVisible.value = true;
    dialogTitle.value = '修改员工';
    employee.value = result.data;
    if (employee.value.exprList) { 
      employee.value.exprList.forEach((expr) => { 
        expr.time = [expr.begin, expr.end];
      });
    }
  } else {
    ElMessage.error(result.msg);
  }
}

// 删除单个员工
const deleteById = async (id) => { 
  ElMessageBox.confirm(
    '您确定要删除该员工吗?',
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning',
    }
  ).then(async () => {
    // 1. 等待删除接口执行完毕并拿到结果
    const result = await deleteByIdsApi(id);
    
    // 2. 判断后端返回的状态码是否成功
    if (result.code === 1) {
      ElMessage({
        type: 'success',
        message: '删除员工完成',
      })
      // 3. 关键：重新查询列表，刷新页面表格数据！
      search();
    } else {
      ElMessage.error(result.msg || '删除失败');
    }
  }).catch(() => {
    ElMessage({
      type: 'info',
      message: '取消删除员工',
    })
  })
}

const delIds = ref([])

// selection: 选中的行数据
const handleSelectionChange = (selection) => {
  delIds.value = selection.map((emp) => emp.id);
}

const deleteEmpByIds = async () => { 
  if (!delIds.value || delIds.value.length === 0) {
    ElMessage.error('请选择要删除的员工');
  } else { 
    ElMessageBox.confirm(
    '您确定要删除这些员工吗?',
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning',
    }).then(async () => {
      // 1. 等待删除接口执行完毕并拿到结果
      const result = await deleteByIdsApi(delIds.value);
      // 2. 判断后端返回的状态码是否成功
      if (result.code === 1) {
        ElMessage({
          type: 'success',
          message: '删除员工完成',
        })
        // 3. 关键：重新查询列表，刷新页面表格数据！
        search();
      } else {
        ElMessage.error(result.msg || '删除失败');
      }
    }).catch(() => {
      ElMessage({
        type: 'info',
        message: '取消删除员工',
      })
    })
    }
}

// token
const token = ref('');

const getToken = () => { 
  const LoginInfo = JSON.parse(localStorage.getItem('LoginInfo'));
  if (LoginInfo && LoginInfo.token) { 
    token.value = LoginInfo.token;
  }
}



</script>

<template>
  <h3 id = container>员工管理</h3>
   <div id = container>
    <el-form :inline="true" :model="empQuery">
      <el-form-item label="姓名">
        <el-input v-model="empQuery.name" placeholder="请输入员工姓名"/>
      </el-form-item>
      <el-form-item label="性别" style = "width: 200px;">
        <el-select
          v-model="empQuery.gender"
          placeholder="请选择"
        >
          <el-option label="男" value="1" />
          <el-option label="女" value="2" />
        </el-select>
      </el-form-item>
      <el-form-item label="入职时间">
        <el-date-picker
          v-model="empQuery.date"
          type="daterange"
          unlink-panels
          range-separator="到"
          value-format="YYYY-MM-DD"
          start-placeholder="开始时间"
          end-placeholder="结束时间"
          :shortcuts="shortcuts"
          :size="size"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="search">查询</el-button>
      </el-form-item>
      <el-form-item>
        <el-button type="info" @click="clear">清空</el-button>
      </el-form-item>
    </el-form>
   </div>
   <!-- 新增员工和批量删除按钮 -->
   <div id = button>
    <el-button type="primary" @click="addEmp">
      + 新增员工
    </el-button>
    <el-button type="danger" @click="deleteEmpByIds">
      - 批量删除
    </el-button>
  </div>

  <!-- 员工table -->

  <div id =container>
    <el-table :data="empList" border style="width: 100%" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column prop="name" label="姓名" width="120" align="center" />
        <el-table-column prop="gender" label="性别" width="100" align="center"> 
          <template #default="scope">
            <span v-if="scope.row.gender === 1">男</span>
            <span v-else-if="scope.row.gender === 2">女</span>
            <span v-else>未知</span>
          </template>
        </el-table-column>
        <el-table-column prop="image" label="头像" align="center"> 
           <template #default="scope">
            <el-image
              style="width: 50px"
              :src="scope.row.image"
              fit="cover"
            />
            </template>
        </el-table-column>
        <el-table-column prop="deptName" label="所属部门" width="120" align="center"/>
        <el-table-column prop="job" label="职位" width="120" align="center">
          <template #default="scope">
            <span v-if="scope.row.job === 1">班主任</span>
            <span v-else-if="scope.row.job === 2">讲师</span>
            <span v-else-if="scope.row.job === 3">学工主管</span>
            <span v-else-if="scope.row.job === 4">教研主管</span>
            <span v-else-if="scope.row.job === 5">咨询师</span>
            <span v-else>其他</span>
          </template>
        </el-table-column>
        <el-table-column prop="entryDate" label="入职日期" align="center" />
        <el-table-column prop="updateTime" label="最后操作时间" align="center"/>
        <el-table-column label="操作">  
          <template #default="scope">
            <el-button size="small" type="primary" @click="edit(scope.row.id)">
              <el-icon><EditPen /></el-icon>
              编辑
            </el-button>
            <el-button size="small" type="danger" @click="deleteById(scope.row.id)">
              <el-icon><Delete /></el-icon>
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
  </div>

  <!-- 分页条 -->
  <div id = container>
    <el-pagination
      v-model:current-page="currentPage"
      v-model:page-size="pageSize"
      :page-sizes="[5, 10, 20, 50, 100]"
      :background="background"
      layout="total, sizes, prev, pager, next, jumper"
      :total="total"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
    />
  </div>

  <!-- 新增/修改员工的对话框 -->
  <div id = container> 
    <el-dialog v-model="dialogVisible" :title="dialogTitle">
      <el-form :model="employee" label-width="80px" :rules="rules" ref="employeeFormRef">
        <!-- 基本信息 -->
        <!-- 第一行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="用户名" prop = "username">
              <el-input v-model="employee.username" placeholder="请输入员工用户名，2-20个字"></el-input>
            </el-form-item>
          </el-col>
          
          <el-col :span="12">
            <el-form-item label="姓名" prop = "name">
              <el-input v-model="employee.name" placeholder="请输入员工姓名，2-10个字"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第二行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="性别" prop = "gender">
              <el-select v-model="employee.gender" placeholder="请选择性别" style="width: 100%;">
                <el-option 
                v-for = "item in genders" :key="item.value" :label="item.name" :value="item.value"></el-option>
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="手机号" prop = "phone">
              <el-input v-model="employee.phone" placeholder="请输入员工手机号"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第三行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="职位">
              <el-select v-model="employee.job" placeholder="请选择职位" style="width: 100%;">
                <el-option v-for = "item in jobs" :key="item.value" :label="item.name" :value="item.value"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="薪资">
              <el-input v-model="employee.salary" placeholder="请输入员工薪资"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第四行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="所属部门">
              <el-select v-model="employee.deptId" placeholder="请选择部门" style="width: 100%;">
                <el-option v-for="item in deptList" :key="item.id" :label="item.name" :value="item.id">
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="入职日期">
              <el-date-picker v-model="employee.entryDate" type="date" style="width: 100%;" placeholder="选择日期" format="YYYY-MM-DD" value-format="YYYY-MM-DD"></el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第五行 -->
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="头像">
              <el-upload
                class="avatar-uploader"
                :headers="{'token': token}"
                action="/api/upload"
                :show-file-list="false"
                :on-success="handleAvatarSuccess"
                :before-upload="beforeAvatarUpload"
                >
                <img v-if="employee.image" :src="employee.image" class="avatar" />
                <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
              </el-upload>
            </el-form-item>
          </el-col>
        </el-row>
        

        <!-- 工作经历 -->
        <!-- 第六行 -->
        <el-row :gutter="10">
          <el-col :span="24">
            <el-form-item label="工作经历">
              <el-button type="success" size="small" @click="addExpr">+ 添加工作经历</el-button>
            </el-form-item>
          </el-col>
        </el-row>
        
        <!-- 第七行 ...  工作经历 -->
        <el-row :gutter="3" v-for="(expr, index) in employee.exprList">
          <el-col :span="10">
            <el-form-item size="small" label="时间" label-width="80px">
              <el-date-picker type="daterange" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" format="YYYY-MM-DD" value-format="YYYY-MM-DD"  v-model="expr.time">
              </el-date-picker>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item size="small" label="公司" label-width="60px">
              <el-input placeholder="请输入公司名称" v-model="expr.company"></el-input>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item size="small" label="职位" label-width="60px">
              <el-input placeholder="请输入职位" v-model="expr.job"></el-input>
            </el-form-item>
          </el-col>

          <el-col :span="2">
            <el-form-item size="small" label-width="0px">
              <el-button type="danger" @click="delExprItem(index)">- 删除</el-button>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      
      <!-- 底部按钮 -->
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="save">保存</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
  




</template>

<style scoped>
#container{
  margin-top: 10px;
  margin-bottom: 10px;
}

#button{
  margin-bottom: 30px;
}

.avatar {
  height: 40px;
}
.avatar-uploader .avatar {
  width: 78px;
  height: 78px;
  display: block;
}
.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.el-icon.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 78px;
  height: 78px;
  text-align: center;
  border-radius: 10px;
  /* 添加灰色的虚线边框 */
  border: 1px dashed var(--el-border-color);
}


</style>