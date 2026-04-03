import axios from "axios";

export const API_BASE = "http://localhost:8080/api";

const api = axios.create({
  baseURL: API_BASE,
  headers: { "Content-Type": "application/json" },
  withCredentials: false
});

// ----- TOKEN HELPERS -----
export function getToken() {
  return localStorage.getItem("fitness_token");
}
export function saveToken(token) {
  localStorage.setItem("fitness_token", token);
}
export function saveUser(user) {
  localStorage.setItem("fitness_user", JSON.stringify(user));
}
export function getUser() {
  const raw = localStorage.getItem("fitness_user");
  return raw ? JSON.parse(raw) : null;
}
export function logout() {
  localStorage.removeItem("fitness_token");
  localStorage.removeItem("fitness_user");
  delete api.defaults.headers.common["Authorization"];
}

// attach Authorization automatically
api.interceptors.request.use(
  (config) => {
    const token = getToken();
    if (token) config.headers.Authorization = `Bearer ${token}`;
    return config;
  },
  (err) => Promise.reject(err)
);

// global 401 handler
api.interceptors.response.use(
  (res) => res,
  (err) => {
    if (err?.response?.status === 401) {
      logout();
    }
    return Promise.reject(err);
  }
);

// ----- API CALLS -----

export async function register(payload) {
  const res = await api.post("/auth/register", payload);
  return res.data;
}

export async function login(payload) {
  const res = await api.post("/auth/login", payload);
  const data = res.data || {};

  const token = data.token || data.accessToken;
  const user = data.user;

  if (token) {
    saveToken(token);
    api.defaults.headers.common["Authorization"] = `Bearer ${token}`;
  }
  if (user) saveUser(user);

  return { token, user };
}

export async function postActivity(payload) {
  const res = await api.post("/activities", payload);
  return res.data;
}

export async function getActivities(userId) {
  const res = await api.get("/activities", {
    headers: { "X-User-ID": userId }
  });
  return res.data;
}

export async function getRecommendations(userId) {
  const res = await api.get(`/recommendations/user/${userId}`);
  return res.data;
}

export default api;


////////////////////////////////////////////////////
// // src/api.js
// import axios from 'axios';

// const API_BASE = 'http://localhost:8080/api';

// // axios instance
// const api = axios.create({
//   baseURL: API_BASE,
//   headers: { 'Content-Type': 'application/json' },
//   // withCredentials: false, // enable if you need cookies
// });

// // token helpers
// export function getToken() {
//   return localStorage.getItem('fitness_token');
// }
// export function saveToken(token) {
//   localStorage.setItem('fitness_token', token);
// }
// export function saveUser(user) {
//   localStorage.setItem('fitness_user', JSON.stringify(user));
// }
// export function getUser() {
//   const raw = localStorage.getItem('fitness_user');
//   return raw ? JSON.parse(raw) : null;
// }
// export function logout() {
//   localStorage.removeItem('fitness_token');
//   localStorage.removeItem('fitness_user');
// }

// // Debug helper: force log current token and last request headers
// export function debugAuth() {
//   console.log('Current token:', getToken());
//   // also show axios default header (not per-request headers)
//   console.log('axios default Authorization:', api.defaults.headers.common['Authorization']);
// }

// // attach token to requests (every request)
// api.interceptors.request.use(
//   (config) => {
//     try {
//       const token = getToken();
//       if (token) {
//         config.headers = config.headers || {};
//         // ensure we don't overwrite any provided Authorization header
//         if (!config.headers.Authorization) {
//           config.headers.Authorization = `Bearer ${token}`;
//         }
//       }
//       return config;
//     } catch (e) {
//       // still return config if anything bad happens
//       return config;
//     }
//   },
//   (error) => Promise.reject(error)
// );

// // response interceptor: clear token on 401
// api.interceptors.response.use(
//   (res) => res,
//   (err) => {
//     if (err?.response?.status === 401) {
//       // automatic logout on 401 (you can change this behavior)
//       logout();
//     }
//     return Promise.reject(err);
//   }
// );

// export default api;

// // API helpers
// export async function register(payload) {
//   const res = await api.post('/auth/register', payload);
//   return res.data;
// }

// export async function login(payload) {
//   const res = await api.post('/auth/login', payload);
//   const data = res.data;
//   if (data && data.body && (data.body.token || data.body.user)) {
//     return { token: data.body.token, user: data.body.user };
//   }
//   if (data && (data.token || data.user)) {
//     return { token: data.token, user: data.user };
//   }
//   return data;
// }

// export async function postActivity(payload) {
//   const res = await api.post('/activities', payload);
//   return res.data;
// }

// export async function getRecommendations(userId) {
//   const res = await api.get(`/recommendations/user/${userId}`);
//   return res.data;
// }
