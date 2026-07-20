import { Link } from "react-router-dom";

export function Services() {
  const services = [
    {
      title: "Wallpapers",
      description: "Elevate your walls with our premium collection of wallpapers, ranging from luxury textures to custom prints.",
      items: ["PVC Wallpaper", "3D Wallpaper", "Floral Wallpaper", "Kids Wallpaper", "Office Wallpaper", "Luxury Wallpaper", "Golden Coil Wallpaper", "Custom Wallpaper"],
      imagePlaceholder: "Wallpaper Preview"
    },
    {
      title: "Blinds",
      description: "Control light and privacy with our stylish, custom-fitted window blinds available in multiple materials.",
      items: ["Roller Blinds", "Zebra Blinds", "Roman Blinds", "Wooden Blinds", "Vertical Blinds", "Venetian Blinds", "Golden Coil Blinds", "Custom Blinds"],
      imagePlaceholder: "Blinds Preview"
    },
    {
      title: "Curtains",
      description: "Add elegance to your living spaces with our premium selection of tailored curtains.",
      items: ["Premium Curtains", "Blackout Curtains", "Sheer Curtains", "Motorized Curtains", "Custom Curtains"],
      imagePlaceholder: "Curtains Preview"
    },
    {
      title: "Mesh Doors",
      description: "Keep insects out while letting fresh air in with our durable and functional mesh door solutions.",
      items: ["Magnetic Mesh Doors", "Sliding Mesh Doors", "Mosquito Mesh", "Security Mesh Doors"],
      imagePlaceholder: "Mesh Doors Preview"
    }
  ];

  return (
    <div className="max-w-6xl mx-auto w-full">
      <div className="mb-16">
        <h1 className="text-4xl md:text-5xl mb-4">Our Services</h1>
        <p className="text-lg opacity-80 max-w-2xl">Discover our comprehensive range of interior solutions designed to transform your space with elegance and style.</p>
      </div>

      <div className="flex flex-col gap-24 mb-24">
        {services.map((service, index) => (
          <section key={index} className={`grid md:grid-cols-2 gap-12 items-center ${index % 2 !== 0 ? 'md:grid-flow-col-dense' : ''}`}>
            <div className={index % 2 !== 0 ? 'md:col-start-2' : ''}>
              <div className="label mb-4">0{index + 1}</div>
              <h2 className="text-3xl mb-6">{service.title}</h2>
              <p className="opacity-80 mb-8 leading-relaxed font-sans text-lg">{service.description}</p>
              
              <ul className="grid grid-cols-1 sm:grid-cols-2 gap-4 mb-8 font-sans">
                {service.items.map((item, i) => (
                  <li key={i} className="flex items-center gap-2 text-sm opacity-80">
                    <span className="w-1.5 h-1.5 bg-accent block"></span>
                    {item}
                  </li>
                ))}
              </ul>

              <Link to="/booking" className="btn-outline">
                Book {service.title}
              </Link>
            </div>
            
            <div className={`h-[400px] border border-ink/10 bg-ink/5 flex items-center justify-center p-8 text-center ${index % 2 !== 0 ? 'md:col-start-1' : ''}`}>
              <div className="opacity-40 font-serif text-xl uppercase tracking-widest">{service.imagePlaceholder}</div>
            </div>
          </section>
        ))}
      </div>

      {/* Blog Feed Section */}
      <section className="border-t border-ink/10 pt-16">
        <div className="flex flex-col md:flex-row justify-between items-start md:items-end mb-12 gap-6">
          <div>
            <div className="label mb-4">Design Journal</div>
            <h2 className="text-3xl md:text-4xl max-w-xl">Inspiration & Tips for Your Space</h2>
          </div>
          <Link to="#" className="btn-outline">View All Articles</Link>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-3 gap-8">
          {[
            {
              id: 1,
              title: "Choosing the Perfect Wallpaper for Small Spaces",
              category: "Design Tips",
              date: "Oct 15",
              excerpt: "Learn how to use vertical stripes and light-colored patterns to make any compact room feel more spacious and inviting.",
              image: "https://images.unsplash.com/photo-1618220179428-22790b46a0eb?w=500&h=300&fit=crop"
            },
            {
              id: 2,
              title: "The Psychology of Color in Interior Design",
              category: "Inspiration",
              date: "Oct 02",
              excerpt: "Discover how different hues affect mood and energy levels, and how to select the right color palette for your home.",
              image: "https://images.unsplash.com/photo-1513694203232-719a280e022f?w=500&h=300&fit=crop"
            },
            {
              id: 3,
              title: "Curtains vs. Blinds: What's Right for You?",
              category: "Materials",
              date: "Sep 28",
              excerpt: "A comprehensive guide to weighing the pros and cons of curtains and blinds based on your privacy needs and aesthetic.",
              image: "https://images.unsplash.com/photo-1554995207-c18c203602cb?w=500&h=300&fit=crop"
            }
          ].map((post) => (
            <div key={post.id} className="group cursor-pointer flex flex-col h-full border border-ink/10 bg-ink/5 hover:bg-ink/10 transition-colors">
              <div className="h-48 overflow-hidden">
                <img 
                  src={post.image} 
                  alt={post.title} 
                  className="w-full h-full object-cover filter grayscale opacity-80 group-hover:grayscale-0 group-hover:opacity-100 transition-all duration-500 group-hover:scale-105"
                  referrerPolicy="no-referrer"
                />
              </div>
              <div className="p-6 flex flex-col flex-grow">
                <div className="flex justify-between items-center mb-4 text-xs font-sans opacity-60 uppercase tracking-widest">
                  <span>{post.category}</span>
                  <span>{post.date}</span>
                </div>
                <h3 className="font-serif text-xl mb-4 group-hover:text-accent transition-colors">{post.title}</h3>
                <p className="font-sans text-sm opacity-80 line-clamp-3 mb-6 flex-grow">{post.excerpt}</p>
                <div className="mt-auto">
                  <span className="font-sans text-sm font-medium border-b border-black pb-1 hover:border-accent hover:text-accent transition-colors">Read Article</span>
                </div>
              </div>
            </div>
          ))}
        </div>
      </section>
    </div>
  );
}
