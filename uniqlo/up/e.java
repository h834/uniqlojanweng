package up;

import java.nio.ByteBuffer;

/* compiled from: Utf8Safe.java */
/* loaded from: classes2.dex */
public final class e extends d {

    /* compiled from: Utf8Safe.java */
    /* loaded from: classes2.dex */
    public static class a extends IllegalArgumentException {
        public a(int i10, int i11) {
            super(a0.a.j("Unpaired surrogate at index ", i10, " of ", i11));
        }
    }

    @Override // up.d
    public final void a(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i10;
        int i11;
        int i12;
        char charAt;
        char c10 = 2048;
        int i13 = 0;
        if (byteBuffer.hasArray()) {
            int arrayOffset = byteBuffer.arrayOffset();
            byte[] array = byteBuffer.array();
            int position = byteBuffer.position() + arrayOffset;
            int remaining = byteBuffer.remaining();
            int length = charSequence.length();
            int i14 = remaining + position;
            while (i13 < length) {
                int i15 = i13 + position;
                if (i15 >= i14 || (charAt = charSequence.charAt(i13)) >= 128) {
                    break;
                }
                array[i15] = (byte) charAt;
                i13++;
            }
            if (i13 == length) {
                i10 = position + length;
            } else {
                i10 = position + i13;
                while (i13 < length) {
                    char charAt2 = charSequence.charAt(i13);
                    if (charAt2 < 128 && i10 < i14) {
                        i11 = i10 + 1;
                        array[i10] = (byte) charAt2;
                    } else {
                        if (charAt2 < c10 && i10 <= i14 - 2) {
                            int i16 = i10 + 1;
                            array[i10] = (byte) ((charAt2 >>> 6) | 960);
                            array[i16] = (byte) ((charAt2 & '?') | 128);
                            i10 = i16 + 1;
                        } else if ((charAt2 < 55296 || 57343 < charAt2) && i10 <= i14 - 3) {
                            int i17 = i10 + 1;
                            array[i10] = (byte) ((charAt2 >>> '\f') | 480);
                            int i18 = i17 + 1;
                            array[i17] = (byte) (((charAt2 >>> 6) & 63) | 128);
                            i11 = i18 + 1;
                            array[i18] = (byte) ((charAt2 & '?') | 128);
                        } else {
                            if (i10 <= i14 - 4) {
                                int i19 = i13 + 1;
                                if (i19 != charSequence.length()) {
                                    char charAt3 = charSequence.charAt(i19);
                                    if (Character.isSurrogatePair(charAt2, charAt3)) {
                                        int codePoint = Character.toCodePoint(charAt2, charAt3);
                                        int i20 = i10 + 1;
                                        array[i10] = (byte) ((codePoint >>> 18) | 240);
                                        int i21 = i20 + 1;
                                        array[i20] = (byte) (((codePoint >>> 12) & 63) | 128);
                                        int i22 = i21 + 1;
                                        array[i21] = (byte) (((codePoint >>> 6) & 63) | 128);
                                        i10 = i22 + 1;
                                        array[i22] = (byte) ((codePoint & 63) | 128);
                                        i13 = i19;
                                    } else {
                                        i13 = i19;
                                    }
                                }
                                throw new a(i13 - 1, length);
                            }
                            if (55296 <= charAt2 && charAt2 <= 57343 && ((i12 = i13 + 1) == charSequence.length() || !Character.isSurrogatePair(charAt2, charSequence.charAt(i12)))) {
                                throw new a(i13, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + i10);
                        }
                        i13++;
                        c10 = 2048;
                    }
                    i10 = i11;
                    i13++;
                    c10 = 2048;
                }
            }
            byteBuffer.position(i10 - arrayOffset);
            return;
        }
        int length2 = charSequence.length();
        int position2 = byteBuffer.position();
        while (i13 < length2) {
            try {
                char charAt4 = charSequence.charAt(i13);
                if (charAt4 >= 128) {
                    break;
                }
                byteBuffer.put(position2 + i13, (byte) charAt4);
                i13++;
            } catch (IndexOutOfBoundsException unused) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i13) + " at index " + (Math.max(i13, (position2 - byteBuffer.position()) + 1) + byteBuffer.position()));
            }
        }
        if (i13 == length2) {
            byteBuffer.position(position2 + i13);
            return;
        }
        position2 += i13;
        while (i13 < length2) {
            char charAt5 = charSequence.charAt(i13);
            if (charAt5 < 128) {
                byteBuffer.put(position2, (byte) charAt5);
            } else if (charAt5 < 2048) {
                int i23 = position2 + 1;
                try {
                    byteBuffer.put(position2, (byte) ((charAt5 >>> 6) | 192));
                    byteBuffer.put(i23, (byte) ((charAt5 & '?') | 128));
                    position2 = i23;
                } catch (IndexOutOfBoundsException unused2) {
                    position2 = i23;
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i13) + " at index " + (Math.max(i13, (position2 - byteBuffer.position()) + 1) + byteBuffer.position()));
                }
            } else {
                if (charAt5 >= 55296 && 57343 >= charAt5) {
                    int i24 = i13 + 1;
                    if (i24 != length2) {
                        try {
                            char charAt6 = charSequence.charAt(i24);
                            if (Character.isSurrogatePair(charAt5, charAt6)) {
                                int codePoint2 = Character.toCodePoint(charAt5, charAt6);
                                int i25 = position2 + 1;
                                try {
                                    byteBuffer.put(position2, (byte) ((codePoint2 >>> 18) | 240));
                                    int i26 = i25 + 1;
                                    byteBuffer.put(i25, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                    int i27 = i26 + 1;
                                    byteBuffer.put(i26, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                    byteBuffer.put(i27, (byte) ((codePoint2 & 63) | 128));
                                    position2 = i27;
                                    i13 = i24;
                                } catch (IndexOutOfBoundsException unused3) {
                                    position2 = i25;
                                    i13 = i24;
                                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i13) + " at index " + (Math.max(i13, (position2 - byteBuffer.position()) + 1) + byteBuffer.position()));
                                }
                            } else {
                                i13 = i24;
                            }
                        } catch (IndexOutOfBoundsException unused4) {
                        }
                    }
                    throw new a(i13, length2);
                }
                int i28 = position2 + 1;
                byteBuffer.put(position2, (byte) ((charAt5 >>> '\f') | 224));
                position2 = i28 + 1;
                byteBuffer.put(i28, (byte) (((charAt5 >>> 6) & 63) | 128));
                byteBuffer.put(position2, (byte) ((charAt5 & '?') | 128));
            }
            i13++;
            position2++;
        }
        byteBuffer.position(position2);
    }

    @Override // up.d
    public final int b(CharSequence charSequence) {
        int length = charSequence.length();
        int i10 = 0;
        int i11 = 0;
        while (i11 < length && charSequence.charAt(i11) < 128) {
            i11++;
        }
        int i12 = length;
        while (true) {
            if (i11 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i11);
            if (charAt < 2048) {
                i12 += (127 - charAt) >>> 31;
                i11++;
            } else {
                int length2 = charSequence.length();
                while (i11 < length2) {
                    char charAt2 = charSequence.charAt(i11);
                    if (charAt2 < 2048) {
                        i10 += (127 - charAt2) >>> 31;
                    } else {
                        i10 += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i11) >= 65536) {
                                i11++;
                            } else {
                                throw new a(i11, length2);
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
}
