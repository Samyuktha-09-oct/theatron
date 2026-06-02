// src/services/api.js
const API_BASE_URL = 'http://localhost:8080/api';

// Helper to get auth token
const getAuthHeaders = () => {
  const token = localStorage.getItem('authToken');
  const headers = {
    'Content-Type': 'application/json',
  };
  if (token) {
    headers['Authorization'] = `Bearer ${token}`;
  }
  return headers;
};

// Helper to handle API errors
const handleError = async (response) => {
  if (!response.ok) {
    const data = await response.json().catch(() => ({}));
    throw {
      message: data.message || 'API request failed',
      errors: data.errors || {}
    };
  }
  return response.json();
};

export const apiService = {
  // Auth endpoints
  register: async (userData) => {
    const response = await fetch(`${API_BASE_URL}/auth/register`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(userData)
    });
    return handleError(response);
  },

  login: async (credentials) => {
    const response = await fetch(`${API_BASE_URL}/auth/login`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(credentials)
    });
    return handleError(response);
  },

  // Get all plays
  getPlays: async () => {
    const response = await fetch(`${API_BASE_URL}/plays`, {
      headers: getAuthHeaders()
    });
    return handleError(response);
  },

  // Get performances for a play
  getPerformances: async (playId) => {
    const response = await fetch(`${API_BASE_URL}/plays/${playId}/performances`, {
      headers: getAuthHeaders()
    });
    return handleError(response);
  },

  // Get seats for a performance
  getSeats: async (performanceId) => {
    const response = await fetch(`${API_BASE_URL}/seats/performance/${performanceId}`, {
      headers: getAuthHeaders()
    });
    return handleError(response);
  },

  // Reserve seats temporarily
  reserveSeats: async (seatIds) => {
    const response = await fetch(`${API_BASE_URL}/seats/reserve`, {
      method: 'POST',
      headers: getAuthHeaders(),
      body: JSON.stringify(seatIds)
    });
    return handleError(response);
  },

  // Create booking
  createBooking: async (bookingData) => {
    const response = await fetch(`${API_BASE_URL}/bookings`, {
      method: 'POST',
      headers: getAuthHeaders(),
      body: JSON.stringify(bookingData)
    });
    return handleError(response);
  }
};