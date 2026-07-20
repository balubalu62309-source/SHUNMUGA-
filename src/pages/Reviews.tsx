import { Star } from "lucide-react";
import { useState } from "react";
import { motion } from "motion/react";

export function Reviews() {
  const [activeTab, setActiveTab] = useState<'all' | 'wallpapers' | 'blinds' | 'curtains'>('all');

  const allReviews = [
    {
      id: 1,
      name: "Priya Sharma",
      location: "Banjara Hills",
      service: "wallpapers",
      text: "The 3D wallpapers completely transformed our living room. The installation team was professional and finished the work precisely on time.",
      rating: 5,
      image: "https://images.unsplash.com/photo-1618220179428-22790b46a0eb?w=300&h=300&fit=crop"
    },
    {
      id: 2,
      name: "Rahul Verma",
      location: "Jubilee Hills",
      service: "blinds",
      text: "Excellent quality zebra blinds. They fit perfectly and the mechanism is very smooth. Will definitely recommend Shunmuga Walls.",
      rating: 5,
      image: "https://images.unsplash.com/photo-1513694203232-719a280e022f?w=300&h=300&fit=crop"
    },
    {
      id: 3,
      name: "Anita Desai",
      location: "Gachibowli",
      service: "curtains",
      text: "Got custom curtains stitched and installed. The fabric quality is top-notch and the fall is beautiful. Very happy with the service.",
      rating: 5,
      image: "https://images.unsplash.com/photo-1554995207-c18c203602cb?w=300&h=300&fit=crop"
    },
    {
      id: 4,
      name: "Vikram Reddy",
      location: "Kondapur",
      service: "wallpapers",
      text: "Amazing selection of PVC wallpapers. The team helped us choose the right pattern for our office. Professional installation with zero mess.",
      rating: 5,
      image: "https://images.unsplash.com/photo-1600210492486-724fe5c67fb0?auto=format&fit=crop&q=80&w=300&h=300"
    },
    {
      id: 5,
      name: "Sneha Rao",
      location: "Madhapur",
      service: "blinds",
      text: "Installed motorized roller blinds in my home theater. The experience was seamless from measurement to installation. Highly recommended!",
      rating: 4,
      image: "https://images.unsplash.com/photo-1497366216548-37526070297c?auto=format&fit=crop&q=80&w=300&h=300"
    },
    {
      id: 6,
      name: "Kiran Kumar",
      location: "Secunderabad",
      service: "wallpapers",
      text: "Used their floral wallpaper for a feature wall in our bedroom. It looks stunning. Great price and excellent workmanship.",
      rating: 5,
      image: "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?auto=format&fit=crop&q=80&w=300&h=300"
    }
  ];

  const filteredReviews = activeTab === 'all' 
    ? allReviews 
    : allReviews.filter(review => review.service === activeTab);

  return (
    <motion.div 
      initial={{ opacity: 0, y: 20 }}
      animate={{ opacity: 1, y: 0 }}
      exit={{ opacity: 0, y: -20 }}
      className="max-w-6xl mx-auto w-full"
    >
      <header className="mb-16">
        <h1 className="text-4xl md:text-5xl mb-6">Customer Reviews</h1>
        <p className="text-lg opacity-80 max-w-2xl font-sans">
          Read what our clients have to say about their experience with Shunmuga Walls. We take pride in delivering exceptional service and premium quality products.
        </p>
      </header>

      <div className="flex flex-wrap gap-4 border-b border-ink/10 pb-4 mb-12">
        {(['all', 'wallpapers', 'blinds', 'curtains'] as const).map((tab) => (
          <button
            key={tab}
            onClick={() => setActiveTab(tab)}
            className={`font-sans text-sm uppercase tracking-widest px-4 py-2 transition-colors ${
              activeTab === tab ? 'bg-ink text-bg' : 'text-ink opacity-60 hover:opacity-100 hover:bg-ink/5'
            }`}
          >
            {tab}
          </button>
        ))}
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-8">
        {filteredReviews.map((review) => (
          <div key={review.id} className="border border-ink/10 flex flex-col h-full bg-ink/5">
            <div className="h-48 overflow-hidden relative">
              <img 
                src={review.image} 
                alt={`Work done for ${review.name}`} 
                className="w-full h-full object-cover filter grayscale opacity-80 hover:grayscale-0 hover:opacity-100 transition-all duration-500"
                referrerPolicy="no-referrer"
              />
            </div>
            <div className="p-8 flex flex-col flex-grow">
              <div className="flex gap-1 mb-6">
                {[...Array(review.rating)].map((_, i) => (
                  <Star key={i} size={14} className="fill-accent text-accent" />
                ))}
              </div>
              <p className="font-sans text-sm opacity-80 mb-8 flex-grow leading-relaxed">"{review.text}"</p>
              <div className="mt-auto">
                <div className="font-serif text-lg">{review.name}</div>
                <div className="font-sans text-xs opacity-60 uppercase tracking-widest">{review.location}</div>
              </div>
            </div>
          </div>
        ))}
      </div>

      <div className="mt-24 p-12 border border-ink/10 text-center bg-ink/5">
        <h2 className="text-2xl mb-4">Share Your Experience</h2>
        <p className="opacity-60 max-w-lg mx-auto mb-8 font-sans">
          Have you recently transformed your space with Shunmuga Walls? We would love to hear your thoughts and see the results!
        </p>
        <a href="https://g.page/r/your-google-review-link" target="_blank" rel="noopener noreferrer" className="btn-outline inline-block">
          Write a Review
        </a>
      </div>
    </motion.div>
  );
}
