import request from '@/utils/request'

//员工列表查询
export const queryPageApi = (name, gender, begin, end, page, pageSize) => {
    return request.get(`/emps?name=${name}&gender=${gender}&begin=${begin}&end=${end}&page=${page}&pageSize=${pageSize}`)
}

//添加员工
export const addApi = (emp) => {
    return request.post('/emps', emp)
}


//根据ID查询
export const queryByIdApi = (id) => {
    return request.get(`/emps/${id}`)
}

//修改员工
export const updateApi = (emp) => {
    return request.put('/emps', emp)
}

//删除部门
export const deleteByIdsApi = (ids) => {
    return request.delete(`/emps?ids=${ids}`)
}
