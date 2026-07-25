
import "../css/Navbar.css";
function Navbar() {
  return (
    <div className="navbar">

      <div className="logo">
        MiniMail
      </div>

      <div className="search-box">
        <input
          type="text"
          placeholder="Search mail..."
        />
      </div>

      <div className="user">

        <span>🔔</span>

        <img
          src="https://i.pravatar.cc/150?img=12"
          alt="profile"
        />

      </div>

    </div>
  );
}

export default Navbar;