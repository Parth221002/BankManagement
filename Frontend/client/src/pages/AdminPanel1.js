import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import 'bootstrap-icons/font/bootstrap-icons.css';
import axios from 'axios';

const AdminPanel1 = () => {
  const [branches, setBranches] = useState([]);
  const [employees, setEmployees] = useState([]);
  const [newBranch, setNewBranch] = useState({ branchName: '', branchAddress: '' });
  const navigate = useNavigate();

  // Fetch data
  useEffect(() => {
    const isAdmin1 = localStorage.getItem('isAdmin1');
    if (isAdmin1 !== 'true') {
      navigate('/admin-login');
    } else {
      fetchBranches();
      fetchEmployees();
    }
    
  }, []);

  const fetchBranches = async () => {
    try {
      const res = await axios.get('http://localhost:8080/branches');
      // Ensure data is always an array
      const data = Array.isArray(res.data) ? res.data : (res.data ? [res.data] : []);
      setBranches(data.map(bank => ({
        branch_id: bank.branch_id ?? bank.id,
        branch_name: bank.branch_name ?? bank.branchName,
        branch_address: bank.branch_address ?? bank.branchAddress
      })));
    } catch (error) {
      console.error('Failed to fetch branches:', error);
    }
  };

  const fetchEmployees = async () => {
    try {
      const res = await axios.get('http://localhost:8080/employees');
      setEmployees(res.data.map(emp => ({
        employee_id: emp.employee_id ?? emp.id,
        name: emp.name,
        email: emp.email,
        salary: emp.salary,
        branch_id: emp.branch?.branch_id ?? emp.branch_id
      })));
    } catch (error) {
      console.error('Failed to fetch employees:', error);
    }
  };

  const handleAddBranch = async () => {
    if (!newBranch.branchName || !newBranch.branchAddress) return;
    try {
      // Map frontend fields to backend expected fields
      await axios.post('http://localhost:8080/branches', {
        branch_name: newBranch.branchName,
        branch_address: newBranch.branchAddress
      });
      setNewBranch({ branchName: '', branchAddress: '' });
      fetchBranches(); // refresh
    } catch (error) {
      console.error('Error adding branch:', error);
    }
  };

  const handleDeleteBranch = async (id) => {
    try {
      await axios.delete(`http://localhost:8080/branches/${id}`);
      fetchBranches(); // refresh
    } catch (error) {
      console.error('Error deleting branch:', error);
    }
  };

  return (
    <div className="container mt-4">
      <h3 className="text-primary mb-4">Bank Dashboard</h3>

      {/* Branch Card */}
      <div className="card mb-4 shadow-sm">
        <div className="card-header bg-primary text-white">
          <h5 className="fw-bold mb-0">Branches</h5>
        </div>
        <div className="card-body">
          <div className="mb-3 d-flex gap-3">
            <input
              type="text"
              placeholder="Branch Name"
              className="form-control"
              value={newBranch.branchName}
              onChange={(e) => setNewBranch({ ...newBranch, branchName: e.target.value })}
            />
            <input
              type="text"
              placeholder="Branch Address"
              className="form-control"
              value={newBranch.branchAddress}
              onChange={(e) => setNewBranch({ ...newBranch, branchAddress: e.target.value })}
            />
            <button className="btn btn-primary" onClick={handleAddBranch}>Add Branch</button>
          </div>
          <table className="table table-striped table-bordered table-hover">
            <thead className="bg-secondary text-white">
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Address</th>
                <th>Action</th>
              </tr>
            </thead>
            <tbody>
              {branches.map((branch, idx) => (
                <tr key={branch.branch_id || idx}>
                  <td>{branch.branch_id}</td>
                  <td>{branch.branch_name}</td>
                  <td>{branch.branch_address}</td>
                  <td>
                    <button
                      className="btn btn-sm btn-danger"
                      onClick={() => handleDeleteBranch(branch.branch_id)}
                    >
                      Delete
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      {/* Employee Card */}
      <div className="card shadow-sm">
        <div className="card-header bg-primary text-white">
          <h5 className="fw-bold mb-0">Employees</h5>
        </div>
        <div className="card-body">
          <table className="table table-striped table-bordered">
            <thead className="bg-primary text-white">
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Salary</th>
                <th>Branch ID</th>
              </tr>
            </thead>
            <tbody>
              {employees.map(emp => (
                <tr key={emp.employee_id}>
                  <td>{emp.employee_id}</td>
                  <td>{emp.name}</td>
                  <td>{emp.email}</td>
                  <td>₹{emp.salary.toLocaleString('en-IN')}</td>
                  <td>{emp.branch_id}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
};

export default AdminPanel1;
