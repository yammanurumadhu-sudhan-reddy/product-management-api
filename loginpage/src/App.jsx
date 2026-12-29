
import React, { useState } from "react";
import "./App.css";

function App() {
  const [isLogin, setIsLogin] = useState(true);
  const [showPassword, setShowPassword] = useState(false);
  const [remember, setRemember] = useState(false);

  const [form, setForm] = useState({
    name: "",
    email: "",
    password: "",
    confirmPassword: "",
  });

  const handleChange = (e) => {
    setForm({
      ...form,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = (e) => {
    e.preventDefault();

    if (!isLogin && form.password !== form.confirmPassword) {
      alert("Passwords do not match!");
      return;
    }

    console.log("Form Data:", form);
    console.log("Remember Me:", remember);

    alert(isLogin ? "Login UI submitted!" : "Register UI submitted!");
  };

  return (
    <div className="auth-wrapper">
      <div className="auth-container">

        {/* LEFT SIDE */}

        <div className="visual-panel">

          <div className="brand">
            <div className="brand-icon">🛍️</div>
            <h2>Eazy<span>Store</span></h2>
          </div>

          <div className="welcome-content">
            <h1>
              Welcome <span>Back!</span>
            </h1>

            <p>
              Sign in to continue your shopping journey
              with amazing deals and offers.
            </p>
          </div>

          <div className="shopping-scene">

            <div className="floating-icon tag">🏷️</div>
            <div className="floating-icon heart">💗</div>
            <div className="floating-icon star">⭐</div>
            <div className="floating-icon sparkle">✦</div>

            <div className="platform">
              <div className="platform-glow"></div>
            </div>

            <div className="cart">
              <div className="cart-handle"></div>

              <div className="bag bag-one">
                <div className="bag-handle"></div>
                <span>✦</span>
              </div>

              <div className="bag bag-two">
                <div className="bag-handle"></div>
                <span>♡</span>
              </div>

              <div className="bag bag-three">
                <div className="bag-handle"></div>
                <span>★</span>
              </div>

              <div className="cart-basket">
                <div className="cart-line"></div>
                <div className="cart-line"></div>
                <div className="cart-line"></div>
              </div>

              <div className="cart-wheel wheel-one"></div>
              <div className="cart-wheel wheel-two"></div>
            </div>

          </div>

          <div className="features">
            <div className="feature">
              <span>⚡</span>
              <p>Fast & Secure</p>
            </div>

            <div className="feature">
              <span>🛡️</span>
              <p>Trusted by Millions</p>
            </div>

            <div className="feature">
              <span>🎧</span>
              <p>24/7 Support</p>
            </div>
          </div>

        </div>

        {/* RIGHT SIDE */}

        <div className="form-panel">

          <div className="form-top">

            <div className="toggle-wrapper">
              <button
                className={isLogin ? "toggle active" : "toggle"}
                onClick={() => setIsLogin(true)}
              >
                Login
              </button>

              <button
                className={!isLogin ? "toggle active" : "toggle"}
                onClick={() => setIsLogin(false)}
              >
                Register
              </button>
            </div>

          </div>

          <div className="form-content" key={isLogin ? "login" : "register"}>

            <h1>
              {isLogin ? "Login to Your Account" : "Create Your Account"}
            </h1>

            <p className="form-subtitle">
              {isLogin
                ? "Enter your email and password to continue"
                : "Join us and start your shopping journey"}
            </p>

            <form onSubmit={handleSubmit}>

              {!isLogin && (
                <div className="input-group">
                  <span className="input-icon">👤</span>

                  <input
                    type="text"
                    name="name"
                    placeholder="Full Name"
                    value={form.name}
                    onChange={handleChange}
                    required
                  />
                </div>
              )}

              <div className="input-group">
                <span className="input-icon">✉</span>

                <input
                  type="email"
                  name="email"
                  placeholder="Email Address"
                  value={form.email}
                  onChange={handleChange}
                  required
                />
              </div>

              <div className="input-group">
                <span className="input-icon">🔒</span>

                <input
                  type={showPassword ? "text" : "password"}
                  name="password"
                  placeholder="Password"
                  value={form.password}
                  onChange={handleChange}
                  required
                  minLength={6}
                />

                <button
                  type="button"
                  className="password-toggle"
                  onClick={() => setShowPassword(!showPassword)}
                >
                  {showPassword ? "Hide" : "Show"}
                </button>
              </div>

              {!isLogin && (
                <div className="input-group">
                  <span className="input-icon">🔐</span>

                  <input
                    type={showPassword ? "text" : "password"}
                    name="confirmPassword"
                    placeholder="Confirm Password"
                    value={form.confirmPassword}
                    onChange={handleChange}
                    required
                    minLength={6}
                  />
                </div>
              )}

              {isLogin && (
                <div className="form-options">

                  <label className="remember">
                    <input
                      type="checkbox"
                      checked={remember}
                      onChange={(e) => setRemember(e.target.checked)}
                    />

                    <span>Remember Me</span>
                  </label>

                  <button
                    type="button"
                    className="forgot-btn"
                    onClick={() => alert("Forgot Password UI")}
                  >
                    Forgot Password?
                  </button>

                </div>
              )}

              {!isLogin && (
                <label className="terms">
                  <input type="checkbox" required />
                  <span>I agree to the Terms & Conditions</span>
                </label>
              )}

              <button type="submit" className="submit-btn">

                {isLogin ? "Login" : "Create Account"}

                <span className="arrow">→</span>

              </button>

            </form>

            <div className="divider">
              <span></span>
              <p>or continue with</p>
              <span></span>
            </div>

            <div className="social-buttons">

              <button type="button" onClick={() => alert("Google UI")}>
                <span className="google-icon">G</span>
                Google
              </button>

              <button type="button" onClick={() => alert("GitHub UI")}>
                <span>◉</span>
                GitHub
              </button>

              <button type="button" onClick={() => alert("Microsoft UI")}>
                <span className="ms-icon">▦</span>
                Microsoft
              </button>

            </div>

            <div className="bottom-text">

              {isLogin
                ? "Don't have an account?"
                : "Already have an account?"}

              <button
                onClick={() => setIsLogin(!isLogin)}
              >
                {isLogin ? "Register here →" : "Login here →"}
              </button>

            </div>

          </div>

        </div>

      </div>
    </div>
  );
}

export default App;

