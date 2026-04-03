import React, { useState } from 'react';

export default function Register({ onRegister }) {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [firstName, setFirstName] = useState('');
  const [msg, setMsg] = useState('');

  async function submit(e) {
    e.preventDefault();
    try {
      await onRegister({ email, password, firstName });
      setMsg('Registered — try logging in.');
    } catch (err) {
      setMsg('Register failed: ' + (err?.message || ''));
    }
  }

  return (
    <form onSubmit={submit}>
      <h3>Register</h3>
      <div><input placeholder="First name" value={firstName} onChange={e => setFirstName(e.target.value)} /></div>
      <div><input placeholder="Email" value={email} onChange={e => setEmail(e.target.value)} /></div>
      <div><input placeholder="Password" type="password" value={password} onChange={e => setPassword(e.target.value)} /></div>
      <button type="submit">Register</button>
      {msg && <div>{msg}</div>}
    </form>
  );
}
