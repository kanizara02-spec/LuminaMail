import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";
import "../css/Home.css";
import logo from "../assets/OIP.jpg";

function Sent() {

    const navigate = useNavigate();

    const [mails, setMails] = useState([]);

    useEffect(() => {
        loadSent();
    }, []);

    const loadSent = () => {

        api.get("/mail/sent")
            .then((res) => {

                setMails(res.data);

            })
            .catch((err) => {

                console.log(err);

            });

    };

    const logout = () => {

        localStorage.removeItem("token");
        localStorage.removeItem("user");

        navigate("/login");

    };

    return (

        <div className="home">

            <div className="sidebar">

                <div className="logo">

                    <img
                        src={logo}
                        alt="MiniMail"
                    />

                    <h1>MiniMail</h1>

                </div>

                <button onClick={() => navigate("/compose")}>
                    ✏️ Compose
                </button>

                <button onClick={() => navigate("/home")}>
                    📥 Inbox
                </button>

                <button onClick={() => navigate("/sent")}>
                    📤 Sent
                </button>

                <button onClick={() => navigate("/starred")}>
                    ⭐ Starred
                </button>

                <button onClick={() => navigate("/trash")}>
                    🗑 Trash
                </button>

                <button onClick={logout}>
                    🚪 Logout
                </button>

            </div>

            <div className="content">

                <h1>📤 Sent Mails</h1>

                {
                    mails.length === 0 ?

                        <p>No Sent Mails</p>

                        :

                        mails.map((mail) => (

                            <div
                                className="mail-card"
                                key={mail.id}
                                style={{
                                    display: "block",
                                    width: "100%",
                                    marginBottom: "20px"
                                }}
                            >

                                <h3>{mail.subject}</h3>

                                <p>
                                    To : {mail.receiverEmail}
                                </p>

                                <p>
                                    {mail.message}
                                </p>

                                {
                                    mail.attachmentName && (
                                        <p>
                                            📎 {mail.attachmentName}
                                        </p>
                                    )
                                }

                            </div>

                        ))
                }

            </div>

        </div>

    );

}

export default Sent;