import { useState } from 'react'
import { Search } from 'lucide-react'
import PharmacyCard from '@/components/PharmacyCard'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { samplePharmacies } from '@/data/sampleData'
import type { Pharmacy } from '@/types/pharmacy'

function App() {
  const [pharmacies, setPharmacies] = useState<Pharmacy[]>([])

  const handleSearch = () => {
    setPharmacies(samplePharmacies)
  }

  return (
    <div className="mx-auto max-w-3xl space-y-6 p-6">
      <h1 className="text-2xl font-bold">Pharmacy Recommendation</h1>
      <p>주소를 입력하시면 가까운 약국을 최대 3곳 추천드립니다.</p>

      <div className="flex gap-2">
        <Input placeholder="클릭해서 주소를 검색하세요." readOnly />
        <Button onClick={handleSearch}>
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

export default App
