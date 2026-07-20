import { useState, useEffect } from "react";
import { motion, AnimatePresence } from "motion/react";
import { HelpCircle, X, Maximize, FileText, CheckCircle, Info } from "lucide-react";
import measureWallImage from '../assets/images/measure_wall_1784566328268.jpg';
import measureWindowImage from '../assets/images/measure_window_1784566369955.jpg';

function MeasureLabel({ text, onHelp }: { text: string; onHelp: () => void }) {
  return (
    <label className="text-sm font-medium mb-2 opacity-80 flex items-center gap-2">
      {text}
      <button 
        type="button" 
        onClick={onHelp} 
        className="text-ink/40 hover:text-accent transition-colors cursor-pointer"
        title="How to measure"
      >
        <Info size={14} />
      </button>
    </label>
  );
}

function CalculatorSkeletonOverlay() {
  return (
    <div className="absolute inset-0 bg-bg/80 backdrop-blur-sm z-10 flex flex-col p-6 animate-pulse">
      <div className="h-7 w-2/3 bg-ink/10 rounded mb-8"></div>
      <div className="space-y-6 flex-grow mt-2">
        <div className="flex justify-between"><div className="h-4 w-1/3 bg-ink/10 rounded"></div><div className="h-4 w-1/4 bg-ink/10 rounded"></div></div>
        <div className="flex justify-between"><div className="h-4 w-1/2 bg-ink/10 rounded"></div><div className="h-4 w-1/3 bg-ink/10 rounded"></div></div>
        <div className="flex justify-between"><div className="h-4 w-2/5 bg-ink/10 rounded"></div><div className="h-4 w-1/4 bg-ink/10 rounded"></div></div>
        <div className="flex justify-between border-b border-ink/10 pb-4"><div className="h-4 w-1/3 bg-ink/10 rounded"></div><div className="h-4 w-1/4 bg-ink/10 rounded"></div></div>
      </div>
      <div className="mt-8 pt-6 border-t border-ink/10">
        <div className="flex justify-between items-center mb-6">
          <div className="h-6 w-1/3 bg-ink/10 rounded"></div>
          <div className="h-8 w-1/3 bg-ink/10 rounded"></div>
        </div>
        <div className="h-12 w-full bg-ink/10 rounded"></div>
      </div>
    </div>
  );
}

