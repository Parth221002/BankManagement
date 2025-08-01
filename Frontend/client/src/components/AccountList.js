import React, { useEffect, useState } from 'react';
import axios from 'axios';
import 'bootstrap-icons/font/bootstrap-icons.css';

const AccountList = () => {
  const [accounts, setAccounts] = useState([]);
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    fetchAccounts();
  }, []);

  const fetchAccounts = async () => {
    setIsLoading(true);
    try {
      const res = await axios.get('http://localhost:8080/account/all');
      setAccounts(res.data);
      setError('');
    } catch (error) {
      console.error('Error fetching accounts:', error);
      setError('Failed to fetch accounts. Please try again later.');
    } finally {
      setIsLoading(false);
    }
  };

  return (
    <div className="container my-5">
      <div className="card shadow-sm border-0">
        <div className="card-header bg-primary text-white py-3 d-flex justify-content-between align-items-center">
          <h2 className="mb-0 fw-bold">
            <i className="bi bi-bank2 me-2"></i>All Bank Accounts
          </h2>
          <button 
            className="btn btn-light btn-sm" 
            onClick={fetchAccounts}
            disabled={isLoading}
          >
            <i className="bi bi-arrow-clockwise me-1"></i> Refresh
          </button>
        </div>

        <div className="card-body p-0">
          {isLoading ? (
            <div className="text-center p-5">
              <div className="spinner-border text-primary" role="status">
                <span className="visually-hidden">Loading...</span>
              </div>
              <p className="mt-3 text-muted">Loading account details...</p>
            </div>
          ) : error ? (
            <div className="alert alert-danger m-3 d-flex align-items-center">
              <i className="bi bi-exclamation-triangle-fill me-2"></i>
              {error}
            </div>
          ) : accounts.length === 0 ? (
            <div className="text-center p-5">
              <i className="bi bi-inbox fs-1 text-muted"></i>
              <p className="mt-3 mb-0 text-muted">No accounts found</p>
            </div>
          ) : (
            <div className="table-responsive">
              <table className="table table-hover mb-0">
                <thead className="table-light">
                  <tr>
                    <th scope="col" className="text-center">ID</th>
                    <th scope="col">Account Type</th>
                    <th scope="col">Balance</th>
                    <th scope="col">Start Date</th>
                    <th scope="col">User ID</th>
                    <th scope="col">PIN</th>
                  </tr>
                </thead>
                <tbody>
                  {accounts.map((acc) => (
                    <tr key={acc.accountid}>
                      <td className="text-center fw-bold">{acc.accountID}</td>
                      <td>
                        <i className="fw-semibold"></i>
                        {acc.accountType}
                      </td>
                      <td className="fw-semibold">₹{parseFloat(acc.balance).toLocaleString('en-IN')}</td>
                      <td>{acc.startDate}</td>
                      <td>{acc.user.id}</td>
                      <td>
                        <span className="text-muted">****</span>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          )}
        </div>

        <div className="card-footer bg-light p-3 d-flex justify-content-between align-items-center">
          <div>
            <small className="text-muted">Total accounts: {accounts.length}</small>
          </div>
          <div>
            <button className="btn btn-outline-primary btn-sm">
              <i className="bi bi-download me-1"></i> Export
            </button>
          </div>
        </div>
      </div>
    </div>
  );
};

export default AccountList;
