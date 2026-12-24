// axios 객체 생성
// 백앤드랑 연결 통로 개통
import { api } from '@/api/api'
import type { Member } from '@/types/member'

// 멤버 목록 전체 가져오기
// GET - /api/members
export const fetchMembers = async () => {
  const response = await api.get<Member[]>('/members')
  return response.data
}
// 멤버 추가하기
// POST - /api/members
export const createMember = async (name: string, email: string) => {
  await api.post('/members', { name: name, email: email })
}

// 삭제: DELETE /api/members/1
export const deleteMember = async (id: number) => {
  await api.delete(`/members/${id}`)
}
