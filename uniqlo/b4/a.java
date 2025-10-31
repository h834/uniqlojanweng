package b4;

import a2.p;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.extractor.text.SubtitleDecoderException;
import c2.a;
import d2.k;
import d2.q;
import d2.y;
import java.nio.charset.Charset;
import java.util.List;
import u3.c;
import wd.d;

/* compiled from: Tx3gDecoder.java */
/* loaded from: classes.dex */
public final class a extends c {

    /* renamed from: m, reason: collision with root package name */
    public final q f6570m = new q();

    /* renamed from: n, reason: collision with root package name */
    public final boolean f6571n;

    /* renamed from: o, reason: collision with root package name */
    public final int f6572o;

    /* renamed from: p, reason: collision with root package name */
    public final int f6573p;

    /* renamed from: q, reason: collision with root package name */
    public final String f6574q;

    /* renamed from: r, reason: collision with root package name */
    public final float f6575r;

    /* renamed from: s, reason: collision with root package name */
    public final int f6576s;

    public a(List<byte[]> list) {
        if (list.size() == 1 && (list.get(0).length == 48 || list.get(0).length == 53)) {
            byte[] bArr = list.get(0);
            this.f6572o = bArr[24];
            this.f6573p = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
            int length = bArr.length - 43;
            int i10 = y.f11361a;
            this.f6574q = "Serif".equals(new String(bArr, 43, length, d.f34170c)) ? "serif" : "sans-serif";
            int i11 = bArr[25] * 20;
            this.f6576s = i11;
            boolean z10 = (bArr[0] & 32) != 0;
            this.f6571n = z10;
            if (z10) {
                this.f6575r = y.g(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i11, 0.0f, 0.95f);
                return;
            } else {
                this.f6575r = 0.85f;
                return;
            }
        }
        this.f6572o = 0;
        this.f6573p = -1;
        this.f6574q = "sans-serif";
        this.f6571n = false;
        this.f6575r = 0.85f;
        this.f6576s = -1;
    }

    public static void i(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        boolean z10;
        boolean z11;
        if (i10 != i11) {
            int i15 = i14 | 33;
            boolean z12 = true;
            if ((i10 & 1) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((i10 & 2) != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z10) {
                if (z11) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i12, i13, i15);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i12, i13, i15);
                }
            } else if (z11) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, i13, i15);
            }
            if ((i10 & 4) == 0) {
                z12 = false;
            }
            if (z12) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, i13, i15);
            }
            if (!z12 && !z10 && !z11) {
                spannableStringBuilder.setSpan(new StyleSpan(0), i12, i13, i15);
            }
        }
    }

    @Override // u3.c
    public final u3.d h(byte[] bArr, int i10, boolean z10) {
        boolean z11;
        String t7;
        boolean z12;
        int i11;
        int i12;
        float f10;
        int i13;
        q qVar = this.f6570m;
        qVar.E(bArr, i10);
        int i14 = 2;
        int i15 = 1;
        int i16 = 0;
        if (qVar.f11345c - qVar.f11344b >= 2) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            int A = qVar.A();
            if (A == 0) {
                t7 = "";
            } else {
                int i17 = qVar.f11344b;
                Charset C = qVar.C();
                int i18 = A - (qVar.f11344b - i17);
                if (C == null) {
                    C = d.f34170c;
                }
                t7 = qVar.t(i18, C);
            }
            if (t7.isEmpty()) {
                return b.f6577b;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(t7);
            i(spannableStringBuilder, this.f6572o, 0, 0, spannableStringBuilder.length(), 16711680);
            int length = spannableStringBuilder.length();
            int i19 = this.f6573p;
            if (i19 != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(((i19 & 255) << 24) | (i19 >>> 8)), 0, length, 16711713);
            }
            int length2 = spannableStringBuilder.length();
            String str = this.f6574q;
            if (str != "sans-serif") {
                spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length2, 16711713);
            }
            float f11 = this.f6575r;
            while (true) {
                int i20 = qVar.f11345c;
                int i21 = qVar.f11344b;
                if (i20 - i21 >= 8) {
                    int f12 = qVar.f();
                    int f13 = qVar.f();
                    if (f13 == 1937013100) {
                        if (qVar.f11345c - qVar.f11344b >= i14) {
                            i11 = i15;
                        } else {
                            i11 = i16;
                        }
                        if (i11 != 0) {
                            int A2 = qVar.A();
                            int i22 = i16;
                            while (i16 < A2) {
                                if (qVar.f11345c - qVar.f11344b >= 12) {
                                    i22 = i15;
                                }
                                if (i22 != 0) {
                                    int A3 = qVar.A();
                                    int A4 = qVar.A();
                                    qVar.H(i14);
                                    int v4 = qVar.v();
                                    qVar.H(i15);
                                    int f14 = qVar.f();
                                    if (A4 > spannableStringBuilder.length()) {
                                        i12 = A2;
                                        StringBuilder l10 = p.l("Truncating styl end (", A4, ") to cueText.length() (");
                                        l10.append(spannableStringBuilder.length());
                                        l10.append(").");
                                        k.f("Tx3gDecoder", l10.toString());
                                        A4 = spannableStringBuilder.length();
                                    } else {
                                        i12 = A2;
                                    }
                                    int i23 = A4;
                                    if (A3 >= i23) {
                                        k.f("Tx3gDecoder", "Ignoring styl with start (" + A3 + ") >= end (" + i23 + ").");
                                        i13 = i12;
                                        f10 = f11;
                                    } else {
                                        f10 = f11;
                                        i13 = i12;
                                        i(spannableStringBuilder, v4, this.f6572o, A3, i23, 0);
                                        if (f14 != i19) {
                                            spannableStringBuilder.setSpan(new ForegroundColorSpan((f14 >>> 8) | ((f14 & 255) << 24)), A3, i23, 33);
                                        }
                                    }
                                    i16++;
                                    i14 = 2;
                                    i15 = 1;
                                    i22 = 0;
                                    f11 = f10;
                                    A2 = i13;
                                } else {
                                    throw new SubtitleDecoderException("Unexpected subtitle format.");
                                }
                            }
                        } else {
                            throw new SubtitleDecoderException("Unexpected subtitle format.");
                        }
                    } else {
                        float f15 = f11;
                        if (f13 == 1952608120 && this.f6571n) {
                            i14 = 2;
                            if (qVar.f11345c - qVar.f11344b >= 2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                f11 = y.g(qVar.A() / this.f6576s, 0.0f, 0.95f);
                            } else {
                                throw new SubtitleDecoderException("Unexpected subtitle format.");
                            }
                        } else {
                            i14 = 2;
                            f11 = f15;
                        }
                    }
                    qVar.G(i21 + f12);
                    i15 = 1;
                    i16 = 0;
                } else {
                    float f16 = f11;
                    a.C0081a c0081a = new a.C0081a();
                    c0081a.f7043a = spannableStringBuilder;
                    c0081a.f7047e = f16;
                    c0081a.f7048f = 0;
                    c0081a.f7049g = 0;
                    return new b(c0081a.a());
                }
            }
        } else {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
    }
}
