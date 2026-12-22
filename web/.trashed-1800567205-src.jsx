import React, {useState} from 'react';
import {createRoot} from 'react-dom/client';
import './style.css';

function App() {
  const [amount,setAmount] = useState('');
  const [phone,setPhone] = useState('');
  const [show,setShow] = useState(false);
  const validAmount = Number(amount) > 0 && Number(amount) <= 250000;
  const validPhone = /^(?:07|01)\\d{8}$/.test(phone.replace(/\\s/g,''));
  function submit(e){e.preventDefault(); if(validAmount && validPhone) setShow(true);}
  return <main className="shell">
    <header><div className="mark">K</div><div><h1>Kipngetich Koskei</h1><p>Simple, convenient payment instructions</p></div></header>
    <section className="panel">
      <div className="tag">M-PESA · KENYA</div>
      <h2>Make a payment</h2>
      <p className="muted">Enter the amount and your Safaricom number to view the payment instructions.</p>
      <form onSubmit={submit}>
        <label>Amount (KES)</label>
        <input type="number" min="1" max="250000" step="1" placeholder="e.g. 1000" value={amount} onChange={e=>{setAmount(e.target.value);setShow(false)}} required/>
        <label>Your Safaricom number</label>
        <input inputMode="tel" placeholder="07XXXXXXXX or 01XXXXXXXX" value={phone} onChange={e=>{setPhone(e.target.value);setShow(false)}} required/>
        <button disabled={!validAmount || !validPhone}>Continue</button>
      </form>
      {show && <div className="instructions"><h3>Payment instructions</h3><p><b>Recipient number:</b> [ADD VERIFIED RECEIVING NUMBER]</p><p><b>Amount:</b> KES {Number(amount).toLocaleString('en-KE')}</p><p>On your phone, open M-PESA → Send Money, enter the verified recipient number and amount, then confirm in the official M-PESA menu.</p><p className="warning">Demo only: no payment has been initiated or verified. Never share your M-PESA PIN or enter it on this page.</p></div>}
      <p className="fine">This prototype does not collect PINs or process payments.</p>
    </section>
    <footer>Need help? Contact the payment recipient directly to confirm the correct number before sending.</footer>
  </main>
}
createRoot(document.getElementById('root')).render(<App/>);
