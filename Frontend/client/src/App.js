import React from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';

import Navbar from './components/Navbar';
import Home from './pages/Home';
import Login from './pages/Login';
import Register from './pages/Register';
import CustomerRegister from './pages/CustomerRegister';
import Dashboard from './pages/Dashboard';

import LoanList from './components/LoanList';
import LoanDetails from './components/LoanDetails';
import LoanApplication from './components/LoanApplication';
import InterestCalculator from './components/InterestCalculator';

import DepositMoney from './components/Deposit';
import Withdraw from './components/Withdraw';
import Transfer from './components/Transfer';
import TransactionReport from './components/TransactionReport';

import PaymentProcessing from './components/PaymentProcessing';
import ProtectedUserRoute from './components/ProtectedUserRoute';

import AdminLogin from './pages/AdminLogin';
import AdminPanel from './pages/AdminPanel';

import BranchPanel from './pages/BranchPanel';
import LoanStatus from './pages/LoanStatus';
import ApproveLoan from './pages/ApproveLoan';
import AccountDetails from './components/AccountList';
import UserList from './components/UserList';

import ClerkPanel from './pages/ClerkPanel';
import ClerkDetail from './pages/ClerkDetail';

import AdminPanel1 from './pages/AdminPanel1';
import RepaymentDisplay from './components/RepaymentDisplay';
import Profile from './pages/Profile';

const App = () => {
  const isAdmin = localStorage.getItem('isAdmin') === 'true';
  const isBranchmanager = localStorage.getItem('isBranchmanager') === 'true';
  const isClerk = localStorage.getItem('isClerk') === 'true';
  const isAdmin1 = localStorage.getItem('isAdmin1') === 'true';

  return (
    <Router>
      <Navbar />
      <Routes>
        {/* Public Routes */}
        <Route path="/" element={<Home />} />
        <Route path="/login" element={<Login />} />
        <Route path="/account/register" element={<Register />} />
        <Route path="/custregister" element={<CustomerRegister />} />
        <Route path="/dashboard" element={<Dashboard />} />
        <Route path="/apply-loan" element={<LoanApplication />} />
        <Route path="/loan-list" element={<LoanList />} />
        <Route path="/loan-details" element={<LoanDetails />} />
        <Route path="/interest-calculator" element={<InterestCalculator />} />
        <Route path="/deposit" element={<DepositMoney />} />
        <Route path="/withdraw" element={<Withdraw />} />
        <Route path="/transfer" element={<Transfer />} />
        <Route path="/transreport" element={<TransactionReport />} />
        <Route path="/details" element={<ClerkDetail />} />
        <Route path="/profile" element={<Profile />} />

        {/* Protected Payment Route */}
        <Route
          path="/payment"
          element={
            <ProtectedUserRoute>
              <PaymentProcessing />
            </ProtectedUserRoute>
          }
        />

        {/* Admin Routes */}
        <Route path="/admin-login" element={<AdminLogin />} />
        <Route path="/admin" element={isAdmin ? <AdminPanel /> : <Navigate to="/admin-login" />} />
        <Route path="/admin1" element={isAdmin1 ? <AdminPanel1 /> : <Navigate to="/admin-login" />} />

        {/* Clerk Route */}
        <Route path="/clerk" element={isClerk ? <ClerkPanel /> : <Navigate to="/admin-login" />} />

        {/* Branch Manager Routes */}
        <Route path="/branchmanager" element={isBranchmanager ? <BranchPanel /> : <Navigate to="/admin-login" />} />
        <Route path="/customer-details" element={<UserList />} />
        <Route path="/loan-status" element={<LoanStatus />} />
        <Route path="/approve-loan" element={<ApproveLoan />} />
        <Route path="/approve-account" element={<AccountDetails />} />
      </Routes>
    </Router>
  );
};

export default App;
