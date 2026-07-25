
import "../css/MailList.css";
const mails = [

  {
    id:1,
    sender:"Amazon",
    subject:"Your Order has been shipped",
    time:"10:45 AM"
  },

  {
    id:2,
    sender:"Google",
    subject:"Security Alert",
    time:"Yesterday"
  },

  {
    id:3,
    sender:"GitHub",
    subject:"Pull Request Review",
    time:"Jul 23"
  },

  {
    id:4,
    sender:"LinkedIn",
    subject:"New Job Opportunity",
    time:"Jul 22"
  }

];

function MailList() {

  return (

    <div className="mail-list">

      {

        mails.map((mail)=>(

          <div
            className="mail-item"
            key={mail.id}
          >

            <div>

              <h3>{mail.sender}</h3>

              <p>{mail.subject}</p>

            </div>

            <span>{mail.time}</span>

          </div>

        ))

      }

    </div>

  );

}

export default MailList;