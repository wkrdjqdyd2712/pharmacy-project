import { useState } from 'react'
import { Search } from 'lucide-react'
import PharmacyCard from '@/components/PharmacyCard'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
// import { samplePharmacies } from '@/data/sampleData'
import type { Pharmacy } from '@/types/pharmacy'
import { fetchPharmacies } from '@/api/pharmacy-api'
function Home() {
  // 카카오 주소검색으로 받은 결과
  const [address, setAddress] = useState('')
  const [pharmacies, setPharmacies] = useState<Pharmacy[]>([])

  const handleSearch = async () => {
    const result = await fetchPharmacies(address)
    setPharmacies(result)
  }

  function handleAddressClick() {
    const postcode = new kakao.Postcode({
      oncomplete: (data) => {
        setAddress(data.address)
      },
    })
    postcode.open()
  }

  return (
    <div className="mx-auto max-w-3xl space-y-6 p-6">
      <h1 className="text-2xl font-bold">Pharmacy Recommendation</h1>
      <p>주소를 입력하시면 가까운 약국을 최대 3곳 추천드립니다.</p>

      <div className="flex gap-2">
        <Input
          value={address}
          onClick={handleAddressClick}
          placeholder="클릭해서 주소를 검색하세요."
          readOnly
        />
        <Button onClick={handleSearch} disabled={address === ''}>
          <Search />
          검색
        </Button>
      </div>

      <div className="space-y-4">
        {pharmacies.map((pharmacy) => (
          <PharmacyCard
            key={pharmacy.directionURL + pharmacy.placeName}
            pharmacy={pharmacy}
          />
        ))}
      </div>

      <div className="grid grid-cols-2 gap-4">
        <img src="/images/map.png" alt="map" />
        <img src="/images/road.png" alt="road" />
      </div>
    </div>
  )
}
export default Home
