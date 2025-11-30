import { Routes, Route } from 'react-router-dom';
import LandingPage from './pages/LandingPage';
import CreateTripPage from './pages/CreateTripPage';
import TripDetailPage from './pages/TripDetailPage';

function App() {
  return (
    <Routes>
      <Route path="/" element={<LandingPage />} />
      <Route path="/create-trip" element={<CreateTripPage />} />
      <Route path="/trips/:tripId" element={<TripDetailPage />} />
    </Routes>
  );
}

export default App;
