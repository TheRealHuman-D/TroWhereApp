import { useState } from "react";
import LoginForm from "./components/LoginForm";
import services from "./services/service";

function App() {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");

  const handleUsernameChange = (event) => setUsername(event.target.value);
  const handlePasswordChange = (event) => setPassword(event.target.value);

  const handleSubmit = (event) => {
    event.preventDefault();
    const loginRecord = {
      username,
      password,
    };
    try {
      const data = services.loginRequest(loginRecord);
      console.log(data);
      setUsername("");
      setPassword("");
    } catch (error) {
      console.log(error.message);
    }
  };

  return (
    <div
      className="bg-primary-light container flex h-full max-h-200 flex-col items-center
        justify-center rounded-xl px-5 py-4"
    >
      <h1 className="py-2.5 text-2xl font-bold text-white">Đăng nhập</h1>
      <LoginForm
        valueUsername={username}
        valuePassword={password}
        onChangeUsername={(event) => handleUsernameChange(event)}
        onChangePassword={(event) => handlePasswordChange(event)}
        submit={(event) => handleSubmit(event)}
      />
    </div>
  );
}

export default App;
