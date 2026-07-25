import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";
import "../css/Home.css";
import logo from "../assets/OIP.jpg";

function Starred() {

    const navigate = useNavigate();

    const [mails, setMails] = useState([]);

    useEffect(() => {
        loadStarred();
    }, []);

    const loadStarred = () => {

        api.get("/mail/starred")
            .then((res) => {
                setMails(res.data);
            })
            .catch((err) => {
                console.log(err);
            });

    };

    const deleteMail = async (id) => {

        try {

            await api.put(`/mail/delete/${id}`);

            alert("Mail moved to Trash 🗑");

            loadStarred();

        } catch (err) {

            console.log(err);

        }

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

                <h1>⭐ Starred Mails</h1>

                {
                    mails.length === 0 ?

                        <p>No Starred Mails</p>

                        :

                        mails.map((mail) => (

                            <div
                                className="mail-card"
                                key={mail.id}
                            >

                                <h3>{mail.subject}</h3>

                                <p>
                                    From : {mail.senderEmail}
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

                                <button
                                    onClick={() => deleteMail(mail.id)}
                                >
                                    🗑 Move to Trash
                                </button>

                            </div>

                        ))

                }

            </div>

        </div>

    );

}

export default Starred;