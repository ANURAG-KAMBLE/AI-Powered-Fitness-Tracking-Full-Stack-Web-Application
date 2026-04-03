import React, { useEffect, useState } from 'react';

export default function Recommendations({ userId, fetchRecommendations }) {
  const [list, setList] = useState([]);
  const [err, setErr] = useState(null);

  useEffect(() => {
    if (!userId) return;
    (async () => {
      try {
        const res = await fetchRecommendations();
        // If your backend wraps data differently adjust here:
        // e.g. res.body || res.data || res
        const items = res?.body || res?.data || res || [];
        setList(items);
      } catch (e) {
        setErr(e.response?.data || e.message || 'Error fetching');
      }
    })();
  }, [userId]);

  return (
    <div style={{marginTop:20}}>
      <h4>Recommendations / Activities for {userId}</h4>
      {err && <div style={{color:'red'}}>{JSON.stringify(err)}</div>}
      <ul>
        {Array.isArray(list) && list.length === 0 && <li>No activities found</li>}
        {Array.isArray(list) && list.map((a, idx) => (
          <li key={a.id || idx}>
            <div><strong>{a.type}</strong> — {a.duration}min — {a.caloriesBurned} kcal</div>
            <div>startTime: {a.startTime}</div>
            <div>metrics: {JSON.stringify(a.metrics || a.additionalMetrics || a)}</div>
          </li>
        ))}
      </ul>
    </div>
  );
}
