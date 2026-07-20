import React, { useState } from "react";
import { motion } from "motion/react";
import { UploadCloud, CheckCircle, Map, FileDown } from "lucide-react";
import { jsPDF } from "jspdf";
import { DriveUploadButton } from "../components/DriveUploadButton";

export function Booking() {
  const [isSubmitting, setIsSubmitting] = useState(false);
  const [isSubmitted, setIsSubmitted] = useState(false);
  const [isMapModalOpen, setIsMapModalOpen] = useState(false);
  const [formData, setFormData] = useState<any>(null);
  const [selectedService, setSelectedService] = useState("");

  const handleSubmit = (e: React.FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    setIsSubmitting(true);
    
    const form = new FormData(e.currentTarget);
    setFormData(Object.fromEntries(form.entries()));

    // Simulate API call
    setTimeout(() => {
      setIsSubmitting(false);
      setIsSubmitted(true);
    }, 1500);
  };

  const generatePDFDoc = () => {
    if (!formData) return null;
    
    const doc = new jsPDF();
    
    // Header
    doc.setFont("helvetica", "bold");
    doc.setFontSize(22);
    doc.text("Shunmuga Walls", 20, 20);
    
    doc.setFontSize(14);
    doc.setTextColor(100);
    doc.text("Booking Confirmation Summary", 20, 30);
    
    // Line separator
    doc.setDrawColor(200);
    doc.line(20, 35, 190, 35);
    
    // Content
    doc.setFont("helvetica", "normal");
    doc.setFontSize(12);
    doc.setTextColor(0);
    
    let yPos = 45;
    
    const addLine = (label: string, value: string) => {
      if (value) {
        doc.setFont("helvetica", "bold");
        doc.text(`${label}:`, 20, yPos);
        doc.setFont("helvetica", "normal");
        const splitText = doc.splitTextToSize(value, 120);
        doc.text(splitText, 60, yPos);
        yPos += (splitText.length * 6) + 4;
      }
    };

    addLine("Name", formData.fullName as string);
    addLine("Phone", formData.phone as string);
    addLine("Email", formData.email as string);
    addLine("Address", formData.address as string);
    if (formData.mapsLink) addLine("Maps Link", formData.mapsLink as string);
    
    yPos += 5;
    doc.setDrawColor(200);
    doc.line(20, yPos - 5, 190, yPos - 5);
    
    const serviceName = (formData.service as string)?.replace(/_/g, ' ');
    addLine("Service", serviceName ? serviceName.charAt(0).toUpperCase() + serviceName.slice(1) : "");
    addLine("Date", formData.date as string);
    addLine("Time", formData.time as string);
    if (formData.measurements) addLine("Measurements", formData.measurements as string);
    
    // Footer
    doc.setFontSize(10);
    doc.setTextColor(150);
    doc.text("Thank you for choosing Shunmuga Walls!", 20, 280);
    
    return doc;
  };

  const downloadPDF = () => {
    const doc = generatePDFDoc();
    if (doc) {
      doc.save("Shunmuga_Walls_Booking.pdf");
    }
  };

  const getBlob = () => {
    const doc = generatePDFDoc();
    return doc ? doc.output('blob') : new Blob();
  };

  if (isSubmitted) {
    return (
      <motion.div 
        initial={{ opacity: 0, y: 20 }}
        animate={{ opacity: 1, y: 0 }}
        className="max-w-2xl mx-auto px-4 py-24 text-center font-sans"
      >
        <div className="w-24 h-24 bg-ink/5 text-ink rounded-full flex items-center justify-center mx-auto mb-6">
          <CheckCircle size={48} />
        </div>
        <h2 className="text-3xl md:text-4xl font-serif mb-4">Booking Received</h2>
        <p className="opacity-80 text-lg mb-8">
          Thank you for choosing Shunmuga Walls. Your request has been sent to our team. We will contact you shortly to confirm your appointment.
        </p>
        <div className="flex flex-col sm:flex-row justify-center gap-4">
          <button 
            onClick={() => setIsSubmitted(false)}
            className="btn-outline"
          >
            Book Another Service
          </button>
          <button 
            onClick={downloadPDF}
            className="btn-outline bg-gradient text-black border-accent hover:bg-transparent hover:text-accent font-semibold flex items-center justify-center gap-2"
          >
            <FileDown size={18} /> Download PDF Summary
          </button>
          <DriveUploadButton getBlob={getBlob} filename="Shunmuga_Walls_Booking.pdf" />
        </div>
      </motion.div>
    );
  }

  return (
    <div className="max-w-4xl w-full">
      <div className="mb-12">
        <h1 className="text-4xl md:text-5xl mb-4">Book Appointment</h1>
        <p className="text-lg opacity-80">Schedule a consultation or installation with our experts.</p>
      </div>

      <motion.div 
        initial={{ opacity: 0, y: 20 }}
        animate={{ opacity: 1, y: 0 }}
        className="bg-bg border border-ink/10 p-8"
      >
        <form onSubmit={handleSubmit} className="font-sans space-y-12">
          
          {/* Personal Information */}
          <section>
            <div className="label mb-6 border-b border-ink/10 pb-2">Contact Details</div>
            <div className="grid md:grid-cols-2 gap-6">
              <div>
                <label className="block text-sm font-medium mb-2 opacity-80">Full Name</label>
                <input required type="text" name="fullName" className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent transition-colors" placeholder="John Doe" />
              </div>
              <div>
                <label className="block text-sm font-medium mb-2 opacity-80">Phone Number</label>
                <input required type="tel" name="phone" className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent transition-colors" placeholder="+91 98765 43210" />
              </div>
              <div className="md:col-span-2">
                <label className="block text-sm font-medium mb-2 opacity-80">Email Address</label>
                <input required type="email" name="email" className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent transition-colors" placeholder="john@example.com" />
              </div>
            </div>
          </section>

          {/* Location */}
          <section>
            <div className="label mb-6 border-b border-ink/10 pb-2">Location</div>
            <div className="grid md:grid-cols-2 gap-6">
              <div className="md:col-span-2">
                <label className="block text-sm font-medium mb-2 opacity-80">Full Address</label>
                <textarea required rows={3} name="address" className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent transition-colors resize-none" placeholder="Enter your complete address..."></textarea>
              </div>
              <div className="md:col-span-2">
                <label className="block text-sm font-medium mb-2 opacity-80">Google Maps Link (Optional)</label>
                <div className="flex flex-col sm:flex-row gap-4">
                  <input type="url" name="mapsLink" className="flex-grow px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent transition-colors" placeholder="https://maps.app.goo.gl/..." />
                  <button type="button" className="btn-outline flex items-center justify-center gap-2 whitespace-nowrap" onClick={() => setIsMapModalOpen(true)}>
                    <Map size={16} /> Pin Location
                  </button>
                </div>
              </div>
            </div>
          </section>

          {/* Service & Scheduling */}
          <section>
            <div className="label mb-6 border-b border-ink/10 pb-2">Service Details</div>
            <div className="grid md:grid-cols-2 gap-6">
              <div className="md:col-span-2">
                <label className="block text-sm font-medium mb-2 opacity-80">Select Service</label>
                <select required name="service" value={selectedService} onChange={(e) => setSelectedService(e.target.value)} className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent transition-colors appearance-none">
                  <option value="" disabled>Choose a service</option>
                  <optgroup label="Wallpapers">
                    <option value="wallpaper_pvc">PVC Wallpaper</option>
                    <option value="wallpaper_3d">3D Wallpaper</option>
                    <option value="wallpaper_floral">Floral Wallpaper</option>
                    <option value="wallpaper_kids">Kids Wallpaper</option>
                    <option value="wallpaper_office">Office Wallpaper</option>
                    <option value="wallpaper_luxury">Luxury Wallpaper</option>
                    <option value="wallpaper_goldencoil">Golden Coil Wallpaper</option>
                    <option value="wallpaper_custom">Custom Wallpaper</option>
                  </optgroup>
                  <optgroup label="Blinds">
                    <option value="blinds_roller">Roller Blinds</option>
                    <option value="blinds_zebra">Zebra Blinds</option>
                    <option value="blinds_roman">Roman Blinds</option>
                    <option value="blinds_wooden">Wooden Blinds</option>
                    <option value="blinds_vertical">Vertical Blinds</option>
                    <option value="blinds_venetian">Venetian Blinds</option>
                    <option value="blinds_goldencoil">Golden Coil Blinds</option>
                    <option value="blinds_custom">Custom Blinds</option>
                  </optgroup>
                  <optgroup label="Curtains">
                    <option value="curtains_premium">Premium Curtains</option>
                    <option value="curtains_blackout">Blackout Curtains</option>
                    <option value="curtains_sheer">Sheer Curtains</option>
                    <option value="curtains_motorized">Motorized Curtains</option>
                    <option value="curtains_custom">Custom Curtains</option>
                  </optgroup>
                  <optgroup label="Mesh Doors">
                    <option value="mesh_magnetic">Magnetic Mesh Doors</option>
                    <option value="mesh_sliding">Sliding Mesh Doors</option>
                    <option value="mesh_mosquito">Mosquito Mesh</option>
                    <option value="mesh_security">Security Mesh Doors</option>
                  </optgroup>
                  <optgroup label="Other">
                    <option value="consultation">General Consultation</option>
                  </optgroup>
                </select>
              </div>
              <div>
                <label className="block text-sm font-medium mb-2 opacity-80">Preferred Date</label>
                <input required type="date" name="date" className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent transition-colors" />
              </div>
              <div>
                <label className="block text-sm font-medium mb-2 opacity-80">Preferred Time</label>
                <input required type="time" name="time" className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent transition-colors" />
              </div>
              <div className="md:col-span-2">
                <label className="block text-sm font-medium mb-2 opacity-80">Measurements (if known)</label>
                <input type="text" name="measurements" className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent transition-colors" placeholder="e.g., 10ft x 12ft" />
              </div>
            </div>
          </section>

          {/* File Uploads */}
          <section>
            <div className="label mb-6 border-b border-ink/10 pb-2">Attachments (Optional)</div>
            <div className="grid md:grid-cols-2 gap-6">
              <div>
                <label className="block text-sm font-medium mb-2 opacity-80">
                  {selectedService.includes('wallpaper') ? 'Upload Selected Wallpaper File (Image, PDF)' :
                   selectedService.includes('blinds') ? 'Upload Selected Blinds File (Image, PDF)' :
                   selectedService.includes('curtains') ? 'Upload Selected Curtains File (Image, PDF)' :
                   selectedService.includes('mesh') ? 'Upload Selected Mesh Door File (Image, PDF)' :
                   'Upload Selected File (Image, PDF)'}
                </label>
                <div className="border border-dashed border-ink/20 p-6 text-center hover:bg-ink/5 transition-colors cursor-pointer group">
                  <UploadCloud className="mx-auto h-8 w-8 text-ink opacity-40 group-hover:opacity-100 transition-colors mb-2" />
                  <span className="text-sm opacity-60 font-mono tracking-wider uppercase text-[0.6rem]">Click to upload</span>
                  <input type="file" className="hidden" accept="image/*,.pdf" />
                </div>
              </div>
              <div>
                <label className="block text-sm font-medium mb-2 opacity-80">Upload Drawing/Plan (Image, PDF)</label>
                <div className="border border-dashed border-ink/20 p-6 text-center hover:bg-ink/5 transition-colors cursor-pointer group">
                  <UploadCloud className="mx-auto h-8 w-8 text-ink opacity-40 group-hover:opacity-100 transition-colors mb-2" />
                  <span className="text-sm opacity-60 font-mono tracking-wider uppercase text-[0.6rem]">Click to upload</span>
                  <input type="file" className="hidden" accept="image/*,.pdf" />
                </div>
              </div>
            </div>
          </section>

          <div className="pt-6 border-t border-ink/10">
            <button 
              type="submit" 
              disabled={isSubmitting}
              className="w-full btn-outline bg-ink text-bg text-center py-4 flex items-center justify-center gap-2 hover:bg-ink/80 transition-colors disabled:opacity-70 disabled:cursor-not-allowed"
            >
              {isSubmitting ? 'Processing...' : 'Submit Booking Request'}
            </button>
            <p className="text-center text-sm opacity-60 mt-4">No payment required for booking an appointment.</p>
          </div>
        </form>
      </motion.div>

      {isMapModalOpen && (
        <div className="fixed inset-0 z-50 flex items-center justify-center p-4 bg-ink/50 backdrop-blur-sm">
          <div className="bg-bg border border-ink/10 p-6 max-w-3xl w-full shadow-2xl">
            <div className="flex justify-between items-center mb-6">
              <h3 className="font-serif text-2xl">Pin Your Location</h3>
              <button type="button" onClick={() => setIsMapModalOpen(false)} className="opacity-60 hover:opacity-100 p-2">
                ✕
              </button>
            </div>
            
            <div className="w-full h-[400px] bg-ink/5 flex flex-col items-center justify-center border border-ink/10 mb-6">
              <Map size={48} className="opacity-40 mb-4" />
              <p className="font-sans text-sm opacity-60">Interactive Map Placeholder</p>
              <p className="font-sans text-xs opacity-40">(Google Maps integration would render here)</p>
            </div>
            
            <div className="flex justify-end gap-4 font-sans text-sm">
              <button type="button" onClick={() => setIsMapModalOpen(false)} className="px-6 py-3 border border-ink/20 hover:bg-ink/5">
                Cancel
              </button>
              <button type="button" onClick={() => setIsMapModalOpen(false)} className="btn-outline bg-ink text-bg px-8 hover:bg-ink/80">
                Confirm Location
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
