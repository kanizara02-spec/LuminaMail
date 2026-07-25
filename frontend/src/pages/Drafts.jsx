import { useEffect, useState } from "react";
import Sidebar from "../components/Sidebar";
import api from "../services/api";
import "../css/Home.css";

function Drafts() {

    const [drafts, setDrafts] = useState([]);

    useEffect(() => {
        fetchDrafts();
    }, []);

    const fetchDrafts = async () => {

        try {

            const response = await api.get("/mail/drafts");

            setDrafts(response.data);

        } catch (error) {

            console.log("DRAFT FETCH ERROR", error);

        }

    };

    return (

        <div className="home">

            <Sidebar />

            <div className="mail-container">

                <h2>📄 Draft Mails</h2>

                {
                    drafts.length === 0 ? (

                        <h3>No Drafts Found</h3>

                    ) : (

                        drafts.map((mail) => (

                            <div
                                key={mail.id}
                                className="mail-card"
                            >

                                <h3>{mail.subject}</h3>

                                <p>
                                    <strong>To:</strong> {mail.receiverEmail}
                                </p>

                                <p>{mail.message}</p>

                            </div>

                        ))

                    )
                }

            </div>

        </div>

    );

}

export default Drafts;