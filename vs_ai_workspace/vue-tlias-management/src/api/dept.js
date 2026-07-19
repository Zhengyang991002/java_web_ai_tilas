import request from '@/utils/request'

//部门列表查询
export const queryAllApi = () => {
    return request.get('/depts')
}

//添加部门
export const addApi = (dept) => {
    return request.post('/depts', dept)
}

//根据ID查询
export const queryByIdApi = (id) => {
    return request.get(`/depts/${id}`)
}

//修改部门
export const updateApi = (dept) => {
    return request.put('/depts', dept)
}

//删除部门
export const deleteByIdApi = (id) => {
    return request.delete(`/depts?id=${id}`)
}