import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";
import "../css/Compose.css";

function Compose() {

    const navigate = useNavigate();

    const [receiverEmail, setReceiverEmail] = useState("");
    const [subject, setSubject] = useState("");
    const [message, setMessage] = useState("");
    const [file, setFile] = useState(null);

    const [users, setUsers] = useState([]);
    const [searchUser, setSearchUser] = useState("");
    const [showDropdown, setShowDropdown] = useState(false);

    // ===== AI Assistant state =====
    const [showAiPanel, setShowAiPanel] = useState(false);
    const [aiPurpose, setAiPurpose] = useState("");
    const [aiTone, setAiTone] = useState("Formal");
    const [aiLoading, setAiLoading] = useState(false);
    const [aiError, setAiError] = useState("");

    useEffect(() => {

        fetchUsers();

    }, []);

    const fetchUsers = async () => {

        try {

            const response = await api.get("/users/all");

            setUsers(response.data);

        }
        catch (error) {

            console.log("GET USERS ERROR", error);

        }

    };

    const filteredUsers = users.filter((user) => {

        const value = searchUser.toLowerCase();

        return (
            user.email.toLowerCase().includes(value) ||
            user.fullName.toLowerCase().includes(value)
        );

    });

    const selectUser = (user) => {

        setReceiverEmail(user.email);

        setSearchUser(
            `${user.fullName} (${user.email})`
        );

        setShowDropdown(false);

    };

    const sendMail = async () => {

        try {

            const formData = new FormData();

            formData.append(
                "receiverEmail",
                receiverEmail
            );

            formData.append(
                "subject",
                subject
            );

            formData.append(
                "message",
                message
            );

            if (file) {

                formData.append(
                    "file",
                    file
                );

            }

            await api.post(
                "/mail/send",
                formData,
                {
                    headers: {
                        "Content-Type": "multipart/form-data"
                    }
                }
            );

            alert("Mail Sent Successfully ✅");

            navigate("/home");

            window.location.reload();

        }
        catch (error) {

            console.log(
                "SEND MAIL ERROR",
                error
            );

            alert("Mail Send Failed ❌");

        }

    };

    // ===============================
    // AI: Write Email
    // ===============================

    const aiWriteEmail = async () => {

        if (!aiPurpose.trim()) {
            setAiError("Please describe what the email is about first.");
            return;
        }

        setAiError("");
        setAiLoading(true);

        try {

            const response = await api.post(
                "/ai/writer/generate",
                null,
                {
                    params: {
                        purpose: aiPurpose,
                        input: aiPurpose,
                        tone: aiTone
                    }
                }
            );

            setMessage(response.data.generatedEmail);

            if (!subject) {
                setSubject(aiPurpose);
            }

        }
        catch (error) {

            console.log("AI WRITE ERROR", error);
            setAiError("AI could not generate the email. Please try again.");

        }
        finally {

            setAiLoading(false);

        }

    };

    // ===============================
    // AI: Fix Grammar
    // ===============================

    const aiFixGrammar = async () => {

        if (!message.trim()) {
            setAiError("Write something in the message box first.");
            return;
        }

        setAiError("");
        setAiLoading(true);

        try {

            const response = await api.post(
                "/ai/grammar/fix",
                null,
                {
                    params: {
                        text: message,
                        language: "English"
                    }
                }
            );

            setMessage(response.data.correctedText);

        }
        catch (error) {

            console.log("AI GRAMMAR ERROR", error);
            setAiError("AI could not fix grammar right now. Please try again.");

        }
        finally {

            setAiLoading(false);

        }

    };

    // ===============================
    // AI: Change Tone
    // ===============================

    const aiChangeTone = async () => {

        if (!message.trim()) {
            setAiError("Write something in the message box first.");
            return;
        }

        setAiError("");
        setAiLoading(true);

        try {

            const response = await api.post(
                "/ai/tone/change",
                null,
                {
                    params: {
                        text: message,
                        tone: aiTone
                    }
                }
            );

            setMessage(response.data.changedText);

        }
        catch (error) {

            console.log("AI TONE ERROR", error);
            setAiError("AI could not change the tone right now. Please try again.");

        }
        finally {

            setAiLoading(false);

        }

    };

    return (

        <div className="compose">

            <h1>
                ✏️ Compose Mail
            </h1>

            <div
                style={{
                    position: "relative",
                    width: "100%"
                }}
            >

                <input

                    type="text"

                    placeholder="Search User"

                    value={searchUser}

                    onChange={(e) => {

                        setSearchUser(e.target.value);

                        setReceiverEmail("");

                        setShowDropdown(true);

                    }}

                    onFocus={() => setShowDropdown(true)}

                />

                {

                    showDropdown && searchUser !== "" && (

                        <div
                            style={{
                                width: "100%",
                                maxHeight: "220px",
                                overflowY: "auto",
                                border: "1px solid #ccc",
                                borderRadius: "6px",
                                background: "#fff",
                                position: "absolute",
                                zIndex: 1000
                            }}
                        >

                            {

                                filteredUsers.length > 0 ? (

                                    filteredUsers.map((user) => (

                                        <div

                                            key={user.id}

                                            onClick={() => selectUser(user)}

                                            style={{
                                                padding: "10px",
                                                cursor: "pointer",
                                                borderBottom: "1px solid #eee"
                                            }}

                                        >

                                            <strong>
                                                {user.fullName}
                                            </strong>

                                            <br />

                                            <span>
                                                {user.email}
                                            </span>

                                        </div>

                                    ))

                                ) : (

                                    <div
                                        style={{
                                            padding: "10px"
                                        }}
                                    >
                                        No User Found
                                    </div>

                                )

                            }

                        </div>

                    )

                }

            </div>

            <input

                type="email"

                placeholder="Receiver Email"

                value={receiverEmail}

                onChange={
                    (e) => setReceiverEmail(e.target.value)
                }

            />

            <input

                type="text"

                placeholder="Subject"

                value={subject}

                onChange={
                    (e) => setSubject(e.target.value)
                }

            />

            {/* ===== AI Assistant Toggle ===== */}

            <button
                type="button"
                className="ai-toggle-btn"
                onClick={() => setShowAiPanel(!showAiPanel)}
            >
                {showAiPanel ? "✨ Hide AI Assistant" : "✨ AI Assistant"}
            </button>

            {

                showAiPanel && (

                    <div className="ai-panel">

                        <h3>✨ AI Writing Assistant</h3>

                        <input
                            type="text"
                            placeholder="What is this email about? (e.g. Requesting 2 days leave)"
                            value={aiPurpose}
                            onChange={(e) => setAiPurpose(e.target.value)}
                        />

                        <select
                            value={aiTone}
                            onChange={(e) => setAiTone(e.target.value)}
                        >
                            <option value="Formal">Formal</option>
                            <option value="Friendly">Friendly</option>
                            <option value="Business">Business</option>
                            <option value="Casual">Casual</option>
                        </select>

                        <div className="ai-buttons-row">

                            <button
                                type="button"
                                onClick={aiWriteEmail}
                                disabled={aiLoading}
                            >
                                {aiLoading ? "Generating..." : "🪄 Write Email with AI"}
                            </button>

                            <button
                                type="button"
                                onClick={aiFixGrammar}
                                disabled={aiLoading}
                            >
                                {aiLoading ? "Working..." : "✅ Fix Grammar"}
                            </button>

                            <button
                                type="button"
                                onClick={aiChangeTone}
                                disabled={aiLoading}
                            >
                                {aiLoading ? "Working..." : "🎭 Rewrite in Selected Tone"}
                            </button>

                        </div>

                        {

                            aiError && (
                                <p className="ai-error">{aiError}</p>
                            )

                        }

                    </div>

                )

            }

            <textarea

                placeholder="Write your message"

                value={message}

                onChange={
                    (e) => setMessage(e.target.value)
                }

            />

            <input

                type="file"

                onChange={
                    (e) => setFile(e.target.files[0])
                }

            />

            <button onClick={sendMail}>

                Send 📩

            </button>

        </div>

    );

}

export default Compose;