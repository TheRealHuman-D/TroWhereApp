const Input = ({ type, label, onChange, value }) => {
  return (
    <div className="flex h-15 max-h-25 w-8/10 flex-row items-center justify-start gap-2.5">
      <label className="font-bold text-white" htmlFor="name">
        {label}
      </label>
      <input
        className="rounded-md border text-white"
        type={type}
        value={value}
        onChange={onChange}
      />
    </div>
  );
};

export default Input;
