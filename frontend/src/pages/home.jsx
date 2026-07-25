import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";
import "../css/Home.css";
import logo from "../assets/OIP.jpg";

function Home() {

    const navigate = useNavigate();

    const [user, setUser] = useState(null);
    const [mails, setMails] = useState([]);
    const [search, setSearch] = useState("");


    useEffect(() => {

        loadProfile();
        loadInbox();

    }, []);



    const loadProfile = () => {

        api.get("/users/profile")
            .then(res => {

                setUser(res.data);

            })
            .catch(err => {

                console.log(err);

            });

    };



    const loadInbox = () => {

        api.get("/mail/inbox")
            .then(res => {

                setMails(res.data);

            })
            .catch(err => {

                console.log(err);

            });

    };



    const logout = () => {

        localStorage.removeItem("token");
        localStorage.removeItem("user");

        navigate("/login");

    };



    const deleteMail = async (id) => {

        try {

            await api.put(`/mail/delete/${id}`);

            alert("Mail Deleted 🗑️");

            loadInbox();

        }
        catch(error) {

            console.log(error);

        }

    };



    const starMail = async (id) => {

        try {

            await api.put(`/mail/star/${id}`);

            alert("Added to Star ⭐");

            loadInbox();

        }
        catch(error) {

            console.log(error);

        }

    };



    const filteredMails = mails.filter((mail) => {

        return (

            mail.subject.toLowerCase().includes(search.toLowerCase()) ||

            mail.senderEmail.toLowerCase().includes(search.toLowerCase()) ||

            mail.message.toLowerCase().includes(search.toLowerCase())

        );

    });



    return (

        <div className="home">


            <div className="sidebar">


                <div className="logo">

                    <img
                        src={logo}
                        alt="MiniMail"
                    />

                    <h1>
                        MiniMail
                    </h1>

                </div>



                <button
                    onClick={() => navigate("/compose")}
                >
                    ✏️ Compose
                </button>



                <button
                    onClick={() => navigate("/home")}
                >
                    📥 Inbox
                </button>



                <button
                    onClick={() => navigate("/sent")}
                >
                    📤 Sent
                </button>



                <button
                    onClick={() => navigate("/starred")}
                >
                    ⭐ Starred
                </button>



                <button
                    onClick={() => navigate("/trash")}
                >
                    🗑 Trash
                </button>



                <button
                    onClick={() => navigate("/profile")}
                >
                    👤 Profile
                </button>



                <button
                    onClick={logout}
                >
                    🚪 Logout
                </button>



            </div>




            <div className="content">


                <h1>
                    Welcome {user?.fullName} 👋
                </h1>



                <input

                    type="text"

                    placeholder="🔍 Search mails..."

                    value={search}

                    onChange={(e) => setSearch(e.target.value)}

                    style={{

                        width: "100%",

                        padding: "12px",

                        margin: "20px 0",

                        borderRadius: "10px",

                        border: "1px solid #ccc",

                        fontSize: "16px"

                    }}

                />



                <h2>
                    Inbox
                </h2>



                {

                    filteredMails.length === 0 ?

                    <p>
                        No mails found
                    </p>

                    :

                    filteredMails.map(mail => (

                        <div

                            className="mail-card"

                            key={mail.id}

                        >


                            <h3>
                                {mail.subject}
                            </h3>



                            <p>
                                From : {mail.senderEmail}
                            </p>



                            <p>
                                {mail.message}
                            </p>




                            {

                                mail.attachmentName &&

                                <p>
                                    📎 Attachment : {mail.attachmentName}
                                </p>

                            }





                            <div className="actions">


                                <button

                                    onClick={() => starMail(mail.id)}

                                >
                                    ⭐ Star
                                </button>




                                <button

                                    onClick={() => deleteMail(mail.id)}

                                >
                                    🗑 Delete
                                </button>




                                <button>
                                    ✏️ Edit
                                </button>



                            </div>



                        </div>


                    ))

                }



            </div>



        </div>

    );

}


export default Home;