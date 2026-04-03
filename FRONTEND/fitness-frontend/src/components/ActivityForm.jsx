import React, { useState } from 'react';

/*
  IMPORTANT: convert datetime-local (browser local time) to UTC ISO string
  before sending => backend will show UTC equivalent like 2025-01-11T09:00:00.000+00:00
*/
export default function ActivityForm({ defaultUserId, onSubmit }) {
  const [userId] = useState(defaultUserId || '');
  const [type, setType] = useState('RUNNING');
  const [duration, setDuration] = useState(45);
  const [caloriesBurned, setCaloriesBurned] = useState(350);
  const [startTimeLocal, setStartTimeLocal] = useState('2025-01-11T14:30'); // local
  const [distanceKm, setDistanceKm] = useState(8.5);
  const [avgHr, setAvgHr] = useState(140);
  const [steps, setSteps] = useState(10500);
  const [result, setResult] = useState(null);
  const [err, setErr] = useState(null);

  async function submit(e) {
    e.preventDefault();
    setErr(null);
    setResult(null);

    try {
      // convert the browser-local datetime-local input to a Date then to UTC ISO string
      // 'YYYY-MM-DDTHH:mm' is interpreted as local time by Date constructor
      const dt = new Date(startTimeLocal);
      const startTimeIsoUtc = dt.toISOString(); // e.g. 2025-01-11T09:00:00.000Z

      const payload = {
        userId,
        type,
        duration: Number(duration),
        caloriesBurned: Number(caloriesBurned),
        startTime: startTimeIsoUtc,            // timezone aware
        additionalMetrics: {                   // backend may map to metrics
          distanceKm: Number(distanceKm),
          averageHeartRate: Number(avgHr),
          steps: Number(steps),
        },
      };

      const res = await onSubmit(payload);
      setResult(res);
    } catch (e) {
      console.error(e);
      setErr(e.response?.data || e.message || 'Error');
    }
  }

  return (
    <form onSubmit={submit} style={{marginTop:20}}>
      <h4>Post Activity</h4>
      <div><label>UserId</label><br /><input value={userId} readOnly /></div>
      <div>
        <label>Type</label><br />
        <select value={type} onChange={e => setType(e.target.value)}>
          <option>RUNNING</option>
          <option>CYCLING</option>
          <option>WALKING</option>
        </select>
      </div>
      <div><label>Duration (min)</label><br /><input type="number" value={duration} onChange={e=>setDuration(e.target.value)} /></div>
      <div><label>Calories</label><br /><input type="number" value={caloriesBurned} onChange={e=>setCaloriesBurned(e.target.value)} /></div>
      <div>
        <label>Start time (local)</label><br />
        <input type="datetime-local" value={startTimeLocal} onChange={e=>setStartTimeLocal(e.target.value)} />
        <div style={{fontSize:12,color:'#666'}}>This will be converted to UTC before sending.</div>
      </div>
      <div><label>Distance (km)</label><br /><input type="number" step="0.1" value={distanceKm} onChange={e=>setDistanceKm(e.target.value)} /></div>
      <div><label>Avg HR</label><br /><input type="number" value={avgHr} onChange={e=>setAvgHr(e.target.value)} /></div>
      <div><label>Steps</label><br /><input type="number" value={steps} onChange={e=>setSteps(e.target.value)} /></div>

      <button type="submit" style={{marginTop:8}}>Send Activity</button>

      {err && <pre style={{color:'red'}}>{JSON.stringify(err, null, 2)}</pre>}
      {result && <div style={{marginTop:8}}>
        <strong>Server response:</strong>
        <pre>{JSON.stringify(result, null, 2)}</pre>
      </div>}
    </form>
  );
}
