import React from "react";
import logo from "../assets/logo.jpeg";

function Home() {
  const handleImageError = (e) => {
    e.target.style.display = 'none';
  };

  return (
    <div className="min-h-screen bg-black flex flex-col items-center justify-center p-6">
      <img 
        src={logo} 
        alt="Theatron Logo" 
        className="max-w-xs md:max-w-sm lg:max-w-md xl:max-w-lg w-full h-auto"
        onError={handleImageError}
      />
    </div>
  );
}

export default Home;