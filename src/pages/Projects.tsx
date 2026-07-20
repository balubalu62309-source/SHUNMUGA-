import { useState, useEffect } from "react";
import { Link } from "react-router-dom";
import { motion, AnimatePresence } from "motion/react";
import { X } from "lucide-react";
import { BeforeAfterSlider } from "../components/BeforeAfterSlider";

const projectsData = [
  {
    id: 1,
    title: "Modern Minimalist Living",
    category: "Wallpapers",
    installationType: "Residential",
    image: "https://images.unsplash.com/photo-1600210492486-724fe5c67fb0?auto=format&fit=crop&q=80&w=1200",
    description: "Premium textured wallpaper installation adding depth to a minimalist living room.",
    span: "col-span-1 md:col-span-2 row-span-2",
  },
  {
    id: 2,
    title: "Corporate Boardroom",
    category: "Blinds",
    installationType: "Commercial",
    image: "https://images.unsplash.com/photo-1497366216548-37526070297c?auto=format&fit=crop&q=80&w=800",
    description: "Motorized zebra blinds providing flexible light control for a corporate space.",
    span: "col-span-1 row-span-1",
  },
  {
    id: 3,
    title: "Luxury Bedroom Suite",
    category: "Curtains",
    installationType: "Luxury",
    image: "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?auto=format&fit=crop&q=80&w=800",
    description: "Custom floor-to-ceiling blackout curtains layered with premium sheer.",
    span: "col-span-1 row-span-1",
  },
  {
    id: 7,
    title: "Art Deco Hallway",
    category: "Wallpapers",
    installationType: "Luxury",
    image: "https://images.unsplash.com/photo-1615873968403-89e068629265?auto=format&fit=crop&q=80&w=800",
    description: "Geometric art deco wallpaper making a bold statement in a transitional space.",
    span: "col-span-1 row-span-1",
  },
  {
    id: 5,
    title: "Smart Home Integration",
    category: "Blinds",
    installationType: "Luxury",
    image: "https://images.unsplash.com/photo-1600607686527-6fb886090705?auto=format&fit=crop&q=80&w=1200",
    description: "Automated roller blinds integrated with smart home systems.",
    span: "col-span-1 md:col-span-2 row-span-1",
  },
  {
    id: 4,
    title: "Botanical Accent Wall",
    category: "Wallpapers",
    installationType: "Residential",
    image: "https://images.unsplash.com/photo-1586023492125-27b2c045efd7?auto=format&fit=crop&q=80&w=1200",
    description: "Vibrant floral wallpaper creating a stunning focal point in a dining area.",
    span: "col-span-1 md:col-span-2 row-span-2",
  },
  {
    id: 6,
    title: "Breezy Balcony Transition",
    category: "Mesh Doors",
    installationType: "Residential",
    image: "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?auto=format&fit=crop&q=80&w=800",
    description: "High-quality sliding mesh doors offering seamless indoor-outdoor flow.",
    span: "col-span-1 row-span-1",
  },
  {
    id: 8,
    title: "Executive Office",
    category: "Blinds",
    installationType: "Commercial",
    image: "https://images.unsplash.com/photo-1524758631624-e2822e304c36?auto=format&fit=crop&q=80&w=800",
    description: "Sleek wooden blinds offering privacy and elegance for executive spaces.",
    span: "col-span-1 row-span-1",
  }
];

const categories = ["All", "Wallpapers", "Blinds", "Curtains", "Mesh Doors"];
const installationTypes = ["All", "Residential", "Commercial", "Luxury"];

function ImageWithSkeleton({ src, alt, className, onLoad }: { src: string, alt: string, className?: string, onLoad?: () => void }) {
  const [isLoaded, setIsLoaded] = useState(false);
  
  return (
    <>
      {!isLoaded && (
        <div className="absolute inset-0 bg-ink/10 animate-pulse" />
      )}
      <img
        src={src}
        alt={alt}
        className={`${className} ${isLoaded ? 'opacity-100' : 'opacity-0'} transition-opacity duration-700`}
        referrerPolicy="no-referrer"
        onLoad={() => {
          setIsLoaded(true);
          if (onLoad) onLoad();
        }}
      />
    </>
  );
}

