import request from '@/utils/request'

export const loginApi = (loginInfo) => {
    return request.post('/login', loginInfo)
}