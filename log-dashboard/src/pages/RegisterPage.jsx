import { useState } from "react";
import axios from "axios";
import { useNavigate, Link } from "react-router-dom";

function RegisterPage() {

  const navigate = useNavigate();

  const [form, setForm] = useState({
    name: "",
    email: "",
    password: "",
  });

  const register = async () => {

    try {

      await axios.post(
        "http://localhost:8080/auth/register",
        form
      );

      alert("Registration Successful 🚀");

      navigate("/login");

    } catch (error) {

      alert("Registration Failed");
    }
  };

  return (

    <div className="min-h-screen flex justify-center items-center bg-slate-950 text-white">

      <div className="bg-slate-900 p-10 rounded-2xl w-[450px]">

        <h1 className="text-4xl font-bold mb-8 text-center">
          Register
        </h1>

        <input
          placeholder="Name"
          className="w-full p-4 rounded-xl bg-slate-800 mb-4"
          onChange={(e) =>
            setForm({
              ...form,
              name: e.target.value,
            })
          }
        />

        <input
          placeholder="Email"
          className="w-full p-4 rounded-xl bg-slate-800 mb-4"
          onChange={(e) =>
            setForm({
              ...form,
              email: e.target.value,
            })
          }
        />

        <input
          type="password"
          placeholder="Password"
          className="w-full p-4 rounded-xl bg-slate-800 mb-6"
          onChange={(e) =>
            setForm({
              ...form,
              password: e.target.value,
            })
          }
        />

        <button
          onClick={register}
          className="w-full bg-cyan-500 py-4 rounded-xl font-bold"
        >
          Register
        </button>

        <p className="mt-6 text-center">

          Already have an account?

          <Link
            to="/login"
            className="text-cyan-400 ml-2"
          >
            Login
          </Link>

        </p>

      </div>

    </div>

  );
}

export default RegisterPage;