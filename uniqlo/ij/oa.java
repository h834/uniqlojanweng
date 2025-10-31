package ij;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellProductItemCommentBindingImpl.java */
/* loaded from: classes2.dex */
public final class oa extends na implements c.a {

    @NonNull
    public final ImageView S;

    @NonNull
    public final View T;

    @NonNull
    public final View U;
    public final mj.c V;
    public final mj.c W;
    public final mj.c X;
    public long Y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oa(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ConstraintLayout) r16[9], (TextView) r16[13], (TextView) r16[6], (TextView) r16[3], (TextView) r16[7], (RatingBar) r16[2], (TextView) r16[1], (TextView) r16[11], (TextView) r16[10], (TextView) r16[5], (TextView) r16[8], (ProgressBar) r16[16], (TextView) r16[4]);
        Object[] b02 = h1.v.b0(fVar, view, 17, null, null);
        this.Y = -1L;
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
        this.M.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        ImageView imageView = (ImageView) b02[12];
        this.S = imageView;
        imageView.setTag(null);
        View view2 = (View) b02[14];
        this.T = view2;
        view2.setTag(null);
        View view3 = (View) b02[15];
        this.U = view3;
        view3.setTag(null);
        this.N.setTag(null);
        this.O.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.V = new mj.c(this, 2);
        this.W = new mj.c(this, 3);
        this.X = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x033e  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        int i10;
        boolean z10;
        String str2;
        int i11;
        boolean z11;
        boolean z12;
        boolean z13;
        Long l10;
        boolean z14;
        Drawable drawable;
        String str3;
        String str4;
        boolean z15;
        boolean z16;
        String str5;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        boolean z17;
        String str6;
        boolean z18;
        int i12;
        String str7;
        long j11;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        h1.n nVar;
        String str8;
        Long l11;
        boolean z26;
        String str9;
        String str10;
        boolean z27;
        String str11;
        boolean z28;
        long j12;
        long j13;
        boolean z29;
        long j14;
        long j15;
        boolean z30;
        boolean z31;
        Integer num;
        boolean z32;
        h1.n nVar2;
        boolean z33;
        long j16;
        long j17;
        h1.n nVar3;
        boolean z34;
        int i13;
        h1.o<gm.a> oVar;
        gm.a aVar;
        boolean z35;
        boolean z36;
        Drawable drawable2;
        String str12;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        int i14;
        int i15;
        String str13;
        boolean z37;
        String str14;
        Long l12;
        boolean z38;
        Drawable drawable3;
        String str15;
        ColorStateList colorStateList5;
        ColorStateList colorStateList6;
        int i16;
        int i17;
        String str16;
        String str17;
        boolean z39;
        boolean z40;
        boolean z41;
        Integer num2;
        h1.q qVar;
        int i18;
        long j18;
        long j19;
        String str18;
        boolean z42;
        long j20;
        String str19;
        Integer num3;
        boolean z43;
        int i19;
        int i20;
        int I;
        long j21;
        long j22;
        long j23;
        int i21;
        synchronized (this) {
            j10 = this.Y;
            this.Y = 0L;
        }
        hm.g gVar = this.Q;
        String str20 = this.R;
        wl.i1 i1Var = this.P;
        if ((j10 & 111) != 0) {
            long j24 = j10 & 72;
            if (j24 != 0) {
                if (gVar != null) {
                    num3 = gVar.f16009i;
                    str14 = gVar.c(this.f15082e.getContext());
                    z43 = gVar.A;
                    str13 = gVar.f16004b;
                    Long l13 = gVar.f16011q;
                    z37 = gVar.C;
                    z14 = gVar.B;
                    Integer num4 = gVar.f16019z;
                    if (num4 != null) {
                        i21 = num4.intValue();
                        l12 = l13;
                    } else {
                        l12 = l13;
                        i21 = 0;
                    }
                    if (i21 > 999) {
                        str19 = "999+";
                    } else if (num4 == null || (str19 = num4.toString()) == null) {
                        str19 = "0";
                    }
                } else {
                    str19 = null;
                    num3 = null;
                    z43 = false;
                    str13 = null;
                    z14 = false;
                    z37 = false;
                    str14 = null;
                    l12 = null;
                }
                if (j24 != 0) {
                    if (z43) {
                        j22 = j10 | 4096 | 16777216;
                        j23 = 67108864;
                    } else {
                        j22 = j10 | 2048 | 8388608;
                        j23 = 33554432;
                    }
                    j10 = j22 | j23;
                }
                if ((j10 & 72) != 0) {
                    if (z14) {
                        j21 = 16384;
                    } else {
                        j21 = 8192;
                    }
                    j10 |= j21;
                }
                int h02 = h1.v.h0(num3);
                StringBuilder sb2 = new StringBuilder();
                long j25 = j10;
                sb2.append(this.L.getResources().getString(R.string.text_with_colon_and_space, this.L.getResources().getString(R.string.text_fit)));
                sb2.append(str14);
                String sb3 = sb2.toString();
                Context context = this.C.getContext();
                if (z43) {
                    i19 = R.drawable.helpful_button_border;
                } else {
                    i19 = R.drawable.frame_solid_black_no_rounded;
                }
                Drawable a10 = j.a.a(context, i19);
                Context context2 = this.K.getContext();
                int i22 = R.color.text_color_white_selector;
                if (z43) {
                    i20 = R.color.text_color_primary_selector;
                } else {
                    i20 = R.color.text_color_white_selector;
                }
                colorStateList3 = j0.a.getColorStateList(context2, i20);
                Context context3 = this.J.getContext();
                if (z43) {
                    i22 = R.color.text_color_primary_selector;
                }
                colorStateList4 = j0.a.getColorStateList(context3, i22);
                if (z14) {
                    str5 = sb3;
                    I = h1.v.I(this.D, R.color.noticeable);
                } else {
                    str5 = sb3;
                    I = h1.v.I(this.D, R.color.tertiary_gray_150);
                }
                i14 = I;
                String str21 = str19;
                drawable2 = a10;
                j10 = j25;
                z38 = z43;
                i15 = h02;
                str12 = str21;
            } else {
                drawable2 = null;
                str12 = null;
                colorStateList3 = null;
                colorStateList4 = null;
                i14 = 0;
                i15 = 0;
                str13 = null;
                z14 = false;
                z37 = false;
                str14 = null;
                l12 = null;
                z38 = false;
                str5 = null;
            }
            long j26 = j10 & 104;
            if (j26 != 0) {
                if (gVar != null) {
                    drawable3 = drawable2;
                    str18 = gVar.u;
                } else {
                    drawable3 = drawable2;
                    str18 = null;
                }
                if (i1Var != null) {
                    z42 = i1Var.C1();
                    str15 = str12;
                    z10 = i1Var.L.w0();
                } else {
                    str15 = str12;
                    z10 = false;
                    z42 = false;
                }
                if (j26 != 0) {
                    if (z10) {
                        j10 |= 65536;
                    } else {
                        j10 |= 32768;
                    }
                }
                if (str18 != null) {
                    z40 = true;
                } else {
                    z40 = false;
                }
                z41 = !z42;
                if ((j10 & 104) != 0) {
                    if (z40) {
                        j20 = 256;
                    } else {
                        j20 = 128;
                    }
                    j10 |= j20;
                }
                if ((j10 & 104) != 0) {
                    if (z41) {
                        j10 |= 4194304;
                    } else {
                        j10 |= 2097152;
                    }
                }
                if ((j10 & 72) != 0) {
                    colorStateList5 = colorStateList3;
                    StringBuilder sb4 = new StringBuilder();
                    colorStateList6 = colorStateList4;
                    i16 = i14;
                    i17 = i15;
                    str16 = str13;
                    sb4.append(this.O.getResources().getString(R.string.text_with_colon_and_space, this.O.getResources().getString(R.string.text_purchased_size)));
                    sb4.append(str18);
                    str17 = sb4.toString();
                } else {
                    colorStateList5 = colorStateList3;
                    colorStateList6 = colorStateList4;
                    i16 = i14;
                    i17 = i15;
                    str16 = str13;
                    str17 = null;
                }
                z39 = (j10 & 96) != 0 ? !z10 : false;
            } else {
                drawable3 = drawable2;
                str15 = str12;
                colorStateList5 = colorStateList3;
                colorStateList6 = colorStateList4;
                i16 = i14;
                i17 = i15;
                str16 = str13;
                str17 = null;
                z10 = false;
                z39 = false;
                z40 = false;
                z41 = false;
            }
            if (gVar != null) {
                num2 = gVar.f16012r;
            } else {
                num2 = null;
            }
            if (i1Var != null) {
                qVar = i1Var.V0;
            } else {
                qVar = null;
            }
            k0(2, qVar);
            int h03 = h1.v.h0(num2);
            if (qVar != null) {
                i18 = qVar.f15072b;
            } else {
                i18 = 0;
            }
            if (i18 == h03) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((j10 & 111) != 0) {
                if (z11) {
                    j18 = j10 | 1048576;
                    j19 = 1073741824;
                } else {
                    j18 = j10 | 524288;
                    j19 = 536870912;
                }
                j10 = j18 | j19;
            }
            if ((j10 & 110) != 0) {
                if (z11) {
                    j10 |= 268435456;
                } else {
                    j10 |= 134217728;
                }
            }
            str6 = str17;
            str4 = str14;
            l10 = l12;
            z13 = z38;
            z12 = z41;
            str3 = str15;
            colorStateList2 = colorStateList6;
            i10 = i17;
            str = str20;
            z15 = z39;
            z17 = z40;
            i11 = i16;
            str2 = str16;
            z16 = z37;
            drawable = drawable3;
            colorStateList = colorStateList5;
        } else {
            str = str20;
            i10 = 0;
            z10 = false;
            str2 = null;
            i11 = 0;
            z11 = false;
            z12 = false;
            z13 = false;
            l10 = null;
            z14 = false;
            drawable = null;
            str3 = null;
            str4 = null;
            z15 = false;
            z16 = false;
            str5 = null;
            colorStateList = null;
            colorStateList2 = null;
            z17 = false;
            str6 = null;
        }
        long j27 = j10 & 104;
        if (j27 != 0) {
            if (z17) {
                z36 = z12;
            } else {
                z36 = false;
            }
            z18 = z36;
        } else {
            z18 = false;
        }
        if ((j10 & 1074790400) != 0) {
            if (i1Var != null) {
                str7 = str3;
                oVar = i1Var.W0;
                i12 = i10;
                i13 = 0;
            } else {
                str7 = str3;
                i12 = i10;
                i13 = 0;
                oVar = null;
            }
            k0(i13, oVar);
            if (oVar != null) {
                aVar = oVar.f15070b;
            } else {
                aVar = null;
            }
            j11 = 0;
            if ((j10 & 1048576) != 0 && aVar == gm.a.REPORT_ABUSE) {
                z35 = true;
            } else {
                z35 = false;
            }
            if ((j10 & 1073741824) != 0) {
                z20 = z35;
                if (aVar == gm.a.LIKE) {
                    z19 = true;
                }
            } else {
                z20 = z35;
            }
            z19 = false;
        } else {
            i12 = i10;
            str7 = str3;
            j11 = 0;
            z19 = false;
            z20 = false;
        }
        if ((j10 & 4194304) != j11) {
            if (gVar != null) {
                str4 = gVar.c(this.f15082e.getContext());
            }
            if (str4 != null) {
                z21 = true;
                if ((j10 & 268435456) == 0) {
                    if (i1Var != null) {
                        z22 = z19;
                        nVar3 = i1Var.X0;
                        z23 = z21;
                    } else {
                        z22 = z19;
                        z23 = z21;
                        nVar3 = null;
                    }
                    k0(1, nVar3);
                    if (nVar3 != null) {
                        z25 = nVar3.f15069b;
                        nVar = nVar3;
                        z34 = true;
                    } else {
                        nVar = nVar3;
                        z34 = true;
                        z25 = false;
                    }
                    if (z25 == z34) {
                        z24 = true;
                    } else {
                        z24 = false;
                    }
                } else {
                    z22 = z19;
                    z23 = z21;
                    z24 = false;
                    z25 = false;
                    nVar = null;
                }
                boolean z44 = z24;
                if ((j10 & 65536) == 0 && gVar != null) {
                    Context context4 = this.f15082e.getContext();
                    z26 = z25;
                    Intrinsics.checkNotNullParameter(context4, "context");
                    l11 = l10;
                    str8 = str2;
                    List e10 = zr.p.e(gVar.f16006d, gVar.b(context4), hm.g.d(R.string.text_height, context4, gVar.f16016w), hm.g.d(R.string.text_weight, context4, gVar.f16017x), hm.g.d(R.string.text_shoe_size, context4, gVar.f16018y), gVar.f16007e);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : e10) {
                        if (lj.o0.f((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    str9 = zr.z.z(arrayList, " ·  ", null, null, null, 62);
                } else {
                    str8 = str2;
                    l11 = l10;
                    z26 = z25;
                    str9 = null;
                }
                if ((j10 & 32768) == 0 && gVar != null) {
                    Context context5 = this.f15082e.getContext();
                    Intrinsics.checkNotNullParameter(context5, "context");
                    z27 = false;
                    str10 = str9;
                    List e11 = zr.p.e(gVar.f16008f, gVar.f16006d, gVar.b(context5), hm.g.d(R.string.text_height, context5, gVar.f16016w), hm.g.d(R.string.text_weight, context5, gVar.f16017x), hm.g.d(R.string.text_shoe_size, context5, gVar.f16018y), gVar.f16007e);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : e11) {
                        if (lj.o0.f((String) obj2)) {
                            arrayList2.add(obj2);
                        }
                    }
                    str11 = zr.z.z(arrayList2, " · ", null, null, null, 62);
                } else {
                    str10 = str9;
                    z27 = false;
                    str11 = null;
                }
                if (j27 == 0) {
                    if (z10) {
                        str11 = str10;
                    }
                    if (z12) {
                        z28 = z23;
                    } else {
                        z28 = z27;
                    }
                } else {
                    z28 = z27;
                    str11 = null;
                }
                j12 = j10 & 111;
                if (j12 == 0) {
                    if (!z11) {
                        z20 = z27;
                    }
                    if (!z11) {
                        z22 = z27;
                    }
                    if (j12 != 0) {
                        if (z20) {
                            j17 = 1024;
                        } else {
                            j17 = 512;
                        }
                        j10 |= j17;
                    }
                    if ((j10 & 111) != 0) {
                        if (z22) {
                            j16 = 262144;
                        } else {
                            j16 = 131072;
                        }
                        j10 |= j16;
                    }
                } else {
                    z20 = z27;
                    z22 = z20;
                }
                j13 = j10 & 110;
                if (j13 == 0 && z11) {
                    z29 = z44;
                } else {
                    z29 = z27;
                }
                if ((j10 & 263168) != 0) {
                    if (i1Var != null) {
                        nVar2 = i1Var.X0;
                    } else {
                        nVar2 = nVar;
                    }
                    k0(1, nVar2);
                    if (nVar2 != null) {
                        z33 = nVar2.f15069b;
                    } else {
                        z33 = z26;
                    }
                    if (z33) {
                        j14 = 111;
                        z44 = true;
                        j15 = j10 & j14;
                        if (j15 != 0) {
                            if (z20) {
                                z32 = z44;
                            } else {
                                z32 = z27;
                            }
                            if (z22) {
                                z27 = z44;
                            }
                            z30 = !z32;
                            z31 = !z27;
                        } else {
                            z30 = z27;
                            z31 = z30;
                        }
                        if ((j10 & 72) != 0) {
                            this.C.setBackground(drawable);
                            i1.j.b(this.C, this.X, z13);
                            this.D.setTextColor(i11);
                            i1.j.b(this.D, this.W, z14);
                            i1.i.c(this.E, str8);
                            lj.b.e(this.F, l11);
                            RatingBar ratingBar = this.H;
                            float f10 = i12;
                            Intrinsics.checkNotNullParameter(ratingBar, "<this>");
                            Intrinsics.checkNotNullParameter(ratingBar, "<this>");
                            if (f10 % 1 >= 0.5f) {
                                ratingBar.setRating(((int) f10) + 0.5f);
                            } else {
                                ratingBar.setRating((int) f10);
                            }
                            i1.i.c(this.J, str7);
                            this.J.setTextColor(colorStateList2);
                            this.K.setTextColor(colorStateList);
                            i1.i.c(this.L, str5);
                            lj.b.w(this.M, z16, null, null);
                            i1.j.b(this.S, this.V, z14);
                            i1.i.c(this.O, str6);
                        }
                        if (j15 != 0) {
                            this.C.setEnabled(z31);
                            this.D.setEnabled(z30);
                            this.J.setEnabled(z31);
                            this.K.setEnabled(z31);
                            this.S.setEnabled(z30);
                        }
                        if ((96 & j10) != 0) {
                            num = null;
                            lj.b.w(this.C, z10, null, null);
                            lj.b.w(this.D, z10, null, null);
                            lj.b.w(this.S, z10, null, null);
                            lj.b.w(this.T, z10, null, null);
                            lj.b.w(this.U, z15, null, null);
                        } else {
                            num = null;
                        }
                        if ((j10 & 104) != 0) {
                            i1.i.c(this.G, str11);
                            lj.b.w(this.L, z28, num, num);
                            lj.b.w(this.O, z18, num, num);
                        }
                        if ((j10 & 80) != 0) {
                            i1.i.c(this.I, str);
                        }
                        if (j13 != 0) {
                            lj.b.w(this.N, z29, null, null);
                            return;
                        }
                        return;
                    }
                    z44 = z27;
                }
                j14 = 111;
                j15 = j10 & j14;
                if (j15 != 0) {
                }
                if ((j10 & 72) != 0) {
                }
                if (j15 != 0) {
                }
                if ((96 & j10) != 0) {
                }
                if ((j10 & 104) != 0) {
                }
                if ((j10 & 80) != 0) {
                }
                if (j13 != 0) {
                }
            }
        }
        z21 = false;
        if ((j10 & 268435456) == 0) {
        }
        boolean z442 = z24;
        if ((j10 & 65536) == 0) {
        }
        str8 = str2;
        l11 = l10;
        z26 = z25;
        str9 = null;
        if ((j10 & 32768) == 0) {
        }
        str10 = str9;
        z27 = false;
        str11 = null;
        if (j27 == 0) {
        }
        j12 = j10 & 111;
        if (j12 == 0) {
        }
        j13 = j10 & 110;
        if (j13 == 0) {
        }
        z29 = z27;
        if ((j10 & 263168) != 0) {
        }
        j14 = 111;
        j15 = j10 & j14;
        if (j15 != 0) {
        }
        if ((j10 & 72) != 0) {
        }
        if (j15 != 0) {
        }
        if ((96 & j10) != 0) {
        }
        if ((j10 & 104) != 0) {
        }
        if ((j10 & 80) != 0) {
        }
        if (j13 != 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.Y != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.Y = 64L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    hm.g gVar = this.Q;
                    wl.i1 i1Var = this.P;
                    if (i1Var != null) {
                        z10 = true;
                    }
                    if (z10) {
                        i1Var.I1(gVar);
                        return;
                    }
                    return;
                }
                return;
            }
            hm.g gVar2 = this.Q;
            wl.i1 i1Var2 = this.P;
            if (i1Var2 != null) {
                z10 = true;
            }
            if (z10) {
                i1Var2.I1(gVar2);
                return;
            }
            return;
        }
        hm.g item = this.Q;
        wl.i1 i1Var3 = this.P;
        if (i1Var3 != null) {
            z10 = true;
        }
        if (z10) {
            i1Var3.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            hj.a.b(i1Var3.H, "Products", "Click_Helpful", null, 0L, i1Var3.D3, null, null, null, null, null, null, null, null, null, 131004);
            i1Var3.K(item, gm.a.LIKE);
            i1Var3.C3 = new s1.b(13, i1Var3, item);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return false;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.Y |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y |= 1;
        }
        return true;
    }

    @Override // ij.na
    public final void n0(hm.g gVar) {
        this.Q = gVar;
        synchronized (this) {
            this.Y |= 8;
        }
        o(103);
        f0();
    }

    @Override // ij.na
    public final void o0(String str) {
        this.R = str;
        synchronized (this) {
            this.Y |= 16;
        }
        o(198);
        f0();
    }

    @Override // ij.na
    public final void p0(wl.i1 i1Var) {
        this.P = i1Var;
        synchronized (this) {
            this.Y |= 32;
        }
        o(207);
        f0();
    }
}
