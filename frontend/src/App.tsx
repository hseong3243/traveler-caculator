import { Routes, Route } from 'react-router-dom';
import LandingPage from './pages/LandingPage';
import CreateTripPage from './pages/CreateTripPage';

function App() {
  return (
    <Routes>
      <Route path="/" element={<LandingPage />} />
      <Route path="/create-trip" element={<CreateTripPage />} />
    </Routes>
  );
}

export default App;
