import React, { useState } from "react";
import { Mail, Instagram, Youtube } from "lucide-react";

export function Footer() {
  const [email, setEmail] = useState("");
  const [isSubmitted, setIsSubmitted] = useState(false);

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    if (email) {
      setIsSubmitted(true);
      setTimeout(() => {
        setIsSubmitted(false);
        setEmail("");
      }, 3000);
    }
  };

  return (
    <footer className="border-t border-ink/10 mt-24 py-16 px-8 md:px-16 font-sans">
      <div className="max-w-6xl mx-auto grid md:grid-cols-2 gap-12 items-center">
        <div>
          <div className="flex items-center gap-3 mb-4">
            <img src="/logo.png" alt="Shunmuga Walls Logo" className="w-12 h-12 object-contain" onError={(e) => { e.currentTarget.style.display = 'none'; }} />
            <h3 className="font-serif text-2xl">Shunmuga Walls</h3>
          </div>
          <p className="opacity-60 text-sm max-w-sm mb-6">
            Premium interior solutions, transforming spaces with elegant wallpapers, blinds, curtains, and mesh doors.
          </p>
          <div className="opacity-60 text-sm max-w-sm mb-6">
            <p className="font-medium mb-1">Address:</p>
            <p className="mb-2">8CJ3+M4Q Kistamma Gutta 'Y' Junction, Plot No, Teachers Colony, Rajendranagar mandal, Hyderabad, Telangana 500030, India</p>
            <p className="font-medium mb-1">Phone:</p>
            <p>+91 2211471327</p>
          </div>
          <div className="flex gap-4 mb-6">
            <a href="https://www.instagram.com/shunmuga_wall" target="_blank" rel="noopener noreferrer" className="opacity-60 hover:opacity-100 transition-opacity" aria-label="Instagram">
              <Instagram size={20} />
            </a>
            <a href="https://www.youtube.com/@SMGA.3" target="_blank" rel="noopener noreferrer" className="opacity-60 hover:opacity-100 transition-opacity" aria-label="YouTube">
              <Youtube size={20} />
            </a>
          </div>
          <div className="text-xs opacity-40">
            © {new Date().getFullYear()} Shunmuga Walls. All rights reserved.
          </div>
        </div>
        <div>
          <div className="mb-4">
            <h4 className="font-medium mb-1">Stay Updated</h4>
            <p className="text-sm opacity-60">Subscribe for seasonal offers and festival discounts.</p>
          </div>
          
          <form onSubmit={handleSubmit} className="flex gap-2 max-w-md">
            <div className="relative flex-grow">
              <Mail className="absolute left-3 top-1/2 -translate-y-1/2 w-4 h-4 opacity-40" />
              <input
                type="email"
                required
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                placeholder="Enter your email"
                className="w-full pl-10 pr-4 py-2 bg-ink/5 border border-ink/10 focus:border-accent focus:ring-1 focus:ring-accent outline-none text-sm transition-colors"
                disabled={isSubmitted}
              />
            </div>
            <button
              type="submit"
              disabled={isSubmitted}
              className="bg-gradient text-black px-6 py-2 text-sm hover:bg-accent/80 font-semibold transition-colors disabled:opacity-70 whitespace-nowrap"
            >
              {isSubmitted ? "Subscribed!" : "Subscribe"}
            </button>
          </form>
        </div>
      </div>
    </footer>
  );
}
