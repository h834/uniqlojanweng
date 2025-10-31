package t0;

import android.text.SpannableStringBuilder;
import t0.f;

/* compiled from: BidiFormatter.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final String f31380d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f31381e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f31382f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f31383g;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f31384a;

    /* renamed from: b, reason: collision with root package name */
    public final int f31385b;

    /* renamed from: c, reason: collision with root package name */
    public final e f31386c;

    /* compiled from: BidiFormatter.java */
    /* renamed from: t0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0440a {

        /* renamed from: e, reason: collision with root package name */
        public static final byte[] f31387e = new byte[1792];

        /* renamed from: a, reason: collision with root package name */
        public final CharSequence f31388a;

        /* renamed from: b, reason: collision with root package name */
        public final int f31389b;

        /* renamed from: c, reason: collision with root package name */
        public int f31390c;

        /* renamed from: d, reason: collision with root package name */
        public char f31391d;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f31387e[i10] = Character.getDirectionality(i10);
            }
        }

        public C0440a(CharSequence charSequence) {
            this.f31388a = charSequence;
            this.f31389b = charSequence.length();
        }

        public final byte a() {
            int i10 = this.f31390c - 1;
            CharSequence charSequence = this.f31388a;
            char charAt = charSequence.charAt(i10);
            this.f31391d = charAt;
            if (Character.isLowSurrogate(charAt)) {
                int codePointBefore = Character.codePointBefore(charSequence, this.f31390c);
                this.f31390c -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f31390c--;
            char c10 = this.f31391d;
            if (c10 < 1792) {
                return f31387e[c10];
            }
            return Character.getDirectionality(c10);
        }
    }

    static {
        f.d dVar = f.f31398c;
        f31380d = Character.toString((char) 8206);
        f31381e = Character.toString((char) 8207);
        f31382f = new a(false, 2, dVar);
        f31383g = new a(true, 2, dVar);
    }

    public a(boolean z10, int i10, f.d dVar) {
        this.f31384a = z10;
        this.f31385b = i10;
        this.f31386c = dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x006e, code lost:
    
        if (r1 != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0071, code lost:
    
        if (r2 == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008f, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0077, code lost:
    
        if (r0.f31390c <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x007d, code lost:
    
        switch(r0.a()) {
            case 14: goto L66;
            case 15: goto L66;
            case 16: goto L65;
            case 17: goto L65;
            case 18: goto L64;
            default: goto L70;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0081, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0084, code lost:
    
        if (r1 != r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x008c, code lost:
    
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0088, code lost:
    
        if (r1 != r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:?, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(CharSequence charSequence) {
        byte directionality;
        C0440a c0440a = new C0440a(charSequence);
        c0440a.f31390c = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = c0440a.f31390c;
            if (i13 < c0440a.f31389b && i10 == 0) {
                CharSequence charSequence2 = c0440a.f31388a;
                char charAt = charSequence2.charAt(i13);
                c0440a.f31391d = charAt;
                if (Character.isHighSurrogate(charAt)) {
                    int codePointAt = Character.codePointAt(charSequence2, c0440a.f31390c);
                    c0440a.f31390c = Character.charCount(codePointAt) + c0440a.f31390c;
                    directionality = Character.getDirectionality(codePointAt);
                } else {
                    c0440a.f31390c++;
                    char c10 = c0440a.f31391d;
                    if (c10 < 1792) {
                        directionality = C0440a.f31387e[c10];
                    } else {
                        directionality = Character.getDirectionality(c10);
                    }
                }
                if (directionality != 0) {
                    if (directionality != 1 && directionality != 2) {
                        if (directionality != 9) {
                            switch (directionality) {
                                case 14:
                                case 15:
                                    i12++;
                                    i11 = -1;
                                    continue;
                                case 16:
                                case 17:
                                    i12++;
                                    i11 = 1;
                                    continue;
                                case 18:
                                    i12--;
                                    i11 = 0;
                                    continue;
                            }
                        }
                    } else if (i12 == 0) {
                    }
                } else if (i12 == 0) {
                }
                i10 = i12;
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0041, code lost:
    
        return 1;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:34:0x0020. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(CharSequence charSequence) {
        C0440a c0440a = new C0440a(charSequence);
        c0440a.f31390c = c0440a.f31389b;
        int i10 = 0;
        while (true) {
            int i11 = i10;
            while (c0440a.f31390c > 0) {
                byte a10 = c0440a.a();
                if (a10 != 0) {
                    if (a10 != 1 && a10 != 2) {
                        if (a10 != 9) {
                            switch (a10) {
                                case 14:
                                case 15:
                                    if (i10 == i11) {
                                        break;
                                    }
                                    i11--;
                                    break;
                                case 16:
                                case 17:
                                    if (i10 == i11) {
                                        break;
                                    }
                                    i11--;
                                    break;
                                case 18:
                                    i11++;
                                    break;
                                default:
                                    if (i10 != 0) {
                                        break;
                                    } else {
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            continue;
                        }
                    } else if (i11 != 0) {
                        if (i10 == 0) {
                            break;
                        }
                    }
                } else if (i11 != 0) {
                    if (i10 == 0) {
                        break;
                    }
                }
            }
            return 0;
            i10 = i11;
        }
        return -1;
    }

    public final SpannableStringBuilder c(CharSequence charSequence, e eVar) {
        boolean z10;
        f.d dVar;
        char c10;
        f.d dVar2;
        String str;
        if (charSequence == null) {
            return null;
        }
        boolean b9 = ((f.c) eVar).b(charSequence, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if ((this.f31385b & 2) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        String str2 = f31381e;
        String str3 = f31380d;
        boolean z11 = this.f31384a;
        if (z10) {
            if (b9) {
                dVar2 = f.f31397b;
            } else {
                dVar2 = f.f31396a;
            }
            boolean b10 = dVar2.b(charSequence, charSequence.length());
            if (!z11 && (b10 || a(charSequence) == 1)) {
                str = str3;
            } else if (!z11 || (b10 && a(charSequence) != -1)) {
                str = "";
            } else {
                str = str2;
            }
            spannableStringBuilder.append((CharSequence) str);
        }
        if (b9 != z11) {
            if (b9) {
                c10 = 8235;
            } else {
                c10 = 8234;
            }
            spannableStringBuilder.append(c10);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (b9) {
            dVar = f.f31397b;
        } else {
            dVar = f.f31396a;
        }
        boolean b11 = dVar.b(charSequence, charSequence.length());
        if (!z11 && (b11 || b(charSequence) == 1)) {
            str2 = str3;
        } else if (!z11 || (b11 && b(charSequence) != -1)) {
            str2 = "";
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
