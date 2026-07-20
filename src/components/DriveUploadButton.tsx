import React, { useState, useEffect } from 'react';
import { UploadCloud, CheckCircle, Loader2 } from 'lucide-react';
import { initAuth, googleSignIn, getAccessToken, logout } from '../lib/firebase';
import type { User } from 'firebase/auth';

interface DriveUploadButtonProps {
  getBlob: () => Blob;
  filename: string;
}

export function DriveUploadButton({ getBlob, filename }: DriveUploadButtonProps) {
  const [needsAuth, setNeedsAuth] = useState(false);
  const [user, setUser] = useState<User | null>(null);
  const [isUploading, setIsUploading] = useState(false);
  const [uploadSuccess, setUploadSuccess] = useState(false);
  const [isLoggingIn, setIsLoggingIn] = useState(false);

  useEffect(() => {
    const unsubscribe = initAuth(
      (user, token) => {
        setUser(user);
        setNeedsAuth(false);
      },
      () => {
        setUser(null);
        setNeedsAuth(true);
      }
    );
    return () => unsubscribe();
  }, []);

  const handleLoginAndUpload = async () => {
    setIsLoggingIn(true);
    try {
      const result = await googleSignIn();
      if (result) {
        setUser(result.user);
        setNeedsAuth(false);
        await uploadToDrive(result.accessToken);
      }
    } catch (err) {
      console.error('Login failed:', err);
    } finally {
      setIsLoggingIn(false);
    }
  };

  const handleUpload = async () => {
    const token = await getAccessToken();
    if (!token) {
      setNeedsAuth(true);
      return;
    }
    await uploadToDrive(token);
  };

  const uploadToDrive = async (token: string) => {
    setIsUploading(true);
    setUploadSuccess(false);
    try {
      const blob = getBlob();
      const metadata = {
        name: filename,
        mimeType: blob.type
      };

      const form = new FormData();
      form.append('metadata', new Blob([JSON.stringify(metadata)], { type: 'application/json' }));
      form.append('file', blob);

      const res = await fetch('https://www.googleapis.com/upload/drive/v3/files?uploadType=multipart', {
        method: 'POST',
        headers: {
          Authorization: `Bearer ${token}`,
        },
        body: form
      });

      if (!res.ok) {
        throw new Error('Upload failed');
      }
      setUploadSuccess(true);
      setTimeout(() => setUploadSuccess(false), 3000);
    } catch (err) {
      console.error('Upload to Drive failed:', err);
    } finally {
      setIsUploading(false);
    }
  };

  if (uploadSuccess) {
    return (
      <button className="btn-outline border-green-500 text-green-600 bg-green-50 flex items-center justify-center gap-2 cursor-default">
        <CheckCircle size={18} /> Saved to Drive
      </button>
    );
  }

  if (needsAuth) {
    return (
      <button 
        onClick={handleLoginAndUpload}
        disabled={isLoggingIn}
        className="btn-outline bg-[#4285F4] text-white border-transparent hover:bg-[#3367D6] flex items-center justify-center gap-2"
      >
        {isLoggingIn ? <Loader2 size={18} className="animate-spin" /> : <UploadCloud size={18} />} 
        {isLoggingIn ? 'Signing in...' : 'Save to Google Drive'}
      </button>
    );
  }

  return (
    <button 
      onClick={handleUpload}
      disabled={isUploading}
      className="btn-outline bg-[#4285F4] text-white border-transparent hover:bg-[#3367D6] flex items-center justify-center gap-2"
    >
      {isUploading ? <Loader2 size={18} className="animate-spin" /> : <UploadCloud size={18} />} 
      {isUploading ? 'Saving...' : 'Save to Google Drive'}
    </button>
  );
}