export function Calculator() {
  const [isCalculating, setIsCalculating] = useState(false);
  const [activeTab, setActiveTab] = useState<'wallpaper' | 'blinds' | 'curtains' | 'meshDoors'>('wallpaper');
  const [isMeasureGuideOpen, setIsMeasureGuideOpen] = useState(false);

  const [customerName, setCustomerName] = useState<string>('');
  const [customPriceWallpaper, setCustomPriceWallpaper] = useState<number>(0);
  const [customPriceBlinds, setCustomPriceBlinds] = useState<number>(0);
  const [customPriceCurtains, setCustomPriceCurtains] = useState<number>(0);
  const [customPriceMeshDoor, setCustomPriceMeshDoor] = useState<number>(0);

  // Wallpaper State
  const [wallHeight, setWallHeight] = useState<number>(10);
  const [wallWidth, setWallWidth] = useState<number>(12);
  const [unit, setUnit] = useState<'feet' | 'cm'>('feet');
  const [wallpaperType, setWallpaperType] = useState<string>('Premium');
  const [wallpaperSwatch, setWallpaperSwatch] = useState<string>('Matte Finish');

  const wallpaperPrices: Record<string, number> = {
    'Premium': 120,
    'Luxury': 170,
    'Golden Coil': 220,
    'Castmas': 110,
    'Premium Non Woven': 115,
    'Canvas': 160,
    'Sand Texture': 155,
    'Premium Golden Fabric': 220,
    'Premium Golden Coil': 220,
    'Textures': 145,
    'Korean Wallpaper': 2799,
    'Custom': 0
  };

  const wallpaperSwatchModifiers: Record<string, number> = {
    'Matte Finish': 0,
    'Textured / 3D': 20,
    'Metallic': 35
  };

  const calculateWallpaper = () => {
    let heightFt = wallHeight;
    let widthFt = wallWidth;

    if (unit === 'cm') {
      heightFt = wallHeight * 0.0328084;
      widthFt = wallWidth * 0.0328084;
    }

    const area = heightFt * widthFt;
    let total = 0;
    let pricePerUnit = 0;
    let unitLabel = 'sq ft';
    let rolls = 0;

    if (wallpaperType === 'Korean Wallpaper') {
      // Assuming a standard Korean wallpaper roll covers ~50 sq ft
      rolls = Math.ceil(area / 50);
      pricePerUnit = wallpaperPrices['Korean Wallpaper'] + wallpaperSwatchModifiers[wallpaperSwatch];
      total = rolls * pricePerUnit;
      unitLabel = 'roll';
    } else {
      const basePrice = wallpaperType === 'Custom' ? customPriceWallpaper : wallpaperPrices[wallpaperType];
      pricePerUnit = basePrice + wallpaperSwatchModifiers[wallpaperSwatch];
      total = area * pricePerUnit;
    }

    const installation = 400;
    const subtotal = total + installation;
    
    const grandTotal = subtotal;

    return {
      area: area.toFixed(2),
      rolls,
      pricePerUnit,
      unitLabel,
      total: total.toFixed(2),
      installation,
      
      grandTotal: grandTotal.toFixed(2)
    };
  };

  // Blinds State
  const [blindsWidth, setBlindsWidth] = useState<number>(4);
  const [blindsHeight, setBlindsHeight] = useState<number>(5);
  const [blindsType, setBlindsType] = useState<string>('Roller Blinds');
  const [blindsMotorized, setBlindsMotorized] = useState<boolean>(false);
  const [blindsSwatch, setBlindsSwatch] = useState<string>('Standard Fabric');
  
  const [blindsQuantity, setBlindsQuantity] = useState<number>(1);
  const blindsPrices: Record<string, number> = {
    'Roller Blinds': 179,
    'Roller Blinds (+ Filmet)': 199,
    'Roman Blinds': 395,
    'Wooden Blinds': 350,
    'Zebra Blinds': 340,
    'Castmas Blinds': 235,
    'Zebra Castmas': 460,
    'Golden Coil Blinds': 425,
    'Venetian Blinds': 195,
    'PVC Balcony Blinds': 189,
    'Custom': 0
  };

  const blindsSwatchModifiers: Record<string, number> = {
    'Standard Fabric': 0,
    'Blackout Fabric': 40,
    'Sunscreen / Sheer': 20,
    'Wood Finish': 60
  };

  const calculateBlinds = () => {
    const area = blindsWidth * blindsHeight;
    const basePrice = blindsType === 'Custom' ? customPriceBlinds : blindsPrices[blindsType];
    const pricePerSqFt = basePrice + blindsSwatchModifiers[blindsSwatch];
    let total = area * pricePerSqFt;
    if (blindsMotorized) {
      total += 5000 * blindsQuantity; // Flat rate for motorization per blind
    }
    const installation = 250 * blindsQuantity;
    const subtotal = total + installation;
    
    const grandTotal = subtotal;
    
    return {
      area: area.toFixed(2),
      pricePerSqFt,
      total: total.toFixed(2),
      installation,
      motorization: blindsMotorized ? 5000 * blindsQuantity : 0,
      
      grandTotal: grandTotal.toFixed(2)
    };
  };

  // Curtains State
  const [curtainsWidth, setCurtainsWidth] = useState<number>(6);
  const [curtainsHeight, setCurtainsHeight] = useState<number>(7);
  const [curtainsUnit, setCurtainsUnit] = useState<string>('ft');
  const [curtainsType, setCurtainsType] = useState<string>('Premium');
  const [curtainsLayer, setCurtainsLayer] = useState<string>('Single');
  
  const curtainsPrices: Record<string, number> = {
    'Premium': 300,
    'Blackout': 450,
    'Sheer': 250,
    'Main Curtains': 350,
    'Custom': 0
  };

  const calculateCurtains = () => {
    // Convert window dimensions to inches based on unit
    const widthInches = curtainsUnit === 'ft' ? curtainsWidth * 12 : curtainsWidth;
    const heightInches = curtainsUnit === 'ft' ? curtainsHeight * 12 : curtainsHeight;

    // 1 piece of standard 48" fabric covers 20 inches of window width after pleating
    const pieces = Math.ceil(widthInches / 20);
    
    // Add 13 inches to curtain height for hems/headings
    const pieceHeightInches = heightInches + 13;
    
    // Total fabric needed in inches, then convert to meters (1 meter = 39.3701 inches)
    const fabricNeeded = (pieces * pieceHeightInches) / 39.3701;

    const pricePerMeter = curtainsType === 'Custom' ? customPriceCurtains : curtainsPrices[curtainsType];
    let total = fabricNeeded * pricePerMeter;
    
    let layerAddon = 0;
    if (curtainsLayer === 'Double (Sheer + Main)') {
      layerAddon = fabricNeeded * curtainsPrices['Sheer'];
      total += layerAddon;
    }

    const installation = 250;
    const subtotal = total + installation;
    
    const grandTotal = subtotal;
    
    return {
      fabricNeeded: fabricNeeded.toFixed(2),
      pieces,
      pricePerMeter,
      total: total.toFixed(2),
      installation,
      layerAddon: layerAddon.toFixed(2),
      grandTotal: grandTotal.toFixed(2)
    };
  };

  // Mesh Doors State
  const [meshDoorWidth, setMeshDoorWidth] = useState<number>(4);
  const [meshDoorHeight, setMeshDoorHeight] = useState<number>(7);
  const [meshDoorsQuantity, setMeshDoorsQuantity] = useState<number>(1);
  const [meshDoorType, setMeshDoorType] = useState<string>('Magnetic Mesh');
  
  const [showToast, setShowToast] = useState(false);

  useEffect(() => {
    setIsCalculating(true);
    const timer = setTimeout(() => setIsCalculating(false), 400);
    return () => clearTimeout(timer);
  }, [
    activeTab, 
    wallHeight, wallWidth, unit, wallpaperType, wallpaperSwatch, customPriceWallpaper,
    blindsWidth, blindsHeight, blindsType, blindsMotorized, blindsSwatch, blindsQuantity, customPriceBlinds,
    curtainsWidth, curtainsHeight, curtainsType, curtainsLayer, customPriceCurtains,
    meshDoorWidth, meshDoorHeight, meshDoorsQuantity, meshDoorType, customPriceMeshDoor
  ]);

  const handleBooking = () => {
    setShowToast(true);
    setTimeout(() => setShowToast(false), 3000);
  };

  const meshDoorPrices: Record<string, number> = {
    'Magnetic Mesh': 550,
    'Sliding Mesh': 360,
    'Security Mesh': 4000,
    'Metal Mesh Door': 675,
    'PVC Mesh Door': 480,
    'Honeycomb Mesh Door': 405,
    'Custom': 0
  };

  const calculateMeshDoors = () => {
    const area = meshDoorWidth * meshDoorHeight;
    const pricePerSqFt = meshDoorType === 'Custom' ? customPriceMeshDoor : meshDoorPrices[meshDoorType];
    const total = area * pricePerSqFt * meshDoorsQuantity;
    const installation = 550 * meshDoorsQuantity;
    const subtotal = total + installation;
    
    const grandTotal = subtotal;
    
    return {
      quantity: meshDoorsQuantity,
      area: area.toFixed(2),
      pricePerSqFt,
      total: total.toFixed(2),
      installation,
      
      grandTotal: grandTotal.toFixed(2)
    };
  };

  const calcResult = activeTab === 'wallpaper' ? calculateWallpaper() : 
                     activeTab === 'blinds' ? calculateBlinds() : 
                     activeTab === 'curtains' ? calculateCurtains() :
                     calculateMeshDoors();

  return (
    <div className="max-w-4xl w-full">
      <div className="mb-12 flex flex-col md:flex-row md:items-end justify-between gap-6">
        <div>
          <h1 className="text-4xl md:text-5xl mb-4">Price Calculator</h1>
          <p className="text-lg opacity-80">Get an instant estimate for your home transformation.</p>
        </div>
        <button 
          onClick={() => setIsMeasureGuideOpen(true)}
          className="btn-outline flex items-center gap-2 whitespace-nowrap"
        >
          <HelpCircle size={18} /> How to measure
        </button>
      </div>

      <div className="mb-8 max-w-sm">
        <label className="block text-sm font-medium mb-2 opacity-80">Customer Name</label>
        <input 
          type="text" 
          value={customerName} 
          onChange={(e) => setCustomerName(e.target.value)}
          placeholder="Enter customer name..."
          className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent"
        />
      </div>

      <div className="border border-ink/10 bg-bg">
        <div className="flex border-b border-ink/10">
          {(['wallpaper', 'blinds', 'curtains', 'meshDoors'] as const).map((tab) => (
            <button
              key={tab}
              onClick={() => setActiveTab(tab)}
              className={`flex-1 py-4 text-center font-sans text-sm uppercase tracking-widest transition-colors ${
                activeTab === tab ? 'bg-ink/5 text-ink border-b-2 border-accent font-medium' : 'text-ink/60 hover:bg-ink/5'
              }`}
            >
              {tab === 'meshDoors' ? 'Mesh Doors' : tab}
            </button>
          ))}
        </div>

        <div className="p-8">
          {activeTab === 'wallpaper' && (
            <motion.div initial={{ opacity: 0 }} animate={{ opacity: 1 }} className="grid md:grid-cols-2 gap-12">
              
              {/* Input Section */}
              <div className="space-y-6 font-sans">
                <div>
                  <label className="block text-sm font-medium mb-2 opacity-80">Unit of Measurement</label>
                  <div className="flex gap-4">
                    <button onClick={() => setUnit('feet')} className={`px-4 py-2 border ${unit === 'feet' ? 'bg-ink text-bg border-ink' : 'bg-transparent text-ink border-ink/20'}`}>Feet</button>
                    <button onClick={() => setUnit('cm')} className={`px-4 py-2 border ${unit === 'cm' ? 'bg-ink text-bg border-ink' : 'bg-transparent text-ink border-ink/20'}`}>Centimeters</button>
                  </div>
                </div>

                <div className="grid grid-cols-2 gap-4">
                  <div>
                    <MeasureLabel text={`Height (${unit})`} onHelp={() => setIsMeasureGuideOpen(true)} />
                    <input 
                      type="number" 
                      value={wallHeight} 
                      onChange={(e) => setWallHeight(Number(e.target.value))}
                      className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent"
                    />
                  </div>
                  <div>
                    <MeasureLabel text={`Width (${unit})`} onHelp={() => setIsMeasureGuideOpen(true)} />
                    <input 
                      type="number" 
                      value={wallWidth} 
                      onChange={(e) => setWallWidth(Number(e.target.value))}
                      className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent"
                    />
                  </div>
                </div>

                <div>
                  <label className="block text-sm font-medium mb-2 opacity-80">Wallpaper Category</label>
                  <select 
                    value={wallpaperType} 
                    onChange={(e) => setWallpaperType(e.target.value)}
                    className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent appearance-none"
                  >
                    {Object.keys(wallpaperPrices).map(type => (
                      <option key={type} value={type}>{type}</option>
                    ))}
                  </select>
                </div>

                {wallpaperType === 'Custom' && (
                  <motion.div initial={{ opacity: 0, height: 0 }} animate={{ opacity: 1, height: 'auto' }}>
                    <label className="block text-sm font-medium mb-2 opacity-80">Custom Price (per sq ft)</label>
                    <input 
                      type="number" 
                      value={customPriceWallpaper || ''} 
                      onChange={(e) => setCustomPriceWallpaper(Number(e.target.value))}
                      placeholder="Enter price..."
                      className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent"
                    />
                  </motion.div>
                )}

                <div>
                  <label className="block text-sm font-medium mb-3 opacity-80">Material Swatch</label>
                  <div className="grid grid-cols-3 gap-3">
                    {Object.keys(wallpaperSwatchModifiers).map(swatch => (
                      <button
                        key={swatch}
                        onClick={() => setWallpaperSwatch(swatch)}
                        className={`p-3 text-xs border text-center transition-colors ${
                          wallpaperSwatch === swatch ? 'border-accent bg-accent/5 text-ink' : 'border-ink/20 hover:border-ink/40 text-ink/70'
                        }`}
                      >
                        <div className="mb-1 font-medium">{swatch}</div>
                        <div className="opacity-60 text-[10px]">
                          {wallpaperSwatchModifiers[swatch] === 0 ? 'Base Price' : `+₹${wallpaperSwatchModifiers[swatch]}/sq ft`}
                        </div>
                      </button>
                    ))}
                  </div>
                </div>
              </div>

              {/* Result Section */}
              <div className="bg-ink/5 p-6 border border-ink/10 flex flex-col justify-between font-sans relative overflow-hidden">
                {isCalculating && <CalculatorSkeletonOverlay />}
                <div>
                  <h3 className="font-serif text-xl mb-6">Estimate Summary</h3>
                  
                  <div className="space-y-4 text-sm opacity-80">
                    <div className="flex justify-between">
                      <span>Wall Area</span>
                      <span className="font-medium text-ink">
                        {(calcResult as any).area} sq ft
                        {(calcResult as any).rolls > 0 && ` (${(calcResult as any).rolls} rolls)`}
                      </span>
                    </div>
                    <div className="flex justify-between">
                      <span>Price ({wallpaperType} - {wallpaperSwatch})</span>
                      <span className="font-medium text-ink">₹{(calcResult as any).pricePerUnit} / {(calcResult as any).unitLabel}</span>
                    </div>
                    <div className="flex justify-between">
                      <span>Material Total</span>
                      <span className="font-medium text-ink">₹{(calcResult as any).total}</span>
                    </div>
                    <div className="flex justify-between border-b border-ink/10 pb-4">
                      <span>Installation</span>
                      <span className="font-medium text-ink">₹{(calcResult as any).installation}</span>
                    </div>
                  </div>
                </div>

                <div className="mt-8 pt-6 border-t border-ink/10">
                  <div className="flex justify-between items-center mb-6">
                    <span className="font-serif text-xl">Grand Total</span>
                    <span className="font-sans text-2xl font-bold text-gradient">₹{(calcResult as any).grandTotal}</span>
                  </div>
                  <button onClick={handleBooking} className="w-full btn-outline bg-gradient text-black border-accent hover:bg-transparent hover:text-accent font-semibold">
                    Book Installation
                  </button>
                </div>
              </div>

            </motion.div>
          )}

          {activeTab === 'blinds' && (
            <motion.div initial={{ opacity: 0 }} animate={{ opacity: 1 }} className="grid md:grid-cols-2 gap-12">
              
              {/* Input Section */}
              <div className="space-y-6 font-sans">
                <div className="grid grid-cols-3 gap-4">
                  <div>
                    <MeasureLabel text="Width (ft)" onHelp={() => setIsMeasureGuideOpen(true)} />
                    <input 
                      type="number" 
                      value={blindsWidth} 
                      onChange={(e) => setBlindsWidth(Number(e.target.value))}
                      className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent"
                    />
                  </div>
                  <div>
                    <MeasureLabel text="Height (ft)" onHelp={() => setIsMeasureGuideOpen(true)} />
                    <input 
                      type="number" 
                      value={blindsHeight} 
                      onChange={(e) => setBlindsHeight(Number(e.target.value))}
                      className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent"
                    />
                  </div>
                  <div>
                    <label className="block text-sm font-medium mb-2 opacity-80">Quantity</label>
                    <input 
                      type="number" 
                      min="1"
                      value={blindsQuantity} 
                      onChange={(e) => setBlindsQuantity(Number(e.target.value))}
                      className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent"
                    />
                  </div>
                </div>

                <div>
                  <label className="block text-sm font-medium mb-2 opacity-80">Blinds Type</label>
                  <select 
                    value={blindsType} 
                    onChange={(e) => setBlindsType(e.target.value)}
                    className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent appearance-none"
                  >
                    {Object.keys(blindsPrices).map(type => (
                      <option key={type} value={type}>{type}</option>
                    ))}
                  </select>
                </div>

                {blindsType === 'Custom' && (
                  <motion.div initial={{ opacity: 0, height: 0 }} animate={{ opacity: 1, height: 'auto' }}>
                    <label className="block text-sm font-medium mb-2 opacity-80">Custom Price (per sq ft)</label>
                    <input 
                      type="number" 
                      value={customPriceBlinds || ''} 
                      onChange={(e) => setCustomPriceBlinds(Number(e.target.value))}
                      placeholder="Enter price..."
                      className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent"
                    />
                  </motion.div>
                )}

                <div>
                  <label className="block text-sm font-medium mb-3 opacity-80">Material Swatch</label>
                  <div className="grid grid-cols-2 gap-3">
                    {Object.keys(blindsSwatchModifiers).map(swatch => (
                      <button
                        key={swatch}
                        onClick={() => setBlindsSwatch(swatch)}
                        className={`p-3 text-xs border text-center transition-colors ${
                          blindsSwatch === swatch ? 'border-accent bg-accent/5 text-ink' : 'border-ink/20 hover:border-ink/40 text-ink/70'
                        }`}
                      >
                        <div className="mb-1 font-medium">{swatch}</div>
                        <div className="opacity-60 text-[10px]">
                          {blindsSwatchModifiers[swatch] === 0 ? 'Base Price' : `+₹${blindsSwatchModifiers[swatch]}/sq ft`}
                        </div>
                      </button>
                    ))}
                  </div>
                </div>

                <div className="flex items-center gap-3 mt-4">
                  <input 
                    type="checkbox" 
                    id="motorized"
                    checked={blindsMotorized}
                    onChange={(e) => setBlindsMotorized(e.target.checked)}
                    className="w-5 h-5 accent-accent"
                  />
                  <label htmlFor="motorized" className="text-sm font-medium opacity-80 cursor-pointer">
                    Add Motorization (Smart Blinds)
                  </label>
                </div>
              </div>

              {/* Result Section */}
              <div className="bg-ink/5 p-6 border border-ink/10 flex flex-col justify-between font-sans relative overflow-hidden">
                {isCalculating && <CalculatorSkeletonOverlay />}
                <div>
                  <h3 className="font-serif text-xl mb-6">Estimate Summary</h3>
                  
                  {customerName && (
                    <div className="mb-4 pb-4 border-b border-ink/10">
                      <span className="block text-sm opacity-80 mb-1">Customer</span>
                      <span className="font-medium text-ink text-lg">{customerName}</span>
                    </div>
                  )}

                  <div className="space-y-4 text-sm opacity-80">
                    <div className="flex justify-between">
                      <span>Window Area</span>
                      <span className="font-medium text-ink">{(calcResult as any).area} sq ft</span>
                    </div>
                    <div className="flex justify-between">
                      <span>Price ({blindsType} - {blindsSwatch})</span>
                      <span className="font-medium text-ink">₹{(calcResult as any).pricePerSqFt} / sq ft</span>
                    </div>
                    <div className="flex justify-between">
                      <span>Material Total</span>
                      <span className="font-medium text-ink">₹{(calcResult as any).total}</span>
                    </div>
                    {blindsMotorized && (
                      <div className="flex justify-between">
                        <span>Motorization</span>
                        <span className="font-medium text-ink">₹{(calcResult as any).motorization}</span>
                      </div>
                    )}
                    <div className="flex justify-between border-b border-ink/10 pb-4">
                      <span>Installation</span>
                      <span className="font-medium text-ink">₹{(calcResult as any).installation}</span>
                    </div>
                  </div>
                </div>

                <div className="mt-8 pt-6 border-t border-ink/10">
                  <div className="flex justify-between items-center mb-6">
                    <span className="font-serif text-xl">Grand Total</span>
                    <span className="font-sans text-2xl font-bold text-gradient">₹{(calcResult as any).grandTotal}</span>
                  </div>
                  <button onClick={handleBooking} className="w-full btn-outline bg-gradient text-black border-accent hover:bg-transparent hover:text-accent font-semibold">
                    Book Installation
                  </button>
                </div>
              </div>
            </motion.div>
          )}

          {activeTab === 'curtains' && (
            <motion.div initial={{ opacity: 0 }} animate={{ opacity: 1 }} className="grid md:grid-cols-2 gap-12">
              
              {/* Input Section */}
              <div className="space-y-6 font-sans">
                <div>
                  <label className="block text-sm font-medium mb-2 opacity-80">Unit of Measurement</label>
                  <div className="flex gap-4">
                    <button onClick={() => setCurtainsUnit('ft')} className={`px-4 py-2 border ${curtainsUnit === 'ft' ? 'bg-ink text-bg border-ink' : 'bg-transparent text-ink border-ink/20'}`}>Feet</button>
                    <button onClick={() => setCurtainsUnit('inches')} className={`px-4 py-2 border ${curtainsUnit === 'inches' ? 'bg-ink text-bg border-ink' : 'bg-transparent text-ink border-ink/20'}`}>Inches</button>
                  </div>
                </div>

                <div className="grid grid-cols-2 gap-4">
                  <div>
                    <MeasureLabel text={`Window Width (${curtainsUnit})`} onHelp={() => setIsMeasureGuideOpen(true)} />
                    <input 
                      type="number" 
                      value={curtainsWidth} 
                      onChange={(e) => setCurtainsWidth(Number(e.target.value))}
                      className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent"
                    />
                  </div>
                  <div>
                    <MeasureLabel text={`Height (${curtainsUnit})`} onHelp={() => setIsMeasureGuideOpen(true)} />
                    <input 
                      type="number" 
                      value={curtainsHeight} 
                      onChange={(e) => setCurtainsHeight(Number(e.target.value))}
                      className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent"
                    />
                  </div>
                </div>

                <div>
                  <label className="block text-sm font-medium mb-2 opacity-80">Curtains Type</label>
                  <select 
                    value={curtainsType} 
                    onChange={(e) => setCurtainsType(e.target.value)}
                    className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent appearance-none"
                  >
                    {Object.keys(curtainsPrices).map(type => (
                      <option key={type} value={type}>{type}</option>
                    ))}
                  </select>
                </div>

                {curtainsType === 'Custom' && (
                  <motion.div initial={{ opacity: 0, height: 0 }} animate={{ opacity: 1, height: 'auto' }}>
                    <label className="block text-sm font-medium mb-2 opacity-80">Custom Price (per meter)</label>
                    <input 
                      type="number" 
                      value={customPriceCurtains || ''} 
                      onChange={(e) => setCustomPriceCurtains(Number(e.target.value))}
                      placeholder="Enter price..."
                      className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent"
                    />
                  </motion.div>
                )}

                <div>
                  <label className="block text-sm font-medium mb-2 opacity-80">Layers</label>
                  <select 
                    value={curtainsLayer} 
                    onChange={(e) => setCurtainsLayer(e.target.value)}
                    className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent appearance-none"
                  >
                    <option value="Single">Single Layer</option>
                    <option value="Double (Sheer + Main)">Double (Sheer + Main)</option>
                  </select>
                </div>
              </div>

              {/* Result Section */}
              <div className="bg-ink/5 p-6 border border-ink/10 flex flex-col justify-between font-sans relative overflow-hidden">
                {isCalculating && <CalculatorSkeletonOverlay />}
                <div>
                  <h3 className="font-serif text-xl mb-6">Estimate Summary</h3>
                  
                  {customerName && (
                    <div className="mb-4 pb-4 border-b border-ink/10">
                      <span className="block text-sm opacity-80 mb-1">Customer</span>
                      <span className="font-medium text-ink text-lg">{customerName}</span>
                    </div>
                  )}

                  <div className="space-y-4 text-sm opacity-80">
                    <div className="flex justify-between">
                      <span>Fabric Needed ({(calcResult as any).pieces} pieces)</span>
                      <span className="font-medium text-ink">{(calcResult as any).fabricNeeded} meters</span>
                    </div>
                    <div className="flex justify-between">
                      <span>Price ({curtainsType})</span>
                      <span className="font-medium text-ink">₹{(calcResult as any).pricePerMeter} / m</span>
                    </div>
                    <div className="flex justify-between">
                      <span>Material Total</span>
                      <span className="font-medium text-ink">₹{(calcResult as any).total}</span>
                    </div>
                    {curtainsLayer === 'Double (Sheer + Main)' && (
                      <div className="flex justify-between">
                        <span>Sheer Add-on</span>
                        <span className="font-medium text-ink">₹{(calcResult as any).layerAddon}</span>
                      </div>
                    )}
                    <div className="flex justify-between border-b border-ink/10 pb-4">
                      <span>Installation</span>
                      <span className="font-medium text-ink">₹{(calcResult as any).installation}</span>
                    </div>
                  </div>
                </div>

                <div className="mt-8 pt-6 border-t border-ink/10">
                  <div className="flex justify-between items-center mb-6">
                    <span className="font-serif text-xl">Grand Total</span>
                    <span className="font-sans text-2xl font-bold text-gradient">₹{(calcResult as any).grandTotal}</span>
                  </div>
                  <button onClick={handleBooking} className="w-full btn-outline bg-gradient text-black border-accent hover:bg-transparent hover:text-accent font-semibold">
                    Book Installation
                  </button>
                </div>
              </div>
            </motion.div>
          )}
          {activeTab === 'meshDoors' && (
            <motion.div initial={{ opacity: 0 }} animate={{ opacity: 1 }} className="grid md:grid-cols-2 gap-12">
              {/* Input Section */}
              <div className="space-y-6 font-sans">
                <div className="grid grid-cols-2 gap-4">
                  <div>
                    <MeasureLabel text="Height (feet)" onHelp={() => setIsMeasureGuideOpen(true)} />
                    <input 
                      type="number" 
                      value={meshDoorHeight} 
                      onChange={(e) => setMeshDoorHeight(Number(e.target.value))}
                      className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent"
                    />
                  </div>
                  <div>
                    <MeasureLabel text="Width (feet)" onHelp={() => setIsMeasureGuideOpen(true)} />
                    <input 
                      type="number" 
                      value={meshDoorWidth} 
                      onChange={(e) => setMeshDoorWidth(Number(e.target.value))}
                      className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent"
                    />
                  </div>
                </div>
                <div>
                  <label className="block text-sm font-medium mb-2 opacity-80">Quantity</label>
                  <input 
                    type="number" 
                    min="1"
                    value={meshDoorsQuantity} 
                    onChange={(e) => setMeshDoorsQuantity(Number(e.target.value))}
                    className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent"
                  />
                </div>
                <div>
                  <label className="block text-sm font-medium mb-2 opacity-80">Mesh Door Type</label>
                  <select 
                    value={meshDoorType} 
                    onChange={(e) => setMeshDoorType(e.target.value)}
                    className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent appearance-none"
                  >
                    {Object.keys(meshDoorPrices).map(type => (
                      <option key={type} value={type}>{type}</option>
                    ))}
                  </select>
                </div>

                {meshDoorType === 'Custom' && (
                  <motion.div initial={{ opacity: 0, height: 0 }} animate={{ opacity: 1, height: 'auto' }}>
                    <label className="block text-sm font-medium mb-2 opacity-80">Custom Price (per sq ft)</label>
                    <input 
                      type="number" 
                      value={customPriceMeshDoor || ''} 
                      onChange={(e) => setCustomPriceMeshDoor(Number(e.target.value))}
                      placeholder="Enter price..."
                      className="w-full px-4 py-3 border border-ink/20 focus:border-accent focus:ring-1 focus:ring-accent outline-none bg-transparent"
                    />
                  </motion.div>
                )}
              </div>
              
              {/* Result Section */}
              <div className="bg-ink/5 p-6 border border-ink/10 flex flex-col justify-between font-sans relative overflow-hidden">
                {isCalculating && <CalculatorSkeletonOverlay />}
                <div>
                  <h3 className="font-serif text-xl mb-6">Estimate Summary</h3>
                  
                  {customerName && (
                    <div className="mb-4 pb-4 border-b border-ink/10">
                      <span className="block text-sm opacity-80 mb-1">Customer</span>
                      <span className="font-medium text-ink text-lg">{customerName}</span>
                    </div>
                  )}

                  <div className="space-y-4 text-sm opacity-80">
                    <div className="flex justify-between">
                      <span>Quantity</span>
                      <span className="font-medium text-ink">{(calcResult as any).quantity} Doors</span>
                    </div>
                    <div className="flex justify-between">
                      <span>Area</span>
                      <span className="font-medium text-ink">{(calcResult as any).area} sq ft</span>
                    </div>
                    <div className="flex justify-between">
                      <span>Price ({meshDoorType})</span>
                      <span className="font-medium text-ink">₹{(calcResult as any).pricePerSqFt} / sq ft</span>
                    </div>
                    <div className="flex justify-between">
                      <span>Material Total</span>
                      <span className="font-medium text-ink">₹{(calcResult as any).total}</span>
                    </div>
                    <div className="flex justify-between border-b border-ink/10 pb-4">
                      <span>Installation</span>
                      <span className="font-medium text-ink">₹{(calcResult as any).installation}</span>
                    </div>
                  </div>
                </div>
                <div className="mt-8 pt-6 border-t border-ink/10">
                  <div className="flex justify-between items-center mb-6">
                    <span className="font-serif text-xl">Grand Total</span>
                    <span className="font-sans text-2xl font-bold text-gradient">₹{(calcResult as any).grandTotal}</span>
                  </div>
                  <button onClick={handleBooking} className="w-full btn-outline bg-gradient text-black border-accent hover:bg-transparent hover:text-accent font-semibold">
                    Book Installation
                  </button>
                </div>
              </div>
            </motion.div>
          )}
        </div>
      </div>

      <AnimatePresence>
        {showToast && (
          <motion.div
            initial={{ opacity: 0, y: 50 }}
            animate={{ opacity: 1, y: 0 }}
            exit={{ opacity: 0, y: 50 }}
            className="fixed bottom-8 right-8 z-50 bg-ink text-bg px-6 py-4 rounded-sm shadow-xl flex items-center gap-3 font-sans"
          >
            <CheckCircle size={20} className="text-accent" />
            <div>
              <p className="font-medium">Booking Request Sent</p>
              <p className="text-sm opacity-80">We'll contact you shortly to confirm.</p>
            </div>
            <button onClick={() => setShowToast(false)} className="ml-4 opacity-60 hover:opacity-100">
              <X size={16} />
            </button>
          </motion.div>
        )}
      </AnimatePresence>

      <AnimatePresence>
        {isMeasureGuideOpen && (
          <motion.div 
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            exit={{ opacity: 0 }}
            className="fixed inset-0 z-50 flex items-center justify-center p-4 bg-ink/50 backdrop-blur-sm"
          >
            <motion.div 
              initial={{ scale: 0.95, opacity: 0 }}
              animate={{ scale: 1, opacity: 1 }}
              exit={{ scale: 0.95, opacity: 0 }}
              className="bg-bg border border-ink/10 max-w-2xl w-full max-h-[90vh] overflow-y-auto shadow-2xl relative flex flex-col"
            >
              <div className="sticky top-0 bg-bg p-6 border-b border-ink/10 flex justify-between items-center z-10">
                <h2 className="font-serif text-2xl flex items-center gap-2">
                  <Maximize size={24} className="opacity-60" /> 
                  How to Measure
                </h2>
                <button 
                  onClick={() => setIsMeasureGuideOpen(false)}
                  className="p-2 hover:bg-ink/5 rounded-full transition-colors"
                >
                  <X size={20} />
                </button>
              </div>
              
              <div className="p-6 md:p-8 space-y-12">
                <section>
                  <h3 className="text-xl font-medium mb-4 flex items-center gap-2">
                    <span className="w-8 h-8 rounded-full bg-accent/10 text-accent flex items-center justify-center text-sm font-sans">1</span>
                    Wallpapers
                  </h3>
                  <div className="grid md:grid-cols-2 gap-8 items-start">
                    <div className="font-sans opacity-80 text-sm leading-relaxed space-y-4">
                      <p><strong>Height:</strong> Measure from the skirting board (baseboard) up to the ceiling or cornice.</p>
                      <p><strong>Width:</strong> Measure from edge to edge of the wall.</p>
                      <div className="bg-ink/5 p-4 border-l-2 border-accent text-xs">
                        <em>Pro Tip:</em> Do not subtract for doors and windows unless they take up a significant portion of the wall. The extra material is needed for pattern matching.
                      </div>
                    </div>
                    <img src={measureWallImage} alt="How to measure wall" className="w-full rounded-sm border border-ink/10" referrerPolicy="no-referrer" />
                  </div>
                </section>

                <section>
                  <h3 className="text-xl font-medium mb-4 flex items-center gap-2">
                    <span className="w-8 h-8 rounded-full bg-accent/10 text-accent flex items-center justify-center text-sm font-sans">2</span>
                    Blinds
                  </h3>
                  <div className="grid md:grid-cols-2 gap-8 items-start">
                    <div className="font-sans opacity-80 text-sm leading-relaxed space-y-4">
                      <p><strong>Inside Mount:</strong> Measure the exact width and height of the inside window frame. Do not make any deductions, our factory will deduct the necessary clearance.</p>
                      <p><strong>Outside Mount:</strong> Measure the width of the window opening and add at least 3-4 inches on each side for overlap. For height, measure from where you want the headrail to sit down to the sill.</p>
                      <div className="bg-ink/5 p-4 border-l-2 border-accent text-xs">
                        <em>Pro Tip:</em> Always use a steel measuring tape for accuracy. Measure width at the top, middle, and bottom, and use the narrowest measurement for inside mounts.
                      </div>
                    </div>
                    <img src={measureWindowImage} alt="How to measure window" className="w-full rounded-sm border border-ink/10" referrerPolicy="no-referrer" />
                  </div>
                </section>

                <section>
                  <h3 className="text-xl font-medium mb-4 flex items-center gap-2">
                    <span className="w-8 h-8 rounded-full bg-accent/10 text-accent flex items-center justify-center text-sm font-sans">3</span>
                    Curtains
                  </h3>
                  <div className="font-sans opacity-80 text-sm leading-relaxed space-y-4">
                    <p><strong>Width:</strong> Measure the width of your curtain track or pole, NOT the window. The calculator will automatically double it for proper gather/fullness.</p>
                    <p><strong>Height/Drop:</strong> Measure from the top of the track or pole down to where you want the curtain to finish (sill length, below sill, or floor length).</p>
                    <div className="bg-ink/5 p-4 border-l-2 border-accent text-xs">
                      <em>Pro Tip:</em> For a more luxurious look, measure floor-length curtains to be 1-2 inches longer than the actual drop so they "puddle" slightly on the floor.
                    </div>
                  </div>
                </section>
              </div>

              <div className="p-6 border-t border-ink/10 bg-ink/5 flex justify-end">
                <button 
                  onClick={() => setIsMeasureGuideOpen(false)}
                  className="btn-outline bg-ink text-bg px-8"
                >
                  Got it
                </button>
              </div>
            </motion.div>
          </motion.div>
        )}
      </AnimatePresence>
    </div>
  );
}
