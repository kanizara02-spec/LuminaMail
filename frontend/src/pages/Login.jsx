import { useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";
import "./Login.css";
import logo from "../assets/OIP.jpg";

function Login() {

    const navigate = useNavigate();

    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [showPassword, setShowPassword] = useState(false);
    const [loading, setLoading] = useState(false);

    const handleLogin = async () => {

        if (email.trim() === "" || password.trim() === "") {

            alert("Please fill all fields.");
            return;

        }

        const emailPattern =
            /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

        if (!emailPattern.test(email)) {

            alert("Please enter a valid email address.");
            return;

        }

        try {

            setLoading(true);

            const response = await api.post(
                "/users/login",
                {
                    email,
                    password
                }
            );

            if (response.data.token) {

                localStorage.setItem(
                    "token",
                    response.data.token
                );

                const profile =
                    await api.get("/users/profile");

                localStorage.setItem(
                    "user",
                    JSON.stringify(profile.data)
                );

                alert("Login Success ✅");

                navigate("/home");

            } else {

                alert("Invalid Email or Password ❌");

            }

        }
        catch (error) {

            console.log(error);

            alert("Invalid Email or Password ❌");

        }
        finally {

            setLoading(false);

        }

    };

    return (

        <div className="login-container">

            <div className="left-side">

                <img
                    src="/images/login.png"
                    alt="Login"
                    className="login-image"
                />

            </div>

            <div className="right-side">

                <div className="login-box">

                    <img
                        src={logo}
                        alt="MiniMail Logo"
                        className="logo"
                    />

                    <h1>MiniMail</h1>

                    <p>
                        Sign in to continue
                    </p>

                    <input
                        type="email"
                        placeholder="Enter Email"
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                    />

                    <input
                        type={showPassword ? "text" : "password"}
                        placeholder="Enter Password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                    />

                    <label
                        style={{
                            display: "flex",
                            alignItems: "center",
                            gap: "8px",
                            marginBottom: "15px",
                            cursor: "pointer"
                        }}
                    >
                        <input
                            type="checkbox"
                            checked={showPassword}
                            onChange={() =>
                                setShowPassword(!showPassword)
                            }
                        />
                        Show Password
                    </label>

                    <button
                        onClick={handleLogin}
                        disabled={loading}
                    >
                        {
                            loading
                                ? "Logging in..."
                                : "Login"
                        }
                    </button>

                    <p
                        style={{
                            cursor: "pointer",
                            color: "#007bff",
                            marginTop: "15px"
                        }}
                        onClick={() => navigate("/register")}
                    >
                        Create New Account
                    </p>

                </div>

            </div>

        </div>

    );

}

export default Login;