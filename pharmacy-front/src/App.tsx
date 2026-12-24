import { Routes, Route, useNavigate } from 'react-router-dom'
import { Button } from '@/components/ui/button'
import Home from '@/pages/Home'
import Members from '@/pages/Members'

function App() {
  const navigate = useNavigate()

  return (
    <div>
      <header className="sticky top-0 z-10 flex items-center gap-4 bg-black px-6 py-3 text-white">
        <span className="text-lg font-bold">Pharmacy</span>
        <nav className="flex gap-1">
          <Button variant="ghost" onClick={() => navigate('/')}>
            Home
          </Button>
          <Button variant="ghost" onClick={() => navigate('/members')}>
            Members
          </Button>
        </nav>
      </header>

      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/members" element={<Members />} />
        <Route
          path="*"
          element={<div className="p-6">페이지를 찾을 수 없습니다.</div>}
        />
      </Routes>
    </div>
  )
}

export default App
