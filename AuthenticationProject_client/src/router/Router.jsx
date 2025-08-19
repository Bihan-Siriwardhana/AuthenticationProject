import { createBrowserRouter } from "react-router-dom";

import UserRegistration from "../components/UserRegistration";
import LoginPage from "../components/LoginPage";

const router = createBrowserRouter([
  {
    path: "/",
    element: <LoginPage />,   // ✅ use correct component
  },
  {
    path: "/signup",
    element: <UserRegistration />, // ✅ signup page
  },
]);

export default router;
