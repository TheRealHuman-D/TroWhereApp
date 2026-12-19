const baseUrl = "http://localhost:8080/api/user/";

const loginRequest = async (loginRecord) => {
  // Must return Promise to Component handle
  const response = await fetch(`${baseUrl}login`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(loginRecord),
  });
  if (response.status !== 200) {
    throw new Error("Error");
  }
  const data = await response.json();
  return await data;
};
export default {
  loginRequest,
};
