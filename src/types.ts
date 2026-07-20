export interface ChatMessage {
  role: 'user' | 'model';
  parts: string;
}

export interface ServiceItem {
  id: string;
  category: 'Wallpaper' | 'Blinds' | 'Curtains' | 'Mesh Doors';
  name: string;
}