export function Projects() {
  const [activeCategory, setActiveCategory] = useState("All");
  const [activeInstallationType, setActiveInstallationType] = useState("All");
  const [selectedImage, setSelectedImage] = useState<string | null>(null);

  useEffect(() => {
    const handleKeyDown = (e: KeyboardEvent) => {
      if (e.key === 'Escape') setSelectedImage(null);
    };
    window.addEventListener('keydown', handleKeyDown);
    return () => window.removeEventListener('keydown', handleKeyDown);
  }, []);

  const filteredProjects = projectsData.filter(project => {
    const categoryMatch = activeCategory === "All" || project.category === activeCategory;
    const typeMatch = activeInstallationType === "All" || project.installationType === activeInstallationType;
    return categoryMatch && typeMatch;
  });

  return (
    <div className="max-w-6xl mx-auto w-full">
      <div className="mb-12">
        <h1 className="text-4xl md:text-5xl mb-4">Our Projects</h1>
        <p className="text-lg opacity-80 max-w-2xl">
          Explore our portfolio of recent transformations. From elegant window treatments to striking wall coverings, see how we bring spaces to life.
        </p>
      </div>

      <div className="mb-20">
        <h2 className="text-2xl font-serif mb-8 uppercase tracking-widest text-center">Transformations</h2>
        <div className="grid md:grid-cols-2 gap-8">
          <div>
            <BeforeAfterSlider 
              beforeImage="https://images.unsplash.com/photo-1598928506311-c55dd1b31120?auto=format&fit=crop&q=80&w=1200"
              afterImage="https://images.unsplash.com/photo-1600210492486-724fe5c67fb0?auto=format&fit=crop&q=80&w=1200"
              beforeLabel="Bare Wall"
              afterLabel="Premium Wallpaper"
            />
            <p className="text-center mt-4 font-sans text-sm opacity-80">Living Room Feature Wall</p>
          </div>
          <div>
            <BeforeAfterSlider 
              beforeImage="https://images.unsplash.com/photo-1509644851169-2acc08aa25b5?auto=format&fit=crop&q=80&w=1200"
              afterImage="https://images.unsplash.com/photo-1600607686527-6fb886090705?auto=format&fit=crop&q=80&w=1200"
              beforeLabel="Standard Window"
              afterLabel="Motorized Blinds"
            />
            <p className="text-center mt-4 font-sans text-sm opacity-80">Smart Home Window Treatments</p>
          </div>
        </div>
      </div>

      <div className="flex flex-col gap-6 mb-12">
        <div>
          <h3 className="text-sm uppercase tracking-widest opacity-60 mb-3">Product Type</h3>
          <div className="flex flex-wrap gap-4">
            {categories.map(category => (
              <button
                key={category}
                onClick={() => setActiveCategory(category)}
                className={`px-6 py-2 border transition-colors ${
                  activeCategory === category 
                    ? 'bg-ink text-bg border-ink' 
                    : 'bg-transparent text-ink border-ink/20 hover:border-ink/40'
                }`}
              >
                {category}
              </button>
            ))}
          </div>
        </div>

        <div>
          <h3 className="text-sm uppercase tracking-widest opacity-60 mb-3">Installation Type</h3>
          <div className="flex flex-wrap gap-4">
            {installationTypes.map(type => (
              <button
                key={type}
                onClick={() => setActiveInstallationType(type)}
                className={`px-6 py-2 border transition-colors ${
                  activeInstallationType === type 
                    ? 'bg-ink text-bg border-ink' 
                    : 'bg-transparent text-ink border-ink/20 hover:border-ink/40'
                }`}
              >
                {type}
              </button>
            ))}
          </div>
        </div>
      </div>

      <motion.div layout className="grid grid-cols-1 md:grid-cols-3 auto-rows-[300px] grid-flow-row-dense gap-8">
        <AnimatePresence>
          {filteredProjects.map((project) => (
            <motion.div
              layout
              initial={{ opacity: 0, scale: 0.9 }}
              animate={{ opacity: 1, scale: 1 }}
              exit={{ opacity: 0, scale: 0.9 }}
              transition={{ duration: 0.3 }}
              key={project.id}
              className={`group cursor-pointer relative overflow-hidden ${project.span || 'col-span-1 row-span-1'}`}
              onClick={() => setSelectedImage(project.image)}
            >
              <div className="absolute inset-0 bg-ink/5">
                <ImageWithSkeleton 
                  src={project.image} 
                  alt={project.title} 
                  className="w-full h-full object-cover transition-transform duration-700 group-hover:scale-105 filter grayscale-[30%] group-hover:grayscale-0"
                />
                <div className="absolute inset-0 bg-gradient-to-t from-ink/80 via-ink/20 to-transparent opacity-80 group-hover:opacity-90 transition-opacity duration-300"></div>
                <div className="absolute inset-0 flex flex-col justify-end p-6 z-10 text-bg">
                  <div className="text-xs uppercase tracking-widest opacity-80 mb-2">{project.category}</div>
                  <h3 className="font-serif text-2xl md:text-3xl mb-2">{project.title}</h3>
                  <p className="font-sans text-sm opacity-90 line-clamp-2 transform translate-y-4 opacity-0 group-hover:translate-y-0 group-hover:opacity-100 transition-all duration-300">{project.description}</p>
                </div>
              </div>
            </motion.div>
          ))}
        </AnimatePresence>
      </motion.div>

      <div className="mt-20 text-center border-t border-ink/10 pt-16">
        <h2 className="text-2xl font-serif mb-4">Ready to start your project?</h2>
        <p className="opacity-80 mb-8 max-w-md mx-auto">Book a free consultation and let our experts help you choose the perfect materials for your space.</p>
        <Link to="/booking" className="btn-outline inline-block">
          Book Appointment
        </Link>
      </div>

      <AnimatePresence>
        {selectedImage && (
          <motion.div
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            exit={{ opacity: 0 }}
            className="fixed inset-0 z-50 flex items-center justify-center p-4 bg-ink/90 backdrop-blur-sm"
            onClick={() => setSelectedImage(null)}
          >
            <button
              onClick={() => setSelectedImage(null)}
              className="absolute top-6 right-6 text-white/70 hover:text-white transition-colors"
              aria-label="Close lightbox"
            >
              <X size={32} strokeWidth={1.5} />
            </button>
            <motion.img
              initial={{ scale: 0.95, opacity: 0 }}
              animate={{ scale: 1, opacity: 1 }}
              exit={{ scale: 0.95, opacity: 0 }}
              transition={{ type: "spring", damping: 25, stiffness: 300 }}
              src={selectedImage}
              alt="High resolution project view"
              className="max-w-full max-h-[90vh] object-contain shadow-2xl"
              onClick={(e) => e.stopPropagation()}
            />
          </motion.div>
        )}
      </AnimatePresence>
    </div>
  );
}
