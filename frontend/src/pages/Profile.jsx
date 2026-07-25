import { useEffect, useState } from "react";
import api from "../services/api";
import "../css/Profile.css";


function Profile() {


    const [user, setUser] = useState(null);

    const [fullName, setFullName] = useState("");

    const [image, setImage] = useState(null);


    const [oldPassword, setOldPassword] = useState("");

    const [newPassword, setNewPassword] = useState("");

    const [confirmPassword, setConfirmPassword] = useState("");


    const [showOldPassword, setShowOldPassword] = useState(false);

    const [showNewPassword, setShowNewPassword] = useState(false);

    const [showConfirmPassword, setShowConfirmPassword] = useState(false);





    useEffect(() => {

        loadProfile();

    }, []);





    const loadProfile = async () => {

        try {

            const response =
                await api.get("/profile");


            setUser(response.data);

            setFullName(
                response.data.fullName
            );


        }
        catch(error){

            console.log(
                "PROFILE LOAD ERROR",
                error
            );

        }

    };







    const updateProfile = async () => {


        try {


            const formData =
                new FormData();


            formData.append(
                "fullName",
                fullName
            );



            await api.put(
                "/profile/update",
                formData
            );



            alert(
                "Profile Updated Successfully ✅"
            );


            loadProfile();


        }
        catch(error){


            console.log(
                "UPDATE PROFILE ERROR",
                error
            );


            alert(
                "Profile Update Failed ❌"
            );


        }


    };









    const uploadImage = async () => {


        try {


            const formData =
                new FormData();



            formData.append(
                "file",
                image
            );



            await api.put(
                "/profile/image",
                formData,
                {
                    headers:{
                        "Content-Type":
                        "multipart/form-data"
                    }
                }
            );



            alert(
                "Profile Image Updated ✅"
            );


            loadProfile();


        }
        catch(error){


            console.log(
                "IMAGE UPLOAD ERROR",
                error
            );


        }


    };









    const validatePassword = (password) => {


        const passwordPattern =
            /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?&#])[A-Za-z\d@$!%*?&#]{8,}$/;



        return passwordPattern.test(password);


    };









    const changePassword = async () => {



        if(!validatePassword(newPassword)){


            alert(
                "Password must contain:\n\n" +
                "• Minimum 8 characters\n" +
                "• One uppercase letter\n" +
                "• One lowercase letter\n" +
                "• One number\n" +
                "• One special character"
            );


            return;


        }






        if(newPassword !== confirmPassword){


            alert(
                "New Password and Confirm Password do not match ❌"
            );


            return;


        }








        try {


            const formData =
                new FormData();



            formData.append(
                "oldPassword",
                oldPassword
            );


            formData.append(
                "newPassword",
                newPassword
            );



            const response =
                await api.put(
                    "/profile/password",
                    formData
                );



            alert(
                response.data
            );



            setOldPassword("");

            setNewPassword("");

            setConfirmPassword("");



        }
        catch(error){


            console.log(
                "PASSWORD ERROR",
                error
            );


            alert(
                "Password Change Failed ❌"
            );


        }


    };









    if(!user){

        return(

            <h2>
                Loading Profile...
            </h2>

        );

    }









    return(


        <div className="profile">


            <h1>
                👤 My Profile
            </h1>





            <div className="profile-card">






                {

                    user.profileImage ?


                    <img

                        src={
                            `http://localhost:8080/${user.profileImage}`
                        }

                        alt="Profile"

                        className="profile-image"

                    />


                    :


                    <div className="default-image">

                        👤

                    </div>


                }








                <h3>
                    {user.email}
                </h3>








                <input

                    type="text"

                    value={fullName}

                    onChange={
                        (e)=>
                        setFullName(
                            e.target.value
                        )
                    }

                    placeholder="Full Name"

                />






                <button
                    onClick={updateProfile}
                >

                    Save Name 💾

                </button>








                <input

                    type="file"

                    onChange={
                        (e)=>
                        setImage(
                            e.target.files[0]
                        )
                    }

                />






                <button
                    onClick={uploadImage}
                >

                    Upload Photo 🖼️

                </button>









                <hr />








                <h2>
                    Change Password 🔐
                </h2>







                <div>


                    <input

                        type={
                            showOldPassword
                            ?
                            "text"
                            :
                            "password"
                        }

                        placeholder="Old Password"

                        value={oldPassword}

                        onChange={
                            (e)=>
                            setOldPassword(
                                e.target.value
                            )
                        }

                    />


                    <button

                        onClick={() =>
                            setShowOldPassword(
                                !showOldPassword
                            )
                        }

                    >

                        {
                            showOldPassword
                            ?
                            "🙈"
                            :
                            "👁️"
                        }

                    </button>


                </div>








                <div>


                    <input

                        type={
                            showNewPassword
                            ?
                            "text"
                            :
                            "password"
                        }

                        placeholder="New Password"

                        value={newPassword}

                        onChange={
                            (e)=>
                            setNewPassword(
                                e.target.value
                            )
                        }

                    />



                    <button

                        onClick={() =>
                            setShowNewPassword(
                                !showNewPassword
                            )
                        }

                    >

                        {
                            showNewPassword
                            ?
                            "🙈"
                            :
                            "👁️"
                        }


                    </button>


                </div>









                <div>


                    <input

                        type={
                            showConfirmPassword
                            ?
                            "text"
                            :
                            "password"
                        }

                        placeholder="Confirm New Password"

                        value={confirmPassword}

                        onChange={
                            (e)=>
                            setConfirmPassword(
                                e.target.value
                            )
                        }

                    />



                    <button

                        onClick={() =>
                            setShowConfirmPassword(
                                !showConfirmPassword
                            )
                        }

                    >

                        {
                            showConfirmPassword
                            ?
                            "🙈"
                            :
                            "👁️"
                        }


                    </button>


                </div>








                <button
                    onClick={changePassword}
                >

                    Change Password 🔑

                </button>







            </div>


        </div>


    );


}


export default Profile;