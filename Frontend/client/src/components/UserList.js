import React, { useEffect, useState } from 'react';
import axios from 'axios';
import 'bootstrap-icons/font/bootstrap-icons.css';

const UserList = () => {
  const [users, setUsers] = useState([]);
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    fetchUsers();
  }, []);

  const fetchUsers = async () => {
    setIsLoading(true);
    try {
      const res = await axios.get('http://localhost:8080/api/users/all'); // Make sure this endpoint exists
      setUsers(res.data);
      setError('');
    } catch (error) {
      console.error('Error fetching users:', error);
      setError('Failed to fetch users. Please try again later.');
    } finally {
      setIsLoading(false);
    }
  };

  return (
    <div className="container my-5">
      <div className="card shadow-sm border-0">
        <div className="card-header bg-primary text-white py-3 d-flex justify-content-between align-items-center">
          <h2 className="mb-0 fw-bold">
            <i className="bi bi-people-fill me-2"></i>All Users
          </h2>
          <button 
            className="btn btn-light btn-sm" 
            onClick={fetchUsers}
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
              <p className="mt-3 text-muted">Loading user details...</p>
            </div>
          ) : error ? (
            <div className="alert alert-danger m-3 d-flex align-items-center">
              <i className="bi bi-exclamation-triangle-fill me-2"></i>
              {error}
            </div>
          ) : users.length === 0 ? (
            <div className="text-center p-5">
              <i className="bi bi-inbox fs-1 text-muted"></i>
              <p className="mt-3 mb-0 text-muted">No users found</p>
            </div>
          ) : (
            <div className="table-responsive">
              <table className="table table-hover mb-0">
                <thead className="table-light">
                  <tr>
                    <th>ID</th>
                    <th>Username</th>
                    <th>Income</th>
                    <th>Role</th>
                    <th>Customer Type</th>
                    <th>Govt ID</th>
                    <th>Phone</th>
                    <th>Address</th>
                  </tr>
                </thead>
                <tbody>
                  {users.map((user) => (
                    <tr key={user.id}>
                      <td className="fw-bold">{user.id}</td>
                      <td>{user.username}</td>
                      <td>₹{parseFloat(user.income || 0).toLocaleString('en-IN')}</td>
                      <td><span className="badge bg-secondary">{user.role}</span></td>
                      <td>{user.customerType}</td>
                      <td>{user.govtId}</td>
                      <td>{user.phoneNo}</td>
                      <td>{user.address}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          )}
        </div>

        <div className="card-footer bg-light p-3 d-flex justify-content-between align-items-center">
          <small className="text-muted">Total users: {users.length}</small>
          <button className="btn btn-outline-primary btn-sm">
            <i className="bi bi-download me-1"></i> Export
          </button>
        </div>
      </div>
    </div>
  );
};

export default UserList;
