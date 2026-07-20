import { Link, useNavigate } from "react-router-dom";
import { Menu, X, Search } from "lucide-react";
import { useState, useRef, useEffect } from "react";

const searchData = [
  { id: 1, name: "PVC Wallpaper", category: "Wallpapers", room: "Living Room, Bedroom", link: "/services" },
  { id: 2, name: "3D Wallpaper", category: "Wallpapers", room: "Living Room, Hall", link: "/services" },
  { id: 3, name: "Floral Wallpaper", category: "Wallpapers", room: "Bedroom", link: "/services" },
  { id: 4, name: "Kids Wallpaper", category: "Wallpapers", room: "Kids Room", link: "/services" },
  { id: 5, name: "Office Wallpaper", category: "Wallpapers", room: "Office", link: "/services" },
  { id: 6, name: "Luxury Wallpaper", category: "Wallpapers", room: "Living Room", link: "/services" },
  { id: 7, name: "Golden Coil Wallpaper", category: "Wallpapers", room: "Living Room, Hall", link: "/services" },
  { id: 8, name: "Custom Wallpaper", category: "Wallpapers", room: "Any", link: "/services" },
  { id: 9, name: "Roller Blinds", category: "Blinds", room: "Living Room, Office", link: "/services" },
  { id: 10, name: "Zebra Blinds", category: "Blinds", room: "Living Room", link: "/services" },
  { id: 11, name: "Roman Blinds", category: "Blinds", room: "Bedroom", link: "/services" },
  { id: 12, name: "Wooden Blinds", category: "Blinds", room: "Office, Hall", link: "/services" },
  { id: 13, name: "Vertical Blinds", category: "Blinds", room: "Office, Balcony", link: "/services" },
  { id: 14, name: "Premium Curtains", category: "Curtains", room: "Living Room", link: "/services" },
  { id: 15, name: "Blackout Curtains", category: "Curtains", room: "Bedroom", link: "/services" },
  { id: 16, name: "Sheer Curtains", category: "Curtains", room: "Living Room", link: "/services" },
  { id: 17, name: "Magnetic Mesh Doors", category: "Mesh Doors", room: "Main Door, Balcony", link: "/services" },
  { id: 18, name: "Sliding Mesh Doors", category: "Mesh Doors", room: "Balcony", link: "/services" },
];

export function Navbar() {
  const [isOpen, setIsOpen] = useState(false);
  const [searchQuery, setSearchQuery] = useState("");
  const [isSearchActive, setIsSearchActive] = useState(false);
  const searchRef = useRef<HTMLDivElement>(null);
  const navigate = useNavigate();

  const navLinks = [
    { name: "Home", path: "/" },
    { name: "Services", path: "/services" },
    { name: "Projects", path: "/projects" },
    { name: "Reviews", path: "/reviews" },
    { name: "Calculator", path: "/calculator" },
    { name: "Book Now", path: "/booking" },
  ];

  const searchResults = searchData.filter(item => 
    item.name.toLowerCase().includes(searchQuery.toLowerCase()) ||
    item.category.toLowerCase().includes(searchQuery.toLowerCase()) ||
    item.room.toLowerCase().includes(searchQuery.toLowerCase())
  ).slice(0, 5); // Limit results to 5

  useEffect(() => {
    function handleClickOutside(event: MouseEvent) {
      if (searchRef.current && !searchRef.current.contains(event.target as Node)) {
        setIsSearchActive(false);
      }
    }
    document.addEventListener("mousedown", handleClickOutside);
    return () => document.removeEventListener("mousedown", handleClickOutside);
  }, []);

  const handleSearchResultClick = (link: string) => {
    setIsSearchActive(false);
    setSearchQuery("");
    setIsOpen(false);
    navigate(link);
  };

  return (
    <>
      {/* Mobile Toggle */}
      <div className="md:hidden p-4 flex justify-between items-center border-b border-ink/10 bg-bg">
        <div className="flex items-center gap-2">
          <img src="/logo.png" alt="Shunmuga Walls" className="w-8 h-8 object-contain" onError={(e) => { e.currentTarget.style.display = 'none'; }} />
          <div className="label mb-0">Shunmuga Walls</div>
        </div>
        <button onClick={() => setIsOpen(!isOpen)}>
          {isOpen ? <X size={24} /> : <Menu size={24} />}
        </button>
      </div>

      <nav className={`${isOpen ? 'flex' : 'hidden'} md:flex flex-col justify-between border-r border-ink/10 p-8 h-screen bg-bg fixed md:sticky top-0 w-[240px] z-40`}>
        <div>
          <div className="flex flex-col items-start gap-4 mb-8">
            <img src="/logo.png" alt="Shunmuga Walls Logo" className="w-24 h-auto object-contain" onError={(e) => { e.currentTarget.style.display = 'none'; }} />
            <div className="label mb-0">Shunmuga Walls</div>
          </div>
          
          {/* Search Bar */}
          <div className="relative mb-8" ref={searchRef}>
            <div className="flex items-center border-b border-ink/20 pb-2">
              <Search size={16} className="opacity-40 mr-2" />
              <input
                type="text"
                placeholder="Search..."
                className="bg-transparent border-none outline-none w-full text-sm font-sans placeholder:opacity-40"
                value={searchQuery}
                onChange={(e) => {
                  setSearchQuery(e.target.value);
                  setIsSearchActive(true);
                }}
                onFocus={() => setIsSearchActive(true)}
              />
            </div>

            {/* Search Results Dropdown */}
            {isSearchActive && searchQuery && (
              <div className="absolute top-full left-0 right-0 mt-2 bg-bg border border-ink/10 shadow-lg z-50">
                {searchResults.length > 0 ? (
                  <ul className="py-2">
                    {searchResults.map((result) => (
                      <li key={result.id}>
                        <button
                          className="w-full text-left px-4 py-2 hover:bg-ink/5 font-sans transition-colors"
                          onClick={() => handleSearchResultClick(result.link)}
                        >
                          <div className="text-sm text-ink">{result.name}</div>
                          <div className="text-xs text-ink/60">{result.category} • {result.room}</div>
                        </button>
                      </li>
                    ))}
                  </ul>
                ) : (
                  <div className="px-4 py-3 text-sm text-ink/60 font-sans">
                    No results found
                  </div>
                )}
              </div>
            )}
          </div>

          <div className="flex flex-col gap-4">
            {navLinks.map((link) => (
              <Link 
                key={link.name} 
                to={link.path} 
                className="text-ink hover:text-accent transition-colors no-underline"
                onClick={() => setIsOpen(false)}
              >
                {link.name}
              </Link>
            ))}
          </div>
        </div>
        <div className="label mt-8">Hyderabad, IN</div>
      </nav>
    </>
  );
}
