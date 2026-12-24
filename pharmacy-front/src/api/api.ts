import axios from 'axios'
// 자바의 RestClient -> Bean 생성
export const api = axios.create({
  baseURL: '/api', // 모든 요청에 붙는다.
  timeout: 5000, // 5초 동안 기다려서 응답 없으면 오류
})
