import { useState, type SubmitEvent } from 'react'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import type { Member } from '@/types/member'
import { fetchMembers, createMember, deleteMember } from '@/api/member-api'
// 가짜 데이터
//const sampleMembers: Member[] = [
//  { id: 1, name: '홍길동', email: 'hong@test.com' },
//  { id: 2, name: '김영희', email: 'kim@test.com' },
//]

function Members() {
  const [members, setMembers] = useState<Member[]>([])
  const [name, setName] = useState('')
  const [email, setEmail] = useState('')

  // 전체 목록
  const handleList = async () => {
    // api 요청
    const result = await fetchMembers()
    setMembers(result)
  }

  // 추가
  const handleAdd = async (e: SubmitEvent<HTMLFormElement>) => {
    e.preventDefault() // 새로고침 막기
    // const newMember: Member = { id: Date.now(), name: name, email: email }
    //setMembers([...members, newMember])
    await createMember(name, email)
    setName('')
    setEmail('')
    await handleList
  }

  // 삭제
  const handleDelete = async (id: number) => {
    //const remainMembers = members.filter((member) => member.id !== id)
    await deleteMember(id)
    //setMembers(remainMembers)
    await handleList
  }

  return (
    <div className="mx-auto max-w-xl space-y-4 p-6">
      <h1 className="text-2xl font-bold">REST API Test</h1>

      <form onSubmit={handleAdd} className="flex gap-2">
        <Input
          value={name}
          onChange={(e) => setName(e.target.value)}
          placeholder="이름"
        />
        <Input
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          placeholder="이메일"
        />
        <Button type="submit" disabled={name === '' || email === ''}>
          추가
        </Button>
        <Button type="button" variant="outline" onClick={handleList}>
          목록
        </Button>
      </form>

      {members.map((member) => (
        <div
          key={member.id}
          className="flex items-center justify-between border-b py-2"
        >
          <span>
            {member.id}. {member.name} ({member.email})
          </span>
          <Button variant="outline" onClick={() => handleDelete(member.id)}>
            삭제
          </Button>
        </div>
      ))}
    </div>
  )
}

export default Members
