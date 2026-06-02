import React from "react";

export default function Memories() {
  return (
    <div className="relative min-h-screen w-full overflow-hidden bg-black text-white">
      {/* Background Spotlights */}
      <div className="absolute inset-0 bg-[url('https://images.unsplash.com/photo-1521334884684-d80222895322?auto=format&fit=crop&w=1400&q=80')] bg-cover bg-center opacity-40" />

      {/* Foreground Content */}
      <div className="relative z-10 flex flex-col items-center justify-center pt-24 px-6 text-center">
        <h1 className="text-6xl md:text-8xl font-bold tracking-tight">THEATRON MEMORIES</h1>
        <p className="mt-4 text-lg text-gray-300 max-w-xl">
          THIS IS THEATRON
        </p>

        {/* Collage Section */}
        <div className="relative mt-16 w-full max-w-5xl mx-auto">
          {/* Main Center Image */}
          <img
            src="https://images.unsplash.com/photo-1508609349937-5ec4ae374ebf?auto=format&fit=crop&w=800&q=80"
            className="w-96 h-auto mx-auto rounded-md shadow-xl"
          />

          {/* Left Overlay */}
          <img
            src="https://images.unsplash.com/photo-1485562193535-88fcbcb066b1?auto=format&fit=crop&w=600&q=80"
            className="absolute left-0 top-1/2 w-56 -translate-y-1/2 rounded-md shadow-lg rotate-[-4deg]"
          />

          {/* Right Overlay */}
          <img
            src="https://images.unsplash.com/photo-1472653431158-6364773b2a56?auto=format&fit=crop&w=600&q=80"
            className="absolute right-0 top-1/3 w-64 rounded-md shadow-lg rotate-[3deg]"
          />

          {/* Bottom Image */}
          <img
            src="https://images.unsplash.com/photo-1484820544315-4fad5a0f5b7f?auto=format&fit=crop&w=800&q=80"
            className="absolute left-1/2 bottom-[-4rem] -translate-x-1/2 w-80 rounded-md shadow-lg rotate-[2deg]"
          />
        </div>
      </div>
    </div>
  );
}