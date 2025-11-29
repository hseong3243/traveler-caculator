import './App.css'

function App() {
  const handleCreateTrip = () => {
    console.log('여행 생성하기 클릭');
    // TODO: 여행 생성 페이지로 이동
  };

  return (
    <div className="landing-page">
      <header className="landing-header">
        <h1 className="app-title">여행자의 계산기</h1>
      </header>

      <main className="landing-content">
        <button
          className="create-trip-button"
          onClick={handleCreateTrip}
        >
          여행 생성하기
        </button>
      </main>

      <footer />
    </div>
  );
}

export default App;
