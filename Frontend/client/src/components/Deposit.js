

import React, { useState } from 'react';
import axios from 'axios';
import 'bootstrap-icons/font/bootstrap-icons.css';

const DepositMoney = () => {
  // State for form fields
  const [form, setForm] = useState({
    toAccountId: '',
    amount: '',
    description: '',
  });

  // State for UI feedback
  const [message, setMessage] = useState('');
  const [isSubmitting, setIsSubmitting] = useState(false);

  // Handle input changes
  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  // Handle form submission
  const handleSubmit = async (e) => {
    e.preventDefault();
    setIsSubmitting(true);
    setMessage('');


    

    try {
      const depositRequest = {
        toAccountId: parseInt(form.toAccountId),
        amount: parseFloat(form.amount),
        description: form.description || 'Deposit transaction'
      };

      // Send deposit request to backend
      const response = await axios.post('http://localhost:8080/api/transactions/deposit', depositRequest);

      setMessage(`✅ Money deposited successfully! Transaction ID: ${response.data.transactionId}`);
      setForm({
        toAccountId: '',
        amount: '',
        description: '',
      });
    } catch (err) {
      let errorMessage = 'Error depositing money.';
      if (err.response) {
        errorMessage = err.response.data?.error ||
                       err.response.data?.message ||
                       err.response.data ||
                       `Server error: ${err.response.status}`;
      } else if (err.request) {
        errorMessage = 'Network error. Please check if the backend is running.';
      }
      setMessage(`${errorMessage}`);
    } finally {
      setIsSubmitting(false);
    }
  };

  // Render the deposit form
  return (
    <div className="container my-5">
      <div className="row justify-content-center">
        <div className="col-md-8 col-lg-6">
          <div className="card shadow-lg border-0">
            <div className="card-header bg-primary text-white py-3">
              <h2 className="text-center mb-0 fw-bold">
                <i className="bi bi-cash me-2"></i>Deposit Money
              </h2>
            </div>

            {message && (
              <div className={`alert ${message.includes('✅') ? 'alert-success' : 'alert-danger'} m-3 d-flex align-items-center`}>
                <i className={`bi ${message.includes('✅') ? 'bi-check-circle-fill' : 'bi-exclamation-triangle-fill'} me-2`}></i>
                {message}
              </div>
            )}

            <div className="card-body p-4">
              <form onSubmit={handleSubmit}>
                <div className="mb-3">
                  <label className="form-label fw-semibold">
                    <i className="bi bi-credit-card-2-front me-1"></i> Account ID (To Deposit)
                  </label>
                  <input
                    type="number"
                    className="form-control"
                    name="toAccountId"
                    value={form.toAccountId}
                    onChange={handleChange}
                    placeholder="Enter account ID (e.g., 1)"
                    required
                    min="1"
                  />
                </div>

                <div className="mb-3">
                  <label className="form-label fw-semibold">
                    <i className="bi bi-currency-rupee me-1"></i> Amount
                  </label>
                  <div className="input-group">
                    <span className="input-group-text">₹</span>
                    <input
                      type="number"
                      className="form-control"
                      name="amount"
                      value={form.amount}
                      onChange={handleChange}
                      placeholder="Enter amount (e.g., 1000)"
                      min="1"
                      step="0.01"
                      required
                    />
                  </div>
                </div>

                <div className="mb-3">
                  <label className="form-label fw-semibold">
                    <i className="bi bi-chat-left-text me-1"></i> Description
                  </label>
                  <input
                    type="text"
                    className="form-control"
                    name="description"
                    value={form.description}
                    onChange={handleChange}
                    placeholder="Description (optional)"
                  />
                </div>

                <div className="d-grid gap-2">
                  <button
                    type="submit"
                    className="btn btn-primary py-2 fw-semibold"
                    disabled={isSubmitting}
                  >
                    {isSubmitting ? (
                      <>
                        <span className="spinner-border spinner-border-sm me-2" role="status" aria-hidden="true"></span>
                        Processing...
                      </>
                    ) : (
                      <>
                        <i className="bi bi-send me-2"></i>Deposit Money
                      </>
                    )}
                  </button>
                </div>
              </form>
            </div>
            <div className="card-footer bg-light py-3">
              <small className="text-muted">
                <i className="bi bi-info-circle me-1"></i>
                Make sure the account ID exists in the system before depositing.
              </small>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default DepositMoney;