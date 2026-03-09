import request from '@/utils/request'

export function submitReview(data) {
  return request({
    url: '/review/submit',
    method: 'post',
    data
  })
}

export function getReviewList(params) {
  return request({
    url: '/review/list',
    method: 'get',
    params
  })
}






