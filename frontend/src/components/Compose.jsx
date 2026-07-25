import { useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";
import "../css/Home.css";


function Compose(){


const navigate = useNavigate();


const [receiverEmail,setReceiverEmail] = useState("");
const [subject,setSubject] = useState("");
const [message,setMessage] = useState("");




const sendMail = async()=>{


try{


await api.post("/mail/send",{

    receiverEmail,
    subject,
    message

});



alert("Mail Sent Successfully ✅");


// refresh after send
navigate("/home");


}
catch(error){


console.log(error);

alert("Mail Send Failed ❌");


}


};





return(


<div className="compose-box">


<h1>
✏️ Compose Mail
</h1>



<input

type="email"

placeholder="Receiver Email"

value={receiverEmail}

onChange={(e)=>setReceiverEmail(e.target.value)}

/>




<input

type="text"

placeholder="Subject"

value={subject}

onChange={(e)=>setSubject(e.target.value)}

/>




<textarea

placeholder="Write your message..."

value={message}

onChange={(e)=>setMessage(e.target.value)}

></textarea>




<input

type="file"

/>





<button onClick={sendMail}>

Send 📤

</button>



</div>


);


}


export default Compose;