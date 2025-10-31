package ij;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.ja.catalogue.view.widget.RecommendationItemWidget;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: DialogCartAddedBindingImpl.java */
/* loaded from: classes2.dex */
public final class yi extends xi implements c.a {
    public static final SparseIntArray Y;
    public final mj.c T;
    public final mj.c U;
    public final mj.c V;
    public final mj.c W;
    public long X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Y = sparseIntArray;
        sparseIntArray.put(R.id.img_bar, 13);
        sparseIntArray.put(R.id.add_to_cart_text, 14);
        sparseIntArray.put(R.id.divider, 15);
        sparseIntArray.put(R.id.root_scrollview, 16);
        sparseIntArray.put(R.id.tv_flower_heading, 17);
        sparseIntArray.put(R.id.rv_flower_details, 18);
        sparseIntArray.put(R.id.check_layout, 19);
        sparseIntArray.put(R.id.check_label, 20);
        sparseIntArray.put(R.id.buttons_layout, 21);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yi(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r9, r10, r17, r18, r19, r20, r21);
        Object[] b02 = h1.v.b0(fVar, view, 22, null, Y);
        PriceView priceView = (PriceView) b02[5];
        TextView textView = (TextView) b02[4];
        View view2 = (View) b02[7];
        ImageView imageView = (ImageView) b02[8];
        Button button = (Button) b02[11];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[6];
        ImageView imageView2 = (ImageView) b02[12];
        TextView textView2 = (TextView) b02[2];
        PriceView priceView2 = (PriceView) b02[3];
        Button button2 = (Button) b02[10];
        RecommendationItemWidget recommendationItemWidget = (RecommendationItemWidget) b02[9];
        RecyclerView recyclerView = (RecyclerView) b02[18];
        TextView textView3 = (TextView) b02[1];
        this.X = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.O.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.T = new mj.c(this, 3);
        this.U = new mj.c(this, 4);
        this.V = new mj.c(this, 1);
        this.W = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c7  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        float f10;
        float f11;
        float f12;
        boolean z10;
        Drawable drawable;
        String str;
        String str2;
        boolean z11;
        h1.p pVar;
        boolean z12;
        boolean z13;
        boolean z14;
        int i10;
        boolean z15;
        String str3;
        h1.p pVar2;
        float f13;
        long j11;
        Integer num;
        h1.p pVar3;
        h1.p pVar4;
        boolean z16;
        boolean z17;
        long j12;
        long j13;
        boolean z18;
        boolean z19;
        boolean z20;
        long j14;
        boolean z21;
        Drawable drawable2;
        h1.p pVar5;
        float f14;
        boolean z22;
        long j15;
        int I;
        long j16;
        h1.n nVar;
        h1.n nVar2;
        int i11;
        long j17;
        h1.n nVar3;
        h1.p pVar6;
        h1.o<String> oVar;
        h1.q qVar;
        int i12;
        synchronized (this) {
            j10 = this.X;
            this.X = 0L;
        }
        xk.j jVar = this.Q;
        String str4 = this.R;
        yj.b bVar = this.P;
        if ((3327 & j10) != 0) {
            if ((j10 & 3073) != 0) {
                if (bVar != null) {
                    qVar = bVar.f37551w;
                } else {
                    qVar = null;
                }
                k0(0, qVar);
                if (qVar != null) {
                    i12 = qVar.f15072b;
                } else {
                    i12 = 0;
                }
                str = this.J.getResources().getString(R.string.text_added_items, Integer.valueOf(i12));
            } else {
                str = null;
            }
            if ((3214 & j10) != 0) {
                if (bVar != null) {
                    oVar = bVar.f37550v;
                    z16 = bVar.B;
                    z17 = bVar.D;
                } else {
                    z16 = false;
                    z17 = false;
                    oVar = null;
                }
                k0(1, oVar);
                if (oVar != null) {
                    str2 = oVar.f15070b;
                    if ((j10 & 3078) != 0) {
                        if (bVar != null) {
                            pVar6 = bVar.f37554z;
                        } else {
                            pVar6 = null;
                        }
                        k0(2, pVar6);
                        if (pVar6 != null) {
                            f11 = pVar6.f15071b;
                            j12 = j10 & 3210;
                            if (j12 != 0) {
                                if (bVar != null) {
                                    z12 = bVar.C;
                                } else {
                                    z12 = false;
                                }
                                if (j12 != 0) {
                                    j10 = z12 ? j10 | 131072 : j10 | 65536;
                                }
                            } else {
                                z12 = false;
                            }
                            if ((j10 & 3088) != 0) {
                                if (bVar != null) {
                                    nVar3 = bVar.f37553y;
                                } else {
                                    nVar3 = null;
                                }
                                k0(4, nVar3);
                                if (nVar3 != null) {
                                    z13 = nVar3.f15069b;
                                    j13 = j10 & 3104;
                                    if (j13 == 0) {
                                        if (bVar != null) {
                                            nVar2 = bVar.E;
                                        } else {
                                            nVar2 = null;
                                        }
                                        k0(5, nVar2);
                                        if (nVar2 != null) {
                                            z18 = nVar2.f15069b;
                                        } else {
                                            z18 = false;
                                        }
                                        if (j13 != 0) {
                                            if (z18) {
                                                j17 = 32768;
                                            } else {
                                                j17 = 16384;
                                            }
                                            j10 |= j17;
                                        }
                                        Context context = this.E.getContext();
                                        if (z18) {
                                            i11 = R.drawable.bg_check_box_selected;
                                        } else {
                                            i11 = R.drawable.bg_check_box_un_selected;
                                        }
                                        drawable = j.a.a(context, i11);
                                    } else {
                                        z18 = false;
                                        drawable = null;
                                    }
                                    if ((j10 & 3136) == 0) {
                                        if (bVar != null) {
                                            nVar = bVar.F;
                                            z19 = z18;
                                        } else {
                                            z19 = z18;
                                            nVar = null;
                                        }
                                        k0(6, nVar);
                                        if (nVar != null) {
                                            z20 = nVar.f15069b;
                                            j14 = j10 & 3200;
                                            if (j14 != 0) {
                                                if (bVar != null) {
                                                    z21 = z20;
                                                    pVar5 = bVar.f37552x;
                                                    drawable2 = drawable;
                                                } else {
                                                    z21 = z20;
                                                    drawable2 = drawable;
                                                    pVar5 = null;
                                                }
                                                k0(7, pVar5);
                                                if (pVar5 != null) {
                                                    f14 = pVar5.f15071b;
                                                } else {
                                                    f14 = 0.0f;
                                                }
                                                f10 = 0.0f;
                                                if (f14 > 0.0f) {
                                                    z22 = true;
                                                } else {
                                                    z22 = false;
                                                }
                                                if (j14 != 0) {
                                                    if (z22) {
                                                        j16 = 8192;
                                                    } else {
                                                        j16 = 4096;
                                                    }
                                                    j10 |= j16;
                                                }
                                                if (z22) {
                                                    j15 = j10;
                                                    I = h1.v.I(this.K, R.color.primary_black);
                                                } else {
                                                    j15 = j10;
                                                    I = h1.v.I(this.K, R.color.secondary_teal);
                                                }
                                                z15 = z17;
                                                j10 = j15;
                                                pVar = pVar5;
                                                f12 = f14;
                                                i10 = I;
                                                z10 = z19;
                                                drawable = drawable2;
                                                z14 = z16;
                                                z11 = z21;
                                            } else {
                                                boolean z23 = z20;
                                                f10 = 0.0f;
                                                z14 = z16;
                                                z15 = z17;
                                                f12 = 0.0f;
                                                z10 = z19;
                                                z11 = z23;
                                                pVar = null;
                                                i10 = 0;
                                            }
                                        }
                                    } else {
                                        z19 = z18;
                                    }
                                    z20 = false;
                                    j14 = j10 & 3200;
                                    if (j14 != 0) {
                                    }
                                }
                            }
                            z13 = false;
                            j13 = j10 & 3104;
                            if (j13 == 0) {
                            }
                            if ((j10 & 3136) == 0) {
                            }
                            z20 = false;
                            j14 = j10 & 3200;
                            if (j14 != 0) {
                            }
                        }
                    }
                    f11 = 0.0f;
                    j12 = j10 & 3210;
                    if (j12 != 0) {
                    }
                    if ((j10 & 3088) != 0) {
                    }
                    z13 = false;
                    j13 = j10 & 3104;
                    if (j13 == 0) {
                    }
                    if ((j10 & 3136) == 0) {
                    }
                    z20 = false;
                    j14 = j10 & 3200;
                    if (j14 != 0) {
                    }
                }
            } else {
                z16 = false;
                z17 = false;
            }
            str2 = null;
            if ((j10 & 3078) != 0) {
            }
            f11 = 0.0f;
            j12 = j10 & 3210;
            if (j12 != 0) {
            }
            if ((j10 & 3088) != 0) {
            }
            z13 = false;
            j13 = j10 & 3104;
            if (j13 == 0) {
            }
            if ((j10 & 3136) == 0) {
            }
            z20 = false;
            j14 = j10 & 3200;
            if (j14 != 0) {
            }
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
            f12 = 0.0f;
            z10 = false;
            drawable = null;
            str = null;
            str2 = null;
            z11 = false;
            pVar = null;
            z12 = false;
            z13 = false;
            z14 = false;
            i10 = 0;
            z15 = false;
        }
        if ((j10 & 131072) != 0) {
            if (bVar != null) {
                pVar2 = pVar;
                pVar4 = bVar.A;
                str3 = str4;
            } else {
                pVar2 = pVar;
                str3 = str4;
                pVar4 = null;
            }
            k0(3, pVar4);
            if (pVar4 != null) {
                f13 = pVar4.f15071b;
                if ((j10 & 65536) != 0) {
                    if (bVar != null) {
                        pVar3 = bVar.f37552x;
                    } else {
                        pVar3 = pVar2;
                    }
                    k0(7, pVar3);
                    if (pVar3 != null) {
                        f12 = pVar3.f15071b;
                    }
                }
                j11 = j10 & 3210;
                if (j11 != 0) {
                    if (z12) {
                        f10 = f13;
                    } else {
                        f10 = f12;
                    }
                }
                if ((j10 & 3078) != 0) {
                    PriceView.g(this.C, Float.valueOf(f11), str2, true, Boolean.valueOf(z14), null, null, false, z15);
                }
                if ((2048 & j10) != 0) {
                    PriceView priceView = this.C;
                    PriceView.e(priceView, Integer.valueOf(h1.v.I(priceView, R.color.primary_black)), null, null);
                    this.E.setOnClickListener(this.V);
                    this.G.setOnClickListener(this.T);
                    this.I.setOnClickListener(this.U);
                    this.L.setOnClickListener(this.W);
                }
                if ((j10 & 3088) == 0) {
                    num = null;
                    lj.b.w(this.C, z13, null, null);
                    lj.b.w(this.D, z13, null, null);
                } else {
                    num = null;
                }
                if ((3104 & j10) != 0) {
                    this.E.setBackground(drawable);
                    lj.b.w(this.F, z10, num, num);
                }
                if ((3136 & j10) != 0) {
                    lj.b.w(this.H, z11, num, num);
                    lj.b.w(this.I, z11, num, num);
                }
                if ((j10 & 3073) != 0) {
                    i1.i.c(this.J, str);
                }
                if (j11 != 0) {
                    PriceView.g(this.K, Float.valueOf(f10), str2, false, Boolean.valueOf(z14), null, null, false, z15);
                }
                if ((3200 & j10) != 0) {
                    PriceView.e(this.K, Integer.valueOf(i10), null, null);
                }
                if ((2304 & j10) != 0) {
                    this.M.setItemRecommendationViewModel(jVar);
                }
                if ((j10 & 2560) == 0) {
                    i1.i.c(this.O, str3);
                    return;
                }
                return;
            }
        } else {
            str3 = str4;
            pVar2 = pVar;
        }
        f13 = f10;
        if ((j10 & 65536) != 0) {
        }
        j11 = j10 & 3210;
        if (j11 != 0) {
        }
        if ((j10 & 3078) != 0) {
        }
        if ((2048 & j10) != 0) {
        }
        if ((j10 & 3088) == 0) {
        }
        if ((3104 & j10) != 0) {
        }
        if ((3136 & j10) != 0) {
        }
        if ((j10 & 3073) != 0) {
        }
        if (j11 != 0) {
        }
        if ((3200 & j10) != 0) {
        }
        if ((2304 & j10) != 0) {
        }
        if ((j10 & 2560) == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.X != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.X = 2048L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        yj.b bVar = this.P;
                        if (bVar != null) {
                            z10 = true;
                        }
                        if (z10) {
                            if (bVar.E.f15069b) {
                                bVar.f37545p.V();
                            }
                            bVar.f37548s.c(an.o1.f1589a);
                            return;
                        }
                        return;
                    }
                    return;
                }
                yj.b bVar2 = this.P;
                if (bVar2 != null) {
                    z10 = true;
                }
                if (z10) {
                    if (bVar2.E.f15069b) {
                        bVar2.f37545p.V();
                    }
                    bVar2.f37548s.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            yj.b bVar3 = this.P;
            if (bVar3 != null) {
                z10 = true;
            }
            if (z10) {
                if (bVar3.E.f15069b) {
                    bVar3.f37545p.V();
                }
                bVar3.f37549t.c(an.o1.f1589a);
                return;
            }
            return;
        }
        yj.b bVar4 = this.P;
        if (bVar4 != null) {
            z10 = true;
        }
        if (z10) {
            bVar4.E.s(!r3.f15069b);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        switch (i10) {
            case 0:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.X |= 1;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.X |= 2;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.X |= 4;
                }
                return true;
            case 3:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.X |= 8;
                }
                return true;
            case 4:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.X |= 16;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.X |= 32;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.X |= 64;
                }
                return true;
            case 7:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.X |= 128;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // ij.xi
    public final void n0(xk.j jVar) {
        this.Q = jVar;
        synchronized (this) {
            this.X |= 256;
        }
        o(154);
        f0();
    }

    @Override // ij.xi
    public final void o0(String str) {
        this.R = str;
        synchronized (this) {
            this.X |= 512;
        }
        o(190);
        f0();
    }

    @Override // ij.xi
    public final void p0(yj.b bVar) {
        this.P = bVar;
        synchronized (this) {
            this.X |= 1024;
        }
        o(207);
        f0();
    }
}
