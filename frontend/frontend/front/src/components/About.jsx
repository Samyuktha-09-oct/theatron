import React from "react";
import { Users, Heart, Sparkles, Trophy } from "lucide-react";

export default function About() {
  return (
    <div className="min-h-screen bg-black text-white pt-24 pb-16 px-6 md:px-20">
      {/* Header Section */}
      <div className="text-center mb-16">
        <h1 className="text-4xl md:text-6xl font-bold bg-gradient-to-r from-red-600 via-yellow-500 to-red-600 text-transparent bg-clip-text">
          We Are Theatron
        </h1>
        <p className="mt-4 text-lg text-gray-300 max-w-3xl mx-auto leading-relaxed">
          The official Theatre & Drama Club of CEG, Anna University.  
          We are storytellers, dreamers, creators — turning scripts into reality, emotions into expression, and stages into worlds.
        </p>
      </div>

      {/* Mission Section */}
      <div className="max-w-5xl mx-auto grid md:grid-cols-2 gap-12 items-center mb-24">
        <div>
          <h2 className="text-3xl font-semibold mb-4">Our Journey</h2>
          <p className="text-gray-300 leading-relaxed">
            Since our inception, Theatron has stood as a home for artistic expression. 
            From classical plays to modern scripts, from mime to musicals — we embrace every form of storytelling.  
            We believe that theatre is not just performance — it's emotion, discipline, teamwork, and identity.
          </p>
        </div>

        <div className="bg-gradient-to-br from-zinc-900 to-zinc-800 p-8 rounded-2xl shadow-2xl border border-zinc-700">
          <h3 className="text-xl font-semibold mb-4 flex items-center gap-2">
            <Sparkles size={22} className="text-yellow-400" /> What We Stand For
          </h3>
          <ul className="space-y-3 text-gray-300">
            <li>🎭 Creative Freedom & Expression</li>
            <li>🤝 Collaboration over Competition</li>
            <li>🔥 Passion that drives Excellence</li>
            <li>🌟 Bringing Art to Campus Culture</li>
          </ul>
        </div>
      </div>

      {/* Values / Milestones Section */}
      <div className="max-w-6xl mx-auto mb-24">
        <h2 className="text-center text-3xl font-semibold mb-10">What Makes Us, Us</h2>

        <div className="grid md:grid-cols-3 gap-8 text-center">
          <div className="p-8 bg-zinc-900 rounded-xl border border-zinc-700 hover:border-red-600 transition">
            <Users size={40} className="mx-auto mb-4 text-red-500" />
            <h3 className="text-xl font-semibold mb-2">Community</h3>
            <p className="text-gray-400">We are a family, built on trust, respect & creativity.</p>
          </div>

          <div className="p-8 bg-zinc-900 rounded-xl border border-zinc-700 hover:border-yellow-500 transition">
            <Heart size={40} className="mx-auto mb-4 text-yellow-400" />
            <h3 className="text-xl font-semibold mb-2">Passion</h3>
            <p className="text-gray-400">Every performance is crafted with love and emotion.</p>
          </div>

          <div className="p-8 bg-zinc-900 rounded-xl border border-zinc-700 hover:border-orange-500 transition">
            <Trophy size={40} className="mx-auto mb-4 text-orange-400" />
            <h3 className="text-xl font-semibold mb-2">Excellence</h3>
            <p className="text-gray-400">We strive to make every act unforgettable.</p>
          </div>
        </div>
      </div>

      {/* Footer Statement */}
      <div className="text-center max-w-3xl mx-auto">
        <p className="text-xl text-gray-300 leading-relaxed">
          Whether you are a performer, writer, director, designer, or simply someone who loves the stage —  
          **There is a place for you in Theatron.**  
        </p>
        <p className="mt-6 text-2xl font-semibold text-red-400">
          Welcome to the stage. The spotlight is yours.
        </p>
      </div>
    </div>
  );
}
