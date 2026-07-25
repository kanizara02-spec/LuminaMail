import { useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";
import "./Login.css";

function Register() {

    const navigate = useNavigate();

    const [fullName, setFullName] = useState("");
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [confirmPassword, setConfirmPassword] = useState("");
    const [showPassword, setShowPassword] = useState(false);

    const register = async () => {

        if (
            fullName.trim() === "" ||
            email.trim() === "" ||
            password.trim() === "" ||
            confirmPassword.trim() === ""
        ) {

            alert("Please fill all fields.");

            return;

        }

        const emailPattern =
            /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

        if (!emailPattern.test(email)) {

            alert("Enter a valid email address.");

            return;

        }

        const passwordPattern =
            /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@#$%^&*!]).{8,}$/;

        if (!passwordPattern.test(password)) {

            alert(
                "Password must contain:\n\n• Minimum 8 characters\n• One Uppercase\n• One Lowercase\n• One Number\n• One Special Character"
            );

            return;

        }

        if (password !== confirmPassword) {

            alert("Passwords do not match.");

            return;

        }

        try {

            await api.post("/users/register", {

                fullName,
                email,
                password

            });

            alert("Account Created Successfully ✅");

            navigate("/login");

        }
        catch (error) {

            console.log(error);

            alert("Registration Failed ❌");

        }

    };

    return (

        <div className="login-container">

            <div className="login-box">

                <h1>Create Account 📧</h1>

                <input
                    placeholder="Full Name"
                    value={fullName}
                    onChange={(e) => setFullName(e.target.value)}
                />

                <input
                    type="email"
                    placeholder="Email"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                />

                <input
                    type={showPassword ? "text" : "password"}
                    placeholder="Password"
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                />

                <input
                    type={showPassword ? "text" : "password"}
                    placeholder="Confirm Password"
                    value={confirmPassword}
                    onChange={(e) => setConfirmPassword(e.target.value)}
                />

                <label
                    style={{
                        display: "flex",
                        alignItems: "center",
                        gap: "8px",
                        margin: "10px 0",
                        cursor: "pointer"
                    }}
                >
                    <input
                        type="checkbox"
                        checked={showPassword}
                        onChange={() => setShowPassword(!showPassword)}
                    />
                    Show Password
                </label>

                <button onClick={register}>
                    Register
                </button>

                <p
                    style={{
                        marginTop: "15px",
                        cursor: "pointer",
                        color: "#007bff"
                    }}
                    onClick={() => navigate("/login")}
                >
                    Already have an account? Login
                </p>

            </div>

        </div>

    );

}

export default Register;