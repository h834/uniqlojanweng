package ij;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import java.util.Date;
import kk.a;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellCouponBindingImpl.java */
/* loaded from: classes2.dex */
public final class j1 extends i1 implements c.a {
    public static final SparseIntArray T;
    public final mj.c Q;
    public final mj.c R;
    public long S;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        T = sparseIntArray;
        sparseIntArray.put(R.id.barrier, 13);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j1(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r16[9], (TextView) r16[8], (TextView) r16[11], (TextView) r16[10], (ConstraintLayout) r16[1], (TextView) r16[6], (ImageView) r16[4], (TextView) r16[5], (ImageView) r16[2], (Button) r16[12], (TextView) r16[7], (TextView) r16[3]);
        Object[] b02 = h1.v.b0(fVar, view, 14, null, T);
        this.S = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        ((CardView) b02[0]).setTag(null);
        this.M.setTag(null);
        this.N.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.Q = new mj.c(this, 1);
        this.R = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        boolean z12;
        boolean z13;
        int i12;
        int i13;
        int i14;
        boolean z14;
        boolean z15;
        int i15;
        boolean z16;
        boolean z17;
        float f10;
        String str;
        String str2;
        String str3;
        Date date;
        String str4;
        String str5;
        Drawable drawable;
        String str6;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        long j11;
        boolean z22;
        long j12;
        boolean z23;
        int i16;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        int i17;
        int i18;
        int i19;
        int i20;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Drawable drawable2;
        Date date2;
        boolean z28;
        boolean z29;
        boolean z30;
        String str12;
        String str13;
        float f11;
        int i21;
        String string;
        TextView textView;
        int i22;
        Context context;
        int i23;
        TextView textView2;
        Drawable drawable3;
        int i24;
        int I;
        int i25;
        int I2;
        boolean z31;
        boolean z32;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        long j20;
        long j21;
        long j22;
        synchronized (this) {
            j10 = this.S;
            this.S = 0L;
        }
        a.b bVar = this.O;
        jk.w wVar = this.P;
        boolean z33 = false;
        float f12 = 0.0f;
        if ((j10 & 7) != 0) {
            long j23 = j10 & 5;
            if (j23 != 0) {
                if (bVar != null) {
                    z11 = bVar.f21428l;
                    z29 = bVar.f21426j;
                    z30 = bVar.b();
                    z14 = bVar.f21426j;
                    str12 = bVar.f21422e;
                    z28 = bVar.f21427k;
                    str7 = bVar.f21420c;
                    str13 = bVar.a();
                } else {
                    z11 = false;
                    z28 = false;
                    z29 = false;
                    z14 = false;
                    z30 = false;
                    str12 = null;
                    str7 = null;
                    str13 = null;
                }
                if (j23 != 0) {
                    if (z11) {
                        j22 = 65536;
                    } else {
                        j22 = 32768;
                    }
                    j10 |= j22;
                }
                if ((j10 & 5) != 0) {
                    if (z29) {
                        j21 = 4096;
                    } else {
                        j21 = 2048;
                    }
                    j10 |= j21;
                }
                if ((j10 & 5) != 0) {
                    if (z30) {
                        j19 = j10 | 67108864;
                        j20 = 68719476736L;
                    } else {
                        j19 = j10 | 33554432;
                        j20 = 34359738368L;
                    }
                    j10 = j19 | j20;
                }
                if ((j10 & 5) != 0) {
                    if (z14) {
                        j17 = j10 | 16 | 64 | 256 | 1024 | 16384 | 1048576 | 16777216 | 1073741824;
                        j18 = 4294967296L;
                    } else {
                        j17 = j10 | 8 | 32 | 128 | 512 | 8192 | 524288 | 8388608 | 536870912;
                        j18 = 2147483648L;
                    }
                    j10 = j17 | j18;
                }
                if ((j10 & 33554432) != 0) {
                    if (z14) {
                        j16 = 17179869184L;
                    } else {
                        j16 = 8589934592L;
                    }
                    j10 |= j16;
                }
                if (z29) {
                    f11 = 0.6f;
                } else {
                    f11 = 1.0f;
                }
                if (z30) {
                    str8 = this.J.getResources().getString(R.string.text_expire_soon);
                } else {
                    str8 = this.J.getResources().getString(R.string.text_coupon_until_date, "");
                }
                TextView textView3 = this.H;
                if (z14) {
                    i21 = R.color.tertiary_gray_150;
                } else {
                    i21 = R.color.primary_black;
                }
                i17 = h1.v.I(textView3, i21);
                if (z14) {
                    string = this.L.getResources().getString(R.string.text_redeemed);
                } else {
                    string = this.L.getResources().getString(R.string.text_usecoupon_button);
                }
                if (z14) {
                    textView = this.C;
                    i22 = R.color.tertiary_gray_150;
                } else {
                    textView = this.C;
                    i22 = R.color.tertiary_gray_500;
                }
                int I3 = h1.v.I(textView, i22);
                if (z14) {
                    str11 = string;
                    i18 = h1.v.I(this.M, R.color.tertiary_gray_150);
                } else {
                    str11 = string;
                    i18 = h1.v.I(this.M, R.color.primary_black);
                }
                if (z14) {
                    context = this.L.getContext();
                    i23 = R.drawable.frame_solid_grey_150_no_rounded;
                } else {
                    context = this.L.getContext();
                    i23 = R.drawable.frame_solid_black_no_rounded;
                }
                int i26 = i23;
                i19 = I3;
                Drawable a10 = j.a.a(context, i26);
                if (z14) {
                    textView2 = this.E;
                    drawable3 = a10;
                    i24 = R.color.tertiary_gray_150;
                } else {
                    textView2 = this.E;
                    drawable3 = a10;
                    i24 = R.color.tertiary_gray_500;
                }
                int I4 = h1.v.I(textView2, i24);
                boolean z34 = !z14;
                if (z14) {
                    i20 = I4;
                    z16 = z34;
                    I = h1.v.I(this.D, R.color.tertiary_gray_150);
                } else {
                    i20 = I4;
                    z16 = z34;
                    I = h1.v.I(this.D, R.color.primary_black);
                }
                if (z14) {
                    i25 = I;
                    I2 = h1.v.I(this.F, R.color.tertiary_gray_150);
                } else {
                    i25 = I;
                    I2 = h1.v.I(this.F, R.color.primary_black);
                }
                z13 = !z28;
                if ((j10 & 5) != 0) {
                    if (z13) {
                        j15 = 4194304;
                    } else {
                        j15 = 2097152;
                    }
                    j10 |= j15;
                }
                if (str12 != null) {
                    z31 = str12.isEmpty();
                } else {
                    z31 = false;
                }
                if (str13 != null) {
                    z32 = str13.isEmpty();
                } else {
                    z32 = false;
                }
                boolean z35 = !z31;
                z17 = !z32;
                if ((j10 & 5) != 0) {
                    if (z35) {
                        j14 = 262144;
                    } else {
                        j14 = 131072;
                    }
                    j10 |= j14;
                }
                if ((j10 & 5) != 0) {
                    if (z17) {
                        j13 = 268435456;
                    } else {
                        j13 = 134217728;
                    }
                    j10 |= j13;
                }
                int i27 = I2;
                z10 = z35;
                i10 = i25;
                drawable2 = drawable3;
                str10 = str13;
                str9 = str12;
                i11 = i27;
                boolean z36 = z30;
                f12 = f11;
                z12 = z36;
            } else {
                i10 = 0;
                z10 = false;
                i11 = 0;
                z11 = false;
                z12 = false;
                z13 = false;
                i17 = 0;
                i18 = 0;
                z14 = false;
                i19 = 0;
                i20 = 0;
                z16 = false;
                z17 = false;
                str7 = null;
                str8 = null;
                str9 = null;
                str10 = null;
                str11 = null;
                drawable2 = null;
            }
            if (bVar != null) {
                date2 = bVar.f21421d;
            } else {
                date2 = null;
            }
            if (wVar != null) {
                drawable = drawable2;
                float f13 = f12;
                date = date2;
                str = str9;
                z15 = wVar.B;
                str2 = str8;
                i13 = i17;
                i14 = i20;
                str5 = str11;
                i15 = i18;
                str3 = str10;
                f10 = f13;
                int i28 = i19;
                str4 = str7;
                i12 = i28;
            } else {
                str2 = str8;
                i13 = i17;
                i14 = i20;
                drawable = drawable2;
                str5 = str11;
                i15 = i18;
                str3 = str10;
                f10 = f12;
                date = date2;
                str = str9;
                z15 = false;
                int i29 = i19;
                str4 = str7;
                i12 = i29;
            }
        } else {
            i10 = 0;
            z10 = false;
            i11 = 0;
            z11 = false;
            z12 = false;
            z13 = false;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            z14 = false;
            z15 = false;
            i15 = 0;
            z16 = false;
            z17 = false;
            f10 = 0.0f;
            str = null;
            str2 = null;
            str3 = null;
            date = null;
            str4 = null;
            str5 = null;
            drawable = null;
        }
        long j24 = j10 & 5;
        if (j24 != 0) {
            if (z11) {
                z25 = true;
            } else {
                z25 = z16;
            }
            if (z10) {
                z18 = z11;
            } else {
                z18 = false;
            }
            if (z13) {
                z26 = z16;
            } else {
                z26 = false;
            }
            if (z17) {
                z27 = z11;
            } else {
                z27 = false;
            }
            z21 = z26;
            z20 = z27;
            j11 = 1048576;
            boolean z37 = z25;
            str6 = str2;
            z19 = z37;
        } else {
            str6 = str2;
            z18 = false;
            z19 = false;
            z20 = false;
            z21 = false;
            j11 = 1048576;
        }
        if ((j10 & j11) != 0) {
            z22 = !z11;
        } else {
            z22 = false;
        }
        if ((j10 & 33554432) != 0) {
            if (z14) {
                z23 = z22;
                j12 = j10;
                i16 = h1.v.I(this.J, R.color.tertiary_gray_150);
            } else {
                j12 = j10;
                z23 = z22;
                i16 = h1.v.I(this.J, R.color.primary_black);
            }
        } else {
            j12 = j10;
            z23 = z22;
            i16 = 0;
        }
        if (j24 != 0) {
            if (z14) {
                z33 = z23;
            }
            if (z12) {
                i16 = h1.v.I(this.J, R.color.primary_red);
            }
            z24 = z33;
        } else {
            i16 = 0;
            z24 = false;
        }
        if (j24 != 0) {
            i1.i.c(this.C, str);
            this.C.setTextColor(i12);
            this.D.setTextColor(i10);
            lj.b.w(this.D, z18, null, null);
            i1.i.c(this.E, str3);
            this.E.setTextColor(i14);
            this.F.setTextColor(i11);
            lj.b.w(this.F, z20, null, null);
            this.H.setTextColor(i13);
            lj.b.w(this.H, z19, null, null);
            lj.b.w(this.I, z21, null, null);
            i1.i.c(this.J, str6);
            this.J.setTextColor(i16);
            lj.b.w(this.J, z19, null, null);
            this.L.setBackground(drawable);
            this.L.setEnabled(z16);
            i1.i.c(this.L, str5);
            i1.i.c(this.M, str4);
            this.M.setTextColor(i15);
            lj.b.w(this.N, z24, null, null);
            if (h1.v.f15074v >= 11) {
                this.K.setAlpha(f10);
            }
        }
        if ((j12 & 4) != 0) {
            this.G.setOnClickListener(this.Q);
            this.L.setOnClickListener(this.R);
        }
        if ((j12 & 7) != 0) {
            lj.b.g(this.H, date, Boolean.valueOf(z15));
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.S != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.S = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                a.b item = this.O;
                jk.w wVar = this.P;
                if (wVar != null) {
                    z10 = true;
                }
                if (z10) {
                    wVar.getClass();
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (!item.f21426j) {
                        String str = wVar.E;
                        if (str != null) {
                            wVar.f20389x.c(new Pair<>(str, item));
                            return;
                        } else {
                            Intrinsics.k("memberId");
                            throw null;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        a.b bVar = this.O;
        jk.w wVar2 = this.P;
        if (wVar2 != null) {
            z10 = true;
        }
        if (z10) {
            wVar2.y(bVar);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.i1
    public final void n0(a.b bVar) {
        this.O = bVar;
        synchronized (this) {
            this.S |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.i1
    public final void o0(jk.w wVar) {
        this.P = wVar;
        synchronized (this) {
            this.S |= 2;
        }
        o(207);
        f0();
    }
}
