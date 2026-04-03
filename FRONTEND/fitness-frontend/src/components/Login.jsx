import React, { useState } from 'react';

export default function Login({ onLogin }) {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [err, setErr] = useState('');

  async function submit(e) {
    e.preventDefault();
    try {
      await onLogin({ email, password });
    } catch (e) {
      setErr(e.message || 'Login failed');
    }
  }

  return (
    <form onSubmit={submit}>
      <h3>Login</h3>
      {err && <div style={{color:'red'}}>{err}</div>}
      <div>
        <label>Email</label><br />
        <input value={email} onChange={e => setEmail(e.target.value)} />
      </div>
      <div>
        <label>Password</label><br />
        <input type="password" value={password} onChange={e => setPassword(e.target.value)} />
      </div>
      <button type="submit">Login</button>
    </form>
  );
}
