import { useState, useEffect } from "react";
import { Link } from "react-router-dom";
import { Star, Lightbulb } from "lucide-react";
import { motion, AnimatePresence } from "motion/react";

export function Home() {
  const testimonials = [
    {
      id: 1,
      name: "Priya Sharma",
      location: "Banjara Hills",
      text: "The 3D wallpapers completely transformed our living room. The installation team was professional and finished the work precisely on time.",
      rating: 5,
      image: "https://images.unsplash.com/photo-1618220179428-22790b46a0eb?w=300&h=300&fit=crop"
    },
    {
      id: 2,
      name: "Rahul Verma",
      location: "Jubilee Hills",
      text: "Excellent quality zebra blinds. They fit perfectly and the mechanism is very smooth. Will definitely recommend Shunmuga Walls.",
      rating: 5,
      image: "https://images.unsplash.com/photo-1513694203232-719a280e022f?w=300&h=300&fit=crop"
    },
    {
      id: 3,
      name: "Anita Desai",
      location: "Gachibowli",
      text: "Got custom curtains stitched and installed. The fabric quality is top-notch and the fall is beautiful. Very happy with the service.",
      rating: 5,
      image: "https://images.unsplash.com/photo-1554995207-c18c203602cb?w=300&h=300&fit=crop"
    }
  ];

  const designTips = [
    {
      id: 1,
      category: "Lighting",
      title: "Layer Your Lighting",
      text: "Combine ambient, task, and accent lighting. Use sheer curtains to maximize natural daylight while maintaining privacy.",
    },
    {
      id: 2,
      category: "Color Matching",
      title: "The 60-30-10 Rule",
      text: "Dedicate 60% of the room to a dominant color, 30% to a secondary color, and 10% to an accent color for a balanced aesthetic.",
    },
    {
      id: 3,
      category: "Material Care",
      title: "Maintaining Wallpapers",
      text: "For vinyl wallpapers, a simple wipe down with a damp cloth keeps them fresh. Avoid abrasive cleaners to protect the texture.",
    },
    {
      id: 4,
      category: "Space Illusion",
      title: "Vertical Lines Add Height",
      text: "Using floor-to-ceiling curtains or vertically striped wallpapers can trick the eye into thinking ceilings are higher than they actually are.",
    }
  ];

  const [currentTip, setCurrentTip] = useState(0);

  useEffect(() => {
    const interval = setInterval(() => {
      setCurrentTip((prev) => (prev + 1) % designTips.length);
    }, 6000);
    return () => clearInterval(interval);
  }, []);

  return (
    <>
      <section className="grid grid-cols-1 xl:grid-cols-[1fr_400px] items-center gap-16">
        <div>
          <h1 className="text-5xl md:text-7xl leading-[0.9] mb-8">
            Transform Your <br className="hidden md:block" /> Space with <span className="text-gradient">Luxury</span>
          </h1>
          <p className="text-lg md:text-xl mb-8 max-w-xl opacity-80">
            Exclusive collection of premium wall coverings and bespoke window treatments.
          </p>
          <Link to="/booking" className="btn-outline">
            Book Appointment
          </Link>
        </div>
        <div className="h-[400px] border border-ink/10 bg-ink/5 hidden xl:block"></div>
      </section>

      <section className="grid grid-cols-1 md:grid-cols-3 gap-8 py-12 border-y border-ink/10">
        <div className="text-center">
          <div className="text-4xl md:text-5xl mb-2 text-gradient font-serif">10+</div>
          <div className="text-sm font-sans uppercase tracking-widest opacity-60">Years Work Experience</div>
        </div>
        <div className="text-center border-y md:border-y-0 md:border-x border-ink/10 py-8 md:py-0">
          <div className="text-4xl md:text-5xl mb-2 text-gradient font-serif">2500+</div>
          <div className="text-sm font-sans uppercase tracking-widest opacity-60">Homes Transformed</div>
        </div>
        <div className="text-center">
          <div className="text-4xl md:text-5xl mb-2 text-gradient font-serif">48h</div>
          <div className="text-sm font-sans uppercase tracking-widest opacity-60">Avg. Installation</div>
        </div>
      </section>

      <section>
        <div className="label mb-8">Our Services [01]</div>
        <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-8">
          {[
            { title: "Wallpapers", desc: "PVC, 3D, Luxury, Custom" },
            { title: "Blinds", desc: "Roller, Zebra, Roman, Wooden" },
            { title: "Curtains", desc: "Blackout, Sheer, Motorized" },
            { title: "Mesh Doors", desc: "Magnetic, Security, Sliding" },
          ].map((service, i) => (
            <div key={i} className="border border-ink/10 p-8">
              <h3 className="text-xl mb-2">{service.title}</h3>
              <p className="opacity-60 text-sm font-sans">{service.desc}</p>
            </div>
          ))}
        </div>
      </section>

      <section>
        <div className="flex justify-between items-end mb-8">
          <div className="label mb-0">Customer Reviews [02]</div>
          <Link to="/reviews" className="text-sm font-sans underline opacity-60 hover:opacity-100">View All Reviews</Link>
        </div>
        <div className="grid grid-cols-1 md:grid-cols-3 gap-8">
          {testimonials.map((testimonial) => (
            <div key={testimonial.id} className="border border-ink/10 flex flex-col h-full bg-ink/5">
              <div className="h-48 overflow-hidden relative">
                <img 
                  src={testimonial.image} 
                  alt={`Work done for ${testimonial.name}`} 
                  className="w-full h-full object-cover filter grayscale opacity-80 hover:grayscale-0 hover:opacity-100 transition-all duration-500"
                  referrerPolicy="no-referrer"
                />
              </div>
              <div className="p-8 flex flex-col flex-grow">
                <div className="flex gap-1 mb-6">
                  {[...Array(testimonial.rating)].map((_, i) => (
                    <Star key={i} size={14} className="fill-accent text-accent" />
                  ))}
                </div>
                <p className="font-sans text-sm opacity-80 mb-8 flex-grow leading-relaxed">"{testimonial.text}"</p>
                <div className="mt-auto">
                  <div className="font-serif text-lg">{testimonial.name}</div>
                  <div className="font-sans text-xs opacity-60 uppercase tracking-widest">{testimonial.location}</div>
                </div>
              </div>
            </div>
          ))}
        </div>
      </section>

      <section>
        <div className="label mb-8">Design Insights [03]</div>
        <div className="border border-ink/10 bg-ink/5 p-8 md:p-12 relative overflow-hidden">
          <div className="flex items-center gap-4 mb-8 opacity-60">
            <Lightbulb size={24} className="text-accent" />
            <span className="font-sans text-sm uppercase tracking-widest">Interior Design Tips</span>
          </div>
          
          <div className="min-h-[160px] relative">
            <AnimatePresence mode="wait">
              <motion.div
                key={currentTip}
                initial={{ opacity: 0, y: 10 }}
                animate={{ opacity: 1, y: 0 }}
                exit={{ opacity: 0, y: -10 }}
                transition={{ duration: 0.5 }}
                className="absolute inset-0"
              >
                <div className="text-xs font-sans uppercase tracking-widest text-accent mb-3">
                  {designTips[currentTip].category}
                </div>
                <h3 className="font-serif text-2xl md:text-3xl mb-4">
                  {designTips[currentTip].title}
                </h3>
                <p className="font-sans text-lg opacity-80 max-w-2xl leading-relaxed">
                  {designTips[currentTip].text}
                </p>
              </motion.div>
            </AnimatePresence>
          </div>
          
          <div className="flex gap-2 mt-8">
            {designTips.map((_, idx) => (
              <button 
                key={idx}
                onClick={() => setCurrentTip(idx)}
                className={`h-1 transition-all duration-300 ${idx === currentTip ? 'w-8 bg-accent' : 'w-4 bg-ink/20 hover:bg-ink/40'}`}
                aria-label={`Go to tip ${idx + 1}`}
              />
            ))}
          </div>
        </div>
      </section>
    </>
  );
}
