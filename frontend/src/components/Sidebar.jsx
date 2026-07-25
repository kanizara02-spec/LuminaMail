import "../css/Sidebar.css";
import { useNavigate } from "react-router-dom";

function Sidebar() {

    const navigate = useNavigate();

    return (

        <div className="sidebar">

            <button
                onClick={() => navigate("/home")}
            >
                ✉ Inbox
            </button>

            <button
                onClick={() => navigate("/compose")}
            >
                📝 Compose
            </button>

            <button
                onClick={() => navigate("/drafts")}
            >
                📄 Drafts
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

        </div>

    );

}

export default Sidebar;