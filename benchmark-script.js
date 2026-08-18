import http from 'k6/http';
import { check, sleep } from 'k6';
export const options = {
    stages: [
        { duration: '2m', target: 500 }, // Ramp-up
        { duration: '10m', target: 500 }, // Steady state
        { duration: '3m', target: 0 }, // Ramp-down
    ],
    thresholds: {
        http_req_duration: ['p(99)<200'], // Latencia p99 < 200ms
    },
};
export default function () {
    const payload = JSON.stringify({ id: Math.floor(Math.random() * 100000), amount: 150.5 });
    const params = { headers: { 'Content-Type': 'application/json' } };
    const res = http.post('http://service-a/api/v1/process', payload, params);
    check(res, { 'status is 200': (r) => r.status === 200 });
    sleep(0.05);
}