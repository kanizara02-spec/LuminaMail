import {
    BrowserRouter,
    Routes,
    Route,
    Navigate
}
from "react-router-dom";

import Register from "./pages/Register";
import Login from "./pages/Login";
import Home from "./pages/Home";
import Compose from "./pages/Compose";
import Sent from "./pages/Sent";
import Starred from "./pages/Starred";
import Trash from "./pages/Trash";
import Profile from "./pages/Profile";
import Drafts from "./pages/Drafts";

function App() {

    return (

        <BrowserRouter>

            <Routes>

                <Route
                    path="/"
                    element={<Navigate to="/login" />}
                />

                <Route
                    path="/login"
                    element={<Login />}
                />

                <Route
                    path="/home"
                    element={<Home />}
                />

                <Route
                    path="/compose"
                    element={<Compose />}
                />

                <Route
                    path="/drafts"
                    element={<Drafts />}
                />

                <Route
                    path="/sent"
                    element={<Sent />}
                />

                <Route
                    path="/starred"
                    element={<Starred />}
                />

                <Route
                    path="/trash"
                    element={<Trash />}
                />

                <Route
                    path="/profile"
                    element={<Profile />}
                />

                <Route
                    path="/register"
                    element={<Register />}
                />

            </Routes>

        </BrowserRouter>

    );

}

export default App;