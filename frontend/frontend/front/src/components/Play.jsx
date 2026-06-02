import React, { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import {
  ArrowLeft,
  Ticket,
  Calendar,
  Clock,
  Loader,
  RefreshCw,
} from "lucide-react";
import { useAuth } from "../context/AuthContext";

const Play = () => {
  const { user, token, isAuthenticated } = useAuth();
  const navigate = useNavigate();
  const [plays, setPlays] = useState([]);
  const [selectedPlay, setSelectedPlay] = useState(null);
  const [performances, setPerformances] = useState([]);
  const [selectedPerformance, setSelectedPerformance] = useState(null);
  const [seats, setSeats] = useState([]);
  const [selectedSeats, setSelectedSeats] = useState([]);
  const [ticketType, setTicketType] = useState("ANNA_UNIVERSITY");
  const [bookingConfirmed, setBookingConfirmed] = useState(false);
  const [loading, setLoading] = useState(true);
  const [loadingSeats, setLoadingSeats] = useState(false);
  const [booking, setBooking] = useState(false);
  const [lastRefresh, setLastRefresh] = useState(null);

  const API_BASE_URL = "http://localhost:8080/api";

  // Fetch plays
  useEffect(() => {
    const fetchPlays = async () => {
      try {
        const response = await fetch(`${API_BASE_URL}/plays`);

        if (!response.ok) {
          throw new Error(`HTTP error! status: ${response.status}`);
        }

        const data = await response.json();
        setPlays(data);
      } catch (error) {
        const testPlays = [
          {
            id: 1,
            title: "Outlier",
            description:
              "A gripping play about human emotions and boundaries.",
            imageUrl: "",
            duration: "1 Hour",
            genre: "Drama",
            basePrice: 200,
          },
          {
            id: 2,
            title: "Ulle Veliya",
            description:
              "A lighthearted Tamil play full of humor and warmth.",
            imageUrl: "",
            duration: "1 Hour",
            genre: "Comedy",
            basePrice: 200,
          },
        ];

        setPlays(testPlays);
      } finally {
        setLoading(false);
      }
    };

    fetchPlays();
  }, []);

  // Fetch performances
  useEffect(() => {
    if (selectedPlay) {
      const fetchPerformances = async () => {
        try {
          const response = await fetch(
            `${API_BASE_URL}/plays/${selectedPlay.id}/performances`
          );

          if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
          }

          const data = await response.json();

          setPerformances(data);

          if (data.length > 0) {
            setSelectedPerformance(data[0]);
          } else {
            const testPerformance = {
              id: 1,
              playId: selectedPlay.id,
              playTitle: selectedPlay.title,
              performanceDate: "2025-10-23",
              performanceTime: "18:00:00",
              totalSeats: 300,
              availableSeats: 300,
            };

            setPerformances([testPerformance]);
            setSelectedPerformance(testPerformance);
          }
        } catch (error) {
          const testPerformance = {
            id: 1,
            playId: selectedPlay.id,
            playTitle: selectedPlay.title,
            performanceDate: "2025-10-23",
            performanceTime: "18:00:00",
            totalSeats: 300,
            availableSeats: 300,
          };

          setPerformances([testPerformance]);
          setSelectedPerformance(testPerformance);
        }
      };

      fetchPerformances();
    }
  }, [selectedPlay]);

  // Fetch seats
  const fetchSeatsFromAPI = async (performanceId) => {
    setLoadingSeats(true);

    try {
      const timestamp = new Date().getTime();

      const response = await fetch(
        `${API_BASE_URL}/seats/performance/${performanceId}?t=${timestamp}`,
        {
          method: "GET",
          headers: {
            "Cache-Control": "no-cache",
            Pragma: "no-cache",
          },
        }
      );

      if (!response.ok) {
        throw new Error(`HTTP ${response.status}`);
      }

      const data = await response.json();

      if (!Array.isArray(data)) {
        throw new Error("Invalid seat data");
      }

      setSeats(data);
      setLastRefresh(new Date());
    } catch (error) {
      setSeats([]);
    } finally {
      setLoadingSeats(false);
    }
  };

  useEffect(() => {
    if (selectedPerformance) {
      fetchSeatsFromAPI(selectedPerformance.id);
    }
  }, [selectedPerformance]);

  const handleSeatClick = (seat) => {
    if (seat.status !== "AVAILABLE") return;

    setSelectedSeats((prev) =>
      prev.includes(seat.id)
        ? prev.filter((s) => s !== seat.id)
        : [...prev, seat.id]
    );
  };

  const getPrice = () => {
    if (ticketType === "ANNA_UNIVERSITY") return 100;
    if (ticketType === "OTHER_COLLEGE") return 150;
    return 200;
  };

  const totalAmount = getPrice() * selectedSeats.length;

  const confirmBooking = async () => {
    if (selectedSeats.length === 0) return;
    if (!selectedPerformance) return;

    // Check if user is authenticated
    if (!isAuthenticated() || !token) {
      alert("Please login to book tickets");
      navigate("/login");
      return;
    }

    setBooking(true);

    try {
      // Use actual user data from auth context
      const bookingData = {
        performanceId: selectedPerformance.id,
        userEmail: user?.email || "user@example.com",
        userName: user?.name || "User",
        userPhone: "1234567890", // This should be added to user profile
        userType: ticketType,
        seatSelections: selectedSeats.map((seatId) => ({
          seatId,
          ticketType,
        })),
      };

      console.log("Booking data:", bookingData);
      console.log("Authorization token:", token ? "Present" : "Missing");

      const response = await fetch(`${API_BASE_URL}/bookings`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          Authorization: `Bearer ${token}`,
        },
        body: JSON.stringify(bookingData),
      });

      if (!response.ok) {
        const errorData = await response.json().catch(() => ({}));
        const errorMessage = errorData.message || `HTTP ${response.status}: ${response.statusText}`;
        throw new Error(errorMessage);
      }

      const responseData = await response.json();
      console.log("Booking response:", responseData);
      
      setBookingConfirmed(true);
      await fetchSeatsFromAPI(selectedPerformance.id);
    } catch (error) {
      console.error("Booking error:", error);
      alert("Booking failed: " + error.message);
    } finally {
      setBooking(false);
    }
  };

  // Group seats
  const groupSeatsByRowAndSection = (seats) => {
    const grouped = { LEFT: {}, RIGHT: {} };

    seats.forEach((seat) => {
      const section = seat.seatSection;
      const row = seat.seatRow;

      if (!grouped[section][row]) {
        grouped[section][row] = [];
      }

      grouped[section][row].push(seat);
    });

    return grouped;
  };

  const groupedSeats = groupSeatsByRowAndSection(seats);

  const getSeatStatusColor = (seat) => {
    if (selectedSeats.includes(seat.id)) {
      return "bg-green-500 text-white border-2 border-green-600 shadow-md";
    }

    if (seat.status === "AVAILABLE") {
      return "bg-white border border-gray-300 hover:border-green-400 hover:bg-green-50";
    }

    if (seat.status === "RESERVED") {
      return "bg-yellow-200 border border-yellow-400 cursor-not-allowed";
    }

    if (seat.status === "BOOKED") {
      return "bg-red-300 border border-red-400 cursor-not-allowed";
    }

    return "bg-gray-200 border border-gray-400 cursor-not-allowed";
  };

  if (loading) {
    return (
      <div className="min-h-screen bg-gray-50 flex items-center justify-center">
        <div className="text-center">
          <Loader className="w-12 h-12 animate-spin text-red-600 mx-auto mb-4" />
          <p className="text-gray-600 text-lg">Loading plays...</p>
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-gray-50 p-4">
      {!selectedPlay ? (
        <>
          {/* Header */}
          <div className="text-center mb-8">
            <h1 className="text-3xl font-bold text-gray-800 mb-3">
              🎭 Upcoming Plays
            </h1>

            <p className="text-gray-600 max-w-2xl mx-auto">
              Book your tickets for an unforgettable theater experience
            </p>
          </div>

          {/* Plays Grid */}
          <div className="max-w-4xl mx-auto">
            <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
              {plays.map((play) => (
                <div
                  key={play.id}
                  className="bg-white rounded-xl shadow-md hover:shadow-lg transition-all duration-300 cursor-pointer border border-gray-200"
                  onClick={() => setSelectedPlay(play)}
                >
                  <div className="flex">
                    <div className="w-32 h-40 bg-gradient-to-br from-red-100 to-orange-100 rounded-l-xl flex items-center justify-center">
                      <Ticket className="w-12 h-12 text-red-400" />
                    </div>

                    <div className="flex-1 p-4">
                      <h3 className="text-lg font-bold text-gray-800 mb-2">
                        {play.title}
                      </h3>

                      <p className="text-gray-600 text-sm mb-3">
                        {play.description}
                      </p>

                      <div className="space-y-1 text-xs text-gray-500">
                        <div className="flex items-center">
                          <Clock className="w-3 h-3 mr-1" />
                          {play.duration} • {play.genre}
                        </div>

                        <div className="flex items-center">
                          <Calendar className="w-3 h-3 mr-1" />
                          Base Price: ₹{play.basePrice}
                        </div>
                      </div>

                      <button className="w-full mt-3 bg-red-600 hover:bg-red-700 text-white font-semibold py-2 px-4 rounded-lg text-sm transition-colors">
                        Book Tickets
                      </button>
                    </div>
                  </div>
                </div>
              ))}
            </div>
          </div>
        </>
      ) : (
        <div className="max-w-7xl mx-auto">

          {/* Header */}
          <div className="bg-white rounded-t-xl shadow-sm p-4 border-b">
            <div className="flex items-center justify-between">
              <button
                onClick={() => {
                  setSelectedPlay(null);
                  setSelectedPerformance(null);
                  setSelectedSeats([]);
                  setSeats([]);
                }}
                className="flex items-center text-gray-600 hover:text-gray-800 transition-colors"
              >
                <ArrowLeft className="w-5 h-5 mr-2" />
                Back to Plays
              </button>

              <h1 className="text-xl font-bold text-gray-800">
                Book Tickets - {selectedPlay.title}
              </h1>

              <div className="w-20"></div>
            </div>
          </div>

          <div className="bg-white rounded-b-xl shadow-lg">
            <div className="grid grid-cols-1 lg:grid-cols-3 gap-6 p-6">

              {/* Left Column */}
              <div className="lg:col-span-1">
                <div className="sticky top-6">

                  <div className="w-full h-64 bg-gradient-to-br from-red-100 to-orange-100 rounded-xl mb-4 flex items-center justify-center">
                    <Ticket className="w-16 h-16 text-red-400" />
                  </div>

                  <h2 className="text-2xl font-bold text-gray-800 mb-2">
                    {selectedPlay.title}
                  </h2>

                  {/* Ticket Type */}
                  <div className="mb-6">
                    <label className="block text-sm font-semibold text-gray-700 mb-3">
                      Select Ticket Type
                    </label>

                    <select
                      className="w-full bg-gray-50 border border-gray-300 px-4 py-2 rounded-lg"
                      value={ticketType}
                      onChange={(e) => setTicketType(e.target.value)}
                    >
                      <option value="ANNA_UNIVERSITY">
                        Anna University - ₹100
                      </option>

                      <option value="OTHER_COLLEGE">
                        Other College - ₹150
                      </option>

                      <option value="GENERAL">
                        General - ₹200
                      </option>
                    </select>
                  </div>

                  {/* Booking Summary */}
                  <div className="bg-gray-50 rounded-lg p-4">
                    <h3 className="font-semibold text-gray-800 mb-3">
                      Booking Summary
                    </h3>

                    <div className="space-y-2 text-sm">
                      <div className="flex justify-between">
                        <span>Seats:</span>
                        <span>{selectedSeats.length}</span>
                      </div>

                      <div className="flex justify-between">
                        <span>Price:</span>
                        <span>₹{getPrice()}</span>
                      </div>

                      <div className="flex justify-between border-t pt-2">
                        <span>Total:</span>
                        <span className="font-bold text-red-600">
                          ₹{totalAmount}
                        </span>
                      </div>
                    </div>

                    <button
                      onClick={confirmBooking}
                      disabled={
                        selectedSeats.length === 0 || booking || !isAuthenticated()
                      }
                      className={`w-full mt-4 font-semibold py-3 rounded-lg ${
                        selectedSeats.length === 0 || booking || !isAuthenticated()
                          ? "bg-gray-400 cursor-not-allowed"
                          : "bg-red-600 hover:bg-red-700 text-white"
                      }`}
                    >
                      {!isAuthenticated() ? "Login to Book" : booking ? "Processing..." : `Pay ₹${totalAmount}`}
                    </button>

                    {selectedPerformance && (
                      <button
                        onClick={() =>
                          fetchSeatsFromAPI(selectedPerformance.id)
                        }
                        className="w-full mt-2 bg-blue-500 hover:bg-blue-600 text-white font-semibold py-2 rounded-lg flex items-center justify-center"
                      >
                        <RefreshCw className="w-4 h-4 mr-2" />
                        Refresh Seats
                      </button>
                    )}
                  </div>
                </div>
              </div>

              {/* Right Column */}
              <div className="lg:col-span-2">
                <div className="bg-white rounded-lg p-6">

                  <div className="flex justify-between items-center mb-6">
                    <h3 className="text-lg font-semibold text-gray-800">
                      Select Your Seats
                    </h3>

                    {lastRefresh && (
                      <span className="text-xs text-gray-500">
                        Last updated:{" "}
                        {lastRefresh.toLocaleTimeString()}
                      </span>
                    )}
                  </div>

                  {!selectedPerformance ? (
                    <div className="text-center py-12">
                      <p>Please select performance</p>
                    </div>
                  ) : loadingSeats ? (
                    <div className="text-center py-12">
                      <Loader className="w-8 h-8 animate-spin text-red-600 mx-auto mb-4" />
                      <p>Loading seats...</p>
                    </div>
                  ) : seats.length === 0 ? (
                    <div className="text-center py-12">
                      <Ticket className="w-16 h-16 text-gray-300 mx-auto mb-4" />
                      <p>No seats available</p>
                    </div>
                  ) : (
                    <>
                      {/* Stage */}
                      <div className="bg-gradient-to-r from-red-600 to-orange-600 text-white text-center py-3 mb-8 rounded-lg mx-auto max-w-md">
                        <div className="font-semibold text-lg">
                          🎭 STAGE 🎭
                        </div>
                      </div>

                      {/* Seats */}
                      <div className="grid grid-cols-2 gap-8">

                        {/* LEFT */}
                        <div>
                          <h4 className="text-center font-semibold mb-4">
                            LEFT SECTION
                          </h4>

                          <div className="space-y-2">
                            {Object.entries(groupedSeats.LEFT).map(
                              ([row, rowSeats]) => (
                                <div
                                  key={row}
                                  className="flex gap-1 items-center"
                                >
                                  <div className="w-6 text-xs">
                                    {row}
                                  </div>

                                  <div className="flex flex-wrap gap-1">
                                    {rowSeats.map((seat) => (
                                      <button
                                        key={seat.id}
                                        onClick={() =>
                                          handleSeatClick(seat)
                                        }
                                        className={`w-6 h-6 rounded text-[8px] ${getSeatStatusColor(
                                          seat
                                        )}`}
                                      >
                                        {seat.seatNumber}
                                      </button>
                                    ))}
                                  </div>
                                </div>
                              )
                            )}
                          </div>
                        </div>

                        {/* RIGHT */}
                        <div>
                          <h4 className="text-center font-semibold mb-4">
                            RIGHT SECTION
                          </h4>

                          <div className="space-y-2">
                            {Object.entries(groupedSeats.RIGHT).map(
                              ([row, rowSeats]) => (
                                <div
                                  key={row}
                                  className="flex gap-1 items-center"
                                >
                                  <div className="flex flex-wrap gap-1">
                                    {rowSeats.map((seat) => (
                                      <button
                                        key={seat.id}
                                        onClick={() =>
                                          handleSeatClick(seat)
                                        }
                                        className={`w-6 h-6 rounded text-[8px] ${getSeatStatusColor(
                                          seat
                                        )}`}
                                      >
                                        {seat.seatNumber}
                                      </button>
                                    ))}
                                  </div>

                                  <div className="w-6 text-xs">
                                    {row}
                                  </div>
                                </div>
                              )
                            )}
                          </div>
                        </div>
                      </div>
                    </>
                  )}
                </div>
              </div>

            </div>
          </div>

          {/* Confirmation Modal */}
          {bookingConfirmed && (
            <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
              <div className="bg-white rounded-xl p-6 max-w-md w-full">
                <h2 className="text-xl font-bold mb-4">
                  Booking Confirmed!
                </h2>

                <p className="mb-4">
                  Your tickets have been booked successfully.
                </p>

                <button
                  onClick={() => {
                    setBookingConfirmed(false);
                    setSelectedSeats([]);
                  }}
                  className="w-full bg-red-600 hover:bg-red-700 text-white py-3 rounded-lg"
                >
                  Continue
                </button>
              </div>
            </div>
          )}

        </div>
      )}
    </div>
  );
};

export default Play;