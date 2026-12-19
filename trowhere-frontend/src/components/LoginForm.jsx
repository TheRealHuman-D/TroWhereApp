import Input from "./Input";

const LoginForm = ({
  valueUsername,
  valuePassword,
  onChangeUsername,
  onChangePassword,
  submit,
}) => {
  return (
    <form
      className="flex h-7/10 w-8/10 flex-col items-center justify-center gap-4"
      action="post"
      onSubmit={submit}
    >
      <Input
        type="text"
        label="Username"
        value={valueUsername}
        onChange={onChangeUsername}
      />
      <Input
        type="password"
        label="Password"
        value={valuePassword}
        onChange={onChangePassword}
      />
      <button type="submit">Login</button>
    </form>
  );
};

export default LoginForm;
