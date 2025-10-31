package com.google.android.recaptcha.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zznl {
    static {
        if (zzni.zzx() && zzni.zzy()) {
            int i10 = zzij.zza;
        }
    }

    public static /* bridge */ /* synthetic */ int zza(byte[] bArr, int i10, int i11) {
        int i12 = i11 - i10;
        byte b9 = bArr[i10 - 1];
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 == 2) {
                    byte b10 = bArr[i10];
                    byte b11 = bArr[i10 + 1];
                    if (b9 <= -12 && b10 <= -65 && b11 <= -65) {
                        return (b11 << 16) ^ ((b10 << 8) ^ b9);
                    }
                    return -1;
                }
                throw new AssertionError();
            }
            byte b12 = bArr[i10];
            if (b9 <= -12 && b12 <= -65) {
                return (b12 << 8) ^ b9;
            }
            return -1;
        }
        if (b9 <= -12) {
            return b9;
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00fe, code lost:
    
        return r10 + r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int zzb(String str, byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        char charAt;
        int length = str.length();
        int i15 = 0;
        while (true) {
            i12 = i10 + i11;
            if (i15 >= length || (i14 = i15 + i10) >= i12 || (charAt = str.charAt(i15)) >= 128) {
                break;
            }
            bArr[i14] = (byte) charAt;
            i15++;
        }
        int i16 = i10 + i15;
        while (i15 < length) {
            char charAt2 = str.charAt(i15);
            if (charAt2 < 128 && i16 < i12) {
                bArr[i16] = (byte) charAt2;
                i16++;
            } else if (charAt2 < 2048 && i16 <= i12 - 2) {
                int i17 = i16 + 1;
                bArr[i16] = (byte) ((charAt2 >>> 6) | 960);
                bArr[i17] = (byte) ((charAt2 & '?') | 128);
                i16 = i17 + 1;
            } else if ((charAt2 < 55296 || charAt2 > 57343) && i16 <= i12 - 3) {
                int i18 = i16 + 1;
                int i19 = i18 + 1;
                bArr[i16] = (byte) ((charAt2 >>> '\f') | 480);
                bArr[i18] = (byte) (((charAt2 >>> 6) & 63) | 128);
                bArr[i19] = (byte) ((charAt2 & '?') | 128);
                i16 = i19 + 1;
            } else {
                if (i16 <= i12 - 4) {
                    int i20 = i15 + 1;
                    if (i20 != str.length()) {
                        char charAt3 = str.charAt(i20);
                        if (Character.isSurrogatePair(charAt2, charAt3)) {
                            int i21 = i16 + 1;
                            int i22 = i21 + 1;
                            int i23 = i22 + 1;
                            int codePoint = Character.toCodePoint(charAt2, charAt3);
                            bArr[i16] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i21] = (byte) (((codePoint >>> 12) & 63) | 128);
                            bArr[i22] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i16 = i23 + 1;
                            bArr[i23] = (byte) ((codePoint & 63) | 128);
                            i15 = i20;
                        } else {
                            i15 = i20;
                        }
                    }
                    throw new zznk(i15 - 1, length);
                }
                if (charAt2 >= 55296 && charAt2 <= 57343 && ((i13 = i15 + 1) == str.length() || !Character.isSurrogatePair(charAt2, str.charAt(i13)))) {
                    throw new zznk(i15, length);
                }
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + i16);
            }
            i15++;
        }
        return i16;
    }

    public static int zzc(String str) {
        int length = str.length();
        int i10 = 0;
        int i11 = 0;
        while (i11 < length && str.charAt(i11) < 128) {
            i11++;
        }
        int i12 = length;
        while (true) {
            if (i11 >= length) {
                break;
            }
            char charAt = str.charAt(i11);
            if (charAt < 2048) {
                i12 += (127 - charAt) >>> 31;
                i11++;
            } else {
                int length2 = str.length();
                while (i11 < length2) {
                    char charAt2 = str.charAt(i11);
                    if (charAt2 < 2048) {
                        i10 += (127 - charAt2) >>> 31;
                    } else {
                        i10 += 2;
                        if (charAt2 >= 55296 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i11) >= 65536) {
                                i11++;
                            } else {
                                throw new zznk(i11, length2);
                            }
                        }
                    }
                    i11++;
                }
                i12 += i10;
            }
        }
        if (i12 >= length) {
            return i12;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i12 + 4294967296L));
    }

    public static String zzd(byte[] bArr, int i10, int i11) {
        int length = bArr.length;
        if ((((length - i10) - i11) | i10 | i11) >= 0) {
            int i12 = i10 + i11;
            char[] cArr = new char[i11];
            int i13 = 0;
            while (i10 < i12) {
                byte b9 = bArr[i10];
                if (!zznj.zzd(b9)) {
                    break;
                }
                i10++;
                cArr[i13] = (char) b9;
                i13++;
            }
            while (i10 < i12) {
                int i14 = i10 + 1;
                byte b10 = bArr[i10];
                if (zznj.zzd(b10)) {
                    int i15 = i13 + 1;
                    cArr[i13] = (char) b10;
                    i10 = i14;
                    while (true) {
                        i13 = i15;
                        if (i10 < i12) {
                            byte b11 = bArr[i10];
                            if (zznj.zzd(b11)) {
                                i10++;
                                i15 = i13 + 1;
                                cArr[i13] = (char) b11;
                            }
                        }
                    }
                } else if (b10 < -32) {
                    if (i14 < i12) {
                        zznj.zzc(b10, bArr[i14], cArr, i13);
                        i13++;
                        i10 = i14 + 1;
                    } else {
                        throw zzlc.zzd();
                    }
                } else if (b10 < -16) {
                    if (i14 < i12 - 1) {
                        int i16 = i14 + 1;
                        zznj.zzb(b10, bArr[i14], bArr[i16], cArr, i13);
                        i13++;
                        i10 = i16 + 1;
                    } else {
                        throw zzlc.zzd();
                    }
                } else if (i14 < i12 - 2) {
                    int i17 = i14 + 1;
                    byte b12 = bArr[i14];
                    int i18 = i17 + 1;
                    zznj.zza(b10, b12, bArr[i17], bArr[i18], cArr, i13);
                    i13 += 2;
                    i10 = i18 + 1;
                } else {
                    throw zzlc.zzd();
                }
            }
            return new String(cArr, 0, i13);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean zze(byte[] bArr, int i10, int i11) {
        while (i10 < i11 && bArr[i10] >= 0) {
            i10++;
        }
        if (i10 < i11) {
            while (i10 < i11) {
                int i12 = i10 + 1;
                int i13 = bArr[i10];
                if (i13 < 0) {
                    if (i13 < -32) {
                        if (i12 < i11) {
                            if (i13 >= -62) {
                                i10 = i12 + 1;
                                if (bArr[i12] > -65) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else {
                            if (i13 == 0) {
                                return false;
                            }
                            return true;
                        }
                    } else {
                        if (i13 < -16) {
                            if (i12 >= i11 - 1) {
                                i13 = zza(bArr, i12, i11);
                            } else {
                                int i14 = i12 + 1;
                                char c10 = bArr[i12];
                                if (c10 <= -65) {
                                    if (i13 != -32 || c10 >= -96) {
                                        if (i13 != -19 || c10 < -96) {
                                            i10 = i14 + 1;
                                            if (bArr[i14] > -65) {
                                                return false;
                                            }
                                        } else {
                                            return false;
                                        }
                                    } else {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            }
                        } else if (i12 >= i11 - 2) {
                            i13 = zza(bArr, i12, i11);
                        } else {
                            int i15 = i12 + 1;
                            int i16 = bArr[i12];
                            if (i16 <= -65) {
                                if ((((i16 + 112) + (i13 << 28)) >> 30) == 0) {
                                    int i17 = i15 + 1;
                                    if (bArr[i15] <= -65) {
                                        i12 = i17 + 1;
                                        if (bArr[i17] > -65) {
                                            return false;
                                        }
                                    } else {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        }
                        if (i13 == 0) {
                        }
                    }
                }
                i10 = i12;
            }
            return true;
        }
        return true;
    }
}
