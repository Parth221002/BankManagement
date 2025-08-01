import React, { useEffect, useState } from 'react';
import axios from 'axios';
import 'bootstrap-icons/font/bootstrap-icons.css';

const ApproveLoan = () => {
  const [loans, setLoans] = useState([]);
  const [message, setMessage] = useState('');
  const [messageType, setMessageType] = useState(''); // 'success' or 'error'
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState('');

  // Make sure axios is configured correctly
  const API_BASE_URL = 'http://localhost:8080';

  const fetchLoans = async () => {
    console.log('Fetching loans from API...');
    setIsLoading(true);
    setError('');
    
    try {
      // Make sure this is calling the API, not navigating
      const response = await axios.get(`${API_BASE_URL}/loan/all`);
      console.log('API Response:', response.data);
      
      if (response.data && Array.isArray(response.data)) {
        setLoans(response.data);
        setMessage(`Successfully loaded ${response.data.length} loan applications`);
        setMessageType('success');
      } else {
        console.warn('Unexpected data format:', response.data);
        setLoans([]);
        setMessage('No loan applications found');
        setMessageType('success');
      }
    } catch (err) {
      console.error('Error fetching loans:', err);
      
      if (err.code === 'ERR_NETWORK') {
        setError('Cannot connect to server. Make sure your backend is running on http://localhost:8080');
      } else if (err.response) {
        setError(`Server error: ${err.response.status} - ${err.response.data?.message || 'Unknown error'}`);
      } else {
        setError('Network error occurred while fetching loans');
        setMessageType('error');
      }
    } finally {
      setIsLoading(false);
    }
  };

  useEffect(() => {
    console.log('ApproveLoan component mounted');
    fetchLoans();
  }, []);

  const handleApprove = async (id, fullName) => {
    try {
      console.log(`Approving loan ${id} for ${fullName}`);
      const response = await axios.put(`${API_BASE_URL}/loan/approve/${id}`);
      console.log('Approve response:', response.data);
      
      setMessage(`Loan for ${fullName} has been approved successfully!`);
      setMessageType('success');
      fetchLoans(); // Refresh the list
    } catch (err) {
      console.error('Error approving loan:', err);
      setMessage(`Failed to approve loan for ${fullName}. ${err.response?.data?.message || err.message}`);
      setMessageType('error');
    }
  };

  const handleReject = async (id, fullName) => {
    try {
      console.log(`Rejecting loan ${id} for ${fullName}`);
      const response = await axios.put(`${API_BASE_URL}/loan/reject/${id}`);
      console.log('Reject response:', response.data);
      
      setMessage(`Loan for ${fullName} has been rejected.`);
      setMessageType('success');
      fetchLoans(); // Refresh the list
    } catch (err) {
      console.error('Error rejecting loan:', err);
      setMessage(`Failed to reject loan for ${fullName}. ${err.response?.data?.message || err.message}`);
      setMessageType('error');
    }
  };

  const getStatusBadgeClass = (status) => {
    const normalizedStatus = status?.toUpperCase();
    switch (normalizedStatus) {
      case 'APPROVED':
        return 'bg-success';
      case 'REJECTED':
        return 'bg-danger';
      case 'PENDING':
        return 'bg-warning text-dark';
      default:
        return 'bg-secondary';
    }
  };

  const isPendingStatus = (status) => {
    const normalizedStatus = status?.toUpperCase();
    return normalizedStatus === 'PENDING';
  };

  console.log('Rendering - Loading:', isLoading, 'Loans:', loans.length, 'Error:', error);

  return (
    <div className="container my-5">
      <div className="row justify-content-center">
        <div className="col-12">
          <div className="card shadow border-0">
            <div className="card-header bg-primary text-white py-3">
              <div className="d-flex justify-content-between align-items-center">
                <h2 className="mb-0 fw-bold">
                  <i className="bi bi-clipboard-check me-2"></i>Loan Approval Panel
                </h2>
                <button 
                  className="btn btn-light btn-sm"
                  onClick={fetchLoans}
                  disabled={isLoading}
                >
                  <i className="bi bi-arrow-clockwise me-1"></i>
                  {isLoading ? 'Loading...' : 'Refresh'}
                </button>
              </div>
            </div>

            <div className="card-body">
              
              {message && (
                <div className={`alert ${messageType === 'success' ? 'alert-success' : 'alert-danger'} d-flex align-items-center`}>
                  <i className={`bi ${messageType === 'success' ? 'bi-check-circle-fill' : 'bi-exclamation-triangle-fill'} me-2`}></i>
                  {message}
                </div>
              )}

              {error && (
                <div className="alert alert-danger d-flex align-items-center">
                  <i className="bi bi-exclamation-triangle-fill me-2"></i>
                  <strong>Error:</strong> {error}
                </div>
              )}

              {isLoading ? (
                <div className="text-center py-5">
                  <div className="spinner-border text-primary" role="status">
                    <span className="visually-hidden">Loading...</span>
                  </div>
                  <p className="mt-3 text-muted">Loading loan applications...</p>
                </div>
              ) : loans.length === 0 && !error ? (
                <div className="text-center py-5">
                  <i className="bi bi-inbox fs-1 text-muted"></i>
                  <p className="mt-3 mb-0 text-muted">No loan applications found</p>
                </div>
              ) : (
                <div className="table-responsive">
                  <table className="table table-hover">
                    <thead className="table-light">
                      <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Amount</th>
                        <th>Purpose</th>
                        <th>Status</th>
                        <th>Actions</th>
                      </tr>
                    </thead>
                    <tbody>
                      {loans.map((loan) => (
                        <tr key={loan.id}>
                          <td className="fw-bold">{loan.id}</td>
                          <td>
                            <div className="d-flex align-items-center">
                              <i className="bi bi-person-circle me-2 text-primary"></i>
                              {loan.fullName}
                            </div>
                          </td>
                          <td>{loan.email}</td>
                          <td className="fw-semibold">₹{parseFloat(loan.loanAmount || 0).toLocaleString('en-IN')}</td>
                          <td>
                            <span className="text-truncate d-inline-block" style={{ maxWidth: "200px" }} title={loan.purpose}>
                              {loan.purpose}
                            </span>
                          </td>
                          <td>
                            <span className={`badge ${getStatusBadgeClass(loan.status)}`}>
                              {loan.status}
                            </span>
                          </td>
                          <td>
                            {isPendingStatus(loan.status) ? (
                              <div className="btn-group" role="group">
                                <button
                                  className="btn btn-success btn-sm"
                                  onClick={() => handleApprove(loan.id, loan.fullName)}
                                >
                                  <i className="bi bi-check-circle me-1"></i>Approve
                                </button>
                                <button
                                  className="btn btn-danger btn-sm"
                                  onClick={() => handleReject(loan.id, loan.fullName)}
                                >
                                  <i className="bi bi-x-circle me-1"></i>Reject
                                </button>
                              </div>
                            ) : (
                              <span className="text-muted">
                                <i className="bi bi-check me-1"></i>Processed
                              </span>
                            )}
                          </td>
                        </tr>
                      ))}
                    </tbody>
                  </table>
                </div>
              )}
            </div>

            <div className="card-footer bg-light">
              <div className="d-flex justify-content-between align-items-center">
                <small className="text-muted">
                  Total Applications: {loans.length}
                </small>
                <div className="d-flex gap-3">
                  <small className="text-success">
                    Approved: {loans.filter(l => l.status?.toUpperCase() === 'APPROVED').length}
                  </small>
                  <small className="text-warning">
                    Pending: {loans.filter(l => l.status?.toUpperCase() === 'PENDING').length}
                  </small>
                  <small className="text-danger">
                    Rejected: {loans.filter(l => l.status?.toUpperCase() === 'REJECTED').length}
                  </small>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default ApproveLoan;