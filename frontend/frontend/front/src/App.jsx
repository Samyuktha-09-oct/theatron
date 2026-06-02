import React from "react";
import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import Navbar from "./components/Navbar.jsx";
import Home from "./components/Home.jsx";
import Domains from "./components/Domains.jsx";
import Events from "./components/Events.jsx";
import Play from "./components/Play";
import Memories from "./components/Memories";
import About from "./components/About";
import Contact from "./components/Contact";
import Login from "./components/Login.jsx";
import Register from "./components/Register.jsx";
import ProtectedRoute from "./components/ProtectedRoute.jsx";
import { AuthProvider } from "./context/AuthContext.jsx";

// Temporary error boundary for debugging
function ErrorBoundary({ children }) {
  const [hasError, setHasError] = React.useState(false);
  
  React.useEffect(() => {
    const handleError = (error) => {
      setHasError(true);
    };
    
    window.addEventListener('error', handleError);
    return () => window.removeEventListener('error', handleError);
  }, []);

  if (hasError) {
    return <div className="p-4 text-red-500">Error loading component</div>;
  }

  return children;
}

function App() {
  return (
    <AuthProvider>
      <Router>
        <Navbar />
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/login" element={<Login />} />
          <Route path="/register" element={<Register />} />
          <Route path="/domains" element={<Domains />} />
          <Route path="/events" element={<Events />} />
          <Route path="/play" element={<ErrorBoundary><ProtectedRoute><Play /></ProtectedRoute></ErrorBoundary>} />
          <Route path="/memories" element={<ErrorBoundary><Memories /></ErrorBoundary>} />
          <Route path="/about" element={<ErrorBoundary><About /></ErrorBoundary>} />
          <Route path="/contact" element={<ErrorBoundary><Contact /></ErrorBoundary>} />
        </Routes>
      </Router>
    </AuthProvider>
  );
}

export default App;