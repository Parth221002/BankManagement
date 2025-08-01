import React, { useEffect, useState } from 'react';
import axios from 'axios';

    const RepaymentDisplay = ({ loanId }) => {
        const [schedule, setSchedule] = useState([]);
        const [loading, setLoading] = useState(true);

        useEffect(() => {
        const fetchSchedule = async () => {
            try {
            const res = await axios.get(`http://localhost:8080/loan/schedule/${loanId}`);
            setSchedule(res.data);
            } catch (err) {
            console.error('Error fetching repayment schedule:', err);
            } finally {
            setLoading(false);
            }
        };

        if (loanId) {
            fetchSchedule();
        }
    }, [loanId]);


  return (
    <div className="mt-4 p-4 border rounded shadow-sm bg-white">
      {loading ? (
        <div className="text-center">
          <div className="spinner-border text-primary" role="status"></div>
          <p className="mt-3 text-muted">Loading repayment schedule...</p>
        </div>
      ) : schedule.length === 0 ? (
        <p className="text-muted">
          <i className="bi bi-inbox me-2"></i>No repayment schedule found for this loan.
        </p>
      ) : (
        <>
          <div className="d-flex justify-content-between align-items-center mb-3">
            <h5 className="mb-0 text-primary fw-bold">
              <i className="bi bi-calendar-date me-2"></i>
              Repayment Schedule (Loan ID: {loanId})
            </h5>
            <div className="badge bg-info text-white">Total Installments: {schedule.length}</div>
          </div>

          <div className="table-responsive">
            <table className="table table-hover table-striped table-bordered">
              <thead className="bg-primary text-white">
                <tr>
                  <th scope="col" className="text-center">#</th>
                  <th scope="col">Installment Amount</th>
                  <th scope="col">Due Date</th>
                  <th scope="col">Status</th>
                </tr>
              </thead>
              <tbody>
                {schedule.map((item, index) => (
                  <tr key={index}>
                    <td className="text-center fw-bold">{item.installmentNumber}</td>
                    <td>
                      ₹
                      {(
                        item.amount ??
                        item.installmentAmount ??
                        0
                      ).toLocaleString('en-IN')}
                    </td>
                    <td>{item.dueDate ? new Date(item.dueDate).toLocaleDateString() : 'N/A'}</td>
                    <td>
                      <span
                        className={`badge ${
                          item.status === 'Pending'
                            ? 'bg-warning'
                            : item.status === 'Paid'
                            ? 'bg-success'
                            : 'bg-secondary'
                        }`}
                      >
                        {item.status}
                      </span>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </>
      )}
    </div>
  );
};

export default RepaymentDisplay;
