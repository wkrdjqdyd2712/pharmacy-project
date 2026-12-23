import { Camera, MapPin, Navigation, Phone } from 'lucide-react'
import { Button } from '@/components/ui/button'
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card'
import type { Pharmacy } from '@/types/pharmacy'

type PharmacyCardProps = {
  pharmacy: Pharmacy
}

function PharmacyCard({ pharmacy }: PharmacyCardProps) {
  return (
    <Card>
      <CardHeader>
        <CardTitle className="flex justify-between">
          <span>{pharmacy.placeName}</span>
          <span className="text-blue-600">{pharmacy.distance}</span>
        </CardTitle>
      </CardHeader>

      <CardContent className="space-y-2">
        <p className="flex items-center gap-2">
          <MapPin size={16} />
          {pharmacy.addressName}
        </p>
        <p className="flex items-center gap-2">
          <Phone size={16} />
          {pharmacy.phone || '전화번호 없음'}
        </p>

        <div className="flex gap-2 pt-2">
          <Button onClick={() => window.open(pharmacy.directionURL)}>
            <Navigation />
            길안내
          </Button>
          <Button
            variant="outline"
            onClick={() => window.open(pharmacy.loadViewURL)}
          >
            <Camera />
            로드뷰
          </Button>
        </div>
      </CardContent>
    </Card>
  )
}

export default PharmacyCard
