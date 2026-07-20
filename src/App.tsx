/**
 * @license
 * SPDX-License-Identifier: Apache-2.0
 */

import { BrowserRouter, Routes, Route } from "react-router-dom";
import { Navbar } from "./components/Navbar";
import { Chatbot } from "./components/Chatbot";
import { WhatsAppButton } from "./components/WhatsAppButton";
import { Home } from "./pages/Home";
import { Calculator } from "./pages/Calculator";
import { Booking } from "./pages/Booking";
import { Services } from "./pages/Services";
import { Projects } from "./pages/Projects";
import { Reviews } from "./pages/Reviews";
import { Footer } from "./components/Footer";

export default function App() {
  return (
    <BrowserRouter>
      <div className="grid md:grid-cols-[240px_1fr] h-screen bg-bg">
        <Navbar />
        <main className="flex flex-col h-screen overflow-y-auto">
          <div className="flex-grow p-8 md:p-16 flex flex-col gap-24">
            <Routes>
              <Route path="/" element={<Home />} />
              <Route path="/services" element={<Services />} />
              <Route path="/projects" element={<Projects />} />
              <Route path="/reviews" element={<Reviews />} />
              <Route path="/calculator" element={<Calculator />} />
              <Route path="/booking" element={<Booking />} />
              {/* Fallback routes for undefined pages */}
              <Route path="*" element={<div className="p-20 text-center"><h2 className="text-2xl font-bold">Page Coming Soon</h2></div>} />
            </Routes>
          </div>
          <Footer />
        </main>
        <Chatbot />
        <WhatsAppButton />
      </div>
    </BrowserRouter>
  );
}
