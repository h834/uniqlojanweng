package ij;

import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.uniqlo.ja.catalogue.view.widget.FavoriteButton;
import com.uniqlo.ja.catalogue.view.widget.InfinitePagerTabLayout;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: ViewProductTopImagesBindingImpl.java */
/* loaded from: classes2.dex */
public final class nw extends mw implements c.a {
    public static final SparseIntArray V;
    public final mj.c R;
    public final mj.c S;
    public final mj.c T;
    public long U;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        V = sparseIntArray;
        sparseIntArray.put(R.id.guidelineLeft, 13);
        sparseIntArray.put(R.id.guidelineRight, 14);
        sparseIntArray.put(R.id.page_tab, 15);
        sparseIntArray.put(R.id.share_button, 16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nw(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r9, r10, r17, r18, (ConstraintLayout) r16[9], (TextView) r16[10], (TextView) r16[12]);
        Object[] b02 = h1.v.b0(fVar, view, 17, null, V);
        TextView textView = (TextView) b02[11];
        FavoriteButton favoriteButton = (FavoriteButton) b02[8];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[7];
        ViewPager viewPager = (ViewPager) b02[2];
        ImageView imageView = (ImageView) b02[1];
        TextView textView2 = (TextView) b02[5];
        InfinitePagerTabLayout infinitePagerTabLayout = (InfinitePagerTabLayout) b02[15];
        TextView textView3 = (TextView) b02[4];
        TextView textView4 = (TextView) b02[3];
        TextView textView5 = (TextView) b02[6];
        this.U = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.H.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.N.setTag(null);
        this.O.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.R = new mj.c(this, 1);
        this.S = new mj.c(this, 2);
        this.T = new mj.c(this, 3);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c2  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        float f10;
        float f11;
        float f12;
        String str;
        h1.l items;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        String str2;
        String str3;
        boolean z14;
        String str4;
        String str5;
        String str6;
        long j11;
        long j12;
        fo.v1 v1Var;
        fo.v1 v1Var2;
        h1.o<String> oVar;
        h1.o<String> oVar2;
        boolean z15;
        float f13;
        float f14;
        String str7;
        h1.l lVar;
        String str8;
        boolean z16;
        String str9;
        boolean z17;
        long j13;
        String str10;
        h1.o<String> oVar3;
        h1.n nVar;
        h1.n nVar2;
        h1.o<cm.a> oVar4;
        cm.a aVar;
        h1.n nVar3;
        h1.n nVar4;
        h1.o<String> oVar5;
        h1.n nVar5;
        boolean z18;
        float dimension;
        Resources resources;
        int i11;
        long j14;
        long j15;
        h1.n nVar6;
        h1.n nVar7;
        boolean z19;
        boolean z20;
        synchronized (this) {
            j10 = this.U;
            this.U = 0L;
        }
        String str11 = this.Q;
        wl.i1 i1Var = this.P;
        float f15 = 0.0f;
        if ((106495 & j10) != 0) {
            if ((j10 & 98337) != 0) {
                if (i1Var != null) {
                    nVar6 = i1Var.G3;
                    nVar7 = i1Var.f34534c2;
                } else {
                    nVar6 = null;
                    nVar7 = null;
                }
                k0(0, nVar6);
                k0(5, nVar7);
                if (nVar6 != null) {
                    z19 = nVar6.f15069b;
                } else {
                    z19 = false;
                }
                if (nVar7 != null) {
                    z20 = nVar7.f15069b;
                } else {
                    z20 = false;
                }
                z15 = z19 & z20;
            } else {
                z15 = false;
            }
            long j16 = j10 & 98308;
            if (j16 != 0) {
                if (i1Var != null) {
                    nVar5 = i1Var.f34529b2;
                } else {
                    nVar5 = null;
                }
                k0(2, nVar5);
                if (nVar5 != null) {
                    z18 = nVar5.f15069b;
                } else {
                    z18 = false;
                }
                if (j16 != 0) {
                    if (z18) {
                        j14 = j10 | 1048576 | 4194304;
                        j15 = 16777216;
                    } else {
                        j14 = j10 | 524288 | 2097152;
                        j15 = 8388608;
                    }
                    j10 = j14 | j15;
                }
                Resources resources2 = this.J.getResources();
                if (z18) {
                    dimension = resources2.getDimension(R.dimen.xxs_spacing);
                } else {
                    dimension = resources2.getDimension(R.dimen.xxl_spacing);
                }
                if (z18) {
                    f14 = this.K.getResources().getDimension(R.dimen.xxs_spacing);
                } else {
                    f14 = this.K.getResources().getDimension(R.dimen.xxl_spacing);
                }
                if (z18) {
                    resources = this.J.getResources();
                    i11 = R.dimen.s_spacing;
                } else {
                    resources = this.J.getResources();
                    i11 = R.dimen.xm_spacing;
                }
                f13 = resources.getDimension(i11);
                f15 = dimension;
            } else {
                f13 = 0.0f;
                f14 = 0.0f;
            }
            if ((j10 & 98312) != 0) {
                if (i1Var != null) {
                    oVar5 = i1Var.K1;
                } else {
                    oVar5 = null;
                }
                k0(3, oVar5);
                if (oVar5 != null) {
                    str7 = oVar5.f15070b;
                    if ((j10 & 98320) == 0) {
                        if (i1Var != null) {
                            lVar = i1Var.f34571k2;
                            i10 = i1Var.f34549f3;
                        } else {
                            lVar = null;
                            i10 = 0;
                        }
                        l0(4, lVar);
                    } else {
                        lVar = null;
                        i10 = 0;
                    }
                    if ((j10 & 98368) != 0) {
                        if (i1Var != null) {
                            nVar4 = i1Var.W1;
                        } else {
                            nVar4 = null;
                        }
                        k0(6, nVar4);
                        if (nVar4 != null) {
                            z12 = nVar4.f15069b;
                            if ((j10 & 98946) != 0) {
                                if (i1Var != null) {
                                    nVar3 = i1Var.f34530b3;
                                } else {
                                    nVar3 = null;
                                }
                                k0(7, nVar3);
                                if (nVar3 != null) {
                                    z13 = nVar3.f15069b;
                                } else {
                                    z13 = false;
                                }
                                if ((j10 & 98944) != 0) {
                                    if (z13) {
                                        j10 |= 262144;
                                    } else {
                                        j10 |= 131072;
                                    }
                                }
                                if ((j10 & 98434) != 0) {
                                    if (z13) {
                                        j10 |= 67108864;
                                    } else {
                                        j10 |= 33554432;
                                    }
                                }
                            } else {
                                z13 = false;
                            }
                            if ((j10 & 98560) != 0) {
                                if (i1Var != null) {
                                    oVar4 = i1Var.B1;
                                } else {
                                    oVar4 = null;
                                }
                                k0(8, oVar4);
                                if (oVar4 != null) {
                                    aVar = oVar4.f15070b;
                                } else {
                                    aVar = null;
                                }
                                if (aVar != null) {
                                    str8 = aVar.f7541b;
                                    if ((j10 & 99328) != 0) {
                                        if (i1Var != null) {
                                            nVar2 = i1Var.f34590o2;
                                        } else {
                                            nVar2 = null;
                                        }
                                        k0(10, nVar2);
                                        if (nVar2 != null) {
                                            z16 = nVar2.f15069b;
                                            if ((j10 & 100352) != 0) {
                                                if (i1Var != null) {
                                                    nVar = i1Var.X1;
                                                    str9 = str8;
                                                } else {
                                                    str9 = str8;
                                                    nVar = null;
                                                }
                                                k0(11, nVar);
                                                if (nVar != null) {
                                                    z17 = nVar.f15069b;
                                                    if ((j10 & 102400) == 0) {
                                                        if (i1Var != null) {
                                                            oVar3 = i1Var.J1;
                                                            j13 = j10;
                                                        } else {
                                                            j13 = j10;
                                                            oVar3 = null;
                                                        }
                                                        k0(12, oVar3);
                                                        if (oVar3 != null) {
                                                            str10 = oVar3.f15070b;
                                                            str2 = str9;
                                                            z14 = z17;
                                                            str = str7;
                                                            z11 = z15;
                                                            z10 = z16;
                                                            items = lVar;
                                                            f12 = f14;
                                                            f11 = f13;
                                                            f10 = f15;
                                                            str3 = str10;
                                                            j10 = j13;
                                                        }
                                                    } else {
                                                        j13 = j10;
                                                    }
                                                    str10 = null;
                                                    str2 = str9;
                                                    z14 = z17;
                                                    str = str7;
                                                    z11 = z15;
                                                    z10 = z16;
                                                    items = lVar;
                                                    f12 = f14;
                                                    f11 = f13;
                                                    f10 = f15;
                                                    str3 = str10;
                                                    j10 = j13;
                                                }
                                            } else {
                                                str9 = str8;
                                            }
                                            z17 = false;
                                            if ((j10 & 102400) == 0) {
                                            }
                                            str10 = null;
                                            str2 = str9;
                                            z14 = z17;
                                            str = str7;
                                            z11 = z15;
                                            z10 = z16;
                                            items = lVar;
                                            f12 = f14;
                                            f11 = f13;
                                            f10 = f15;
                                            str3 = str10;
                                            j10 = j13;
                                        }
                                    }
                                    z16 = false;
                                    if ((j10 & 100352) != 0) {
                                    }
                                    z17 = false;
                                    if ((j10 & 102400) == 0) {
                                    }
                                    str10 = null;
                                    str2 = str9;
                                    z14 = z17;
                                    str = str7;
                                    z11 = z15;
                                    z10 = z16;
                                    items = lVar;
                                    f12 = f14;
                                    f11 = f13;
                                    f10 = f15;
                                    str3 = str10;
                                    j10 = j13;
                                }
                            }
                            str8 = null;
                            if ((j10 & 99328) != 0) {
                            }
                            z16 = false;
                            if ((j10 & 100352) != 0) {
                            }
                            z17 = false;
                            if ((j10 & 102400) == 0) {
                            }
                            str10 = null;
                            str2 = str9;
                            z14 = z17;
                            str = str7;
                            z11 = z15;
                            z10 = z16;
                            items = lVar;
                            f12 = f14;
                            f11 = f13;
                            f10 = f15;
                            str3 = str10;
                            j10 = j13;
                        }
                    }
                    z12 = false;
                    if ((j10 & 98946) != 0) {
                    }
                    if ((j10 & 98560) != 0) {
                    }
                    str8 = null;
                    if ((j10 & 99328) != 0) {
                    }
                    z16 = false;
                    if ((j10 & 100352) != 0) {
                    }
                    z17 = false;
                    if ((j10 & 102400) == 0) {
                    }
                    str10 = null;
                    str2 = str9;
                    z14 = z17;
                    str = str7;
                    z11 = z15;
                    z10 = z16;
                    items = lVar;
                    f12 = f14;
                    f11 = f13;
                    f10 = f15;
                    str3 = str10;
                    j10 = j13;
                }
            }
            str7 = null;
            if ((j10 & 98320) == 0) {
            }
            if ((j10 & 98368) != 0) {
            }
            z12 = false;
            if ((j10 & 98946) != 0) {
            }
            if ((j10 & 98560) != 0) {
            }
            str8 = null;
            if ((j10 & 99328) != 0) {
            }
            z16 = false;
            if ((j10 & 100352) != 0) {
            }
            z17 = false;
            if ((j10 & 102400) == 0) {
            }
            str10 = null;
            str2 = str9;
            z14 = z17;
            str = str7;
            z11 = z15;
            z10 = z16;
            items = lVar;
            f12 = f14;
            f11 = f13;
            f10 = f15;
            str3 = str10;
            j10 = j13;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
            f12 = 0.0f;
            str = null;
            items = null;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
            i10 = 0;
            str2 = null;
            str3 = null;
            z14 = false;
        }
        boolean z21 = z11;
        if ((j10 & 33554432) != 0) {
            if (i1Var != null) {
                oVar2 = i1Var.f34555h1;
                str4 = str2;
            } else {
                str4 = str2;
                oVar2 = null;
            }
            k0(1, oVar2);
            if (oVar2 != null) {
                str5 = oVar2.f15070b;
                if ((j10 & 131072) != 0) {
                    if (i1Var != null) {
                        oVar = i1Var.f34560i1;
                    } else {
                        oVar = null;
                    }
                    k0(9, oVar);
                    if (oVar != null) {
                        str6 = oVar.f15070b;
                        j11 = j10 & 98944;
                        if (j11 != 0) {
                            if (z13) {
                                str6 = "";
                            }
                        } else {
                            str6 = null;
                        }
                        j12 = j10 & 98434;
                        if (j12 != 0) {
                            if (z13) {
                                str5 = "";
                            }
                        } else {
                            str5 = null;
                        }
                        if ((j10 & 98312) != 0) {
                            i1.i.c(this.C, str);
                        }
                        if ((j10 & 99328) != 0) {
                            this.D.setFavorite(z10);
                        }
                        if ((j10 & 65536) != 0) {
                            lj.b.a(this.R, this.E);
                            lj.b.a(this.S, this.M);
                            this.O.setOnClickListener(this.T);
                        }
                        if ((j10 & 73728) != 0) {
                            lj.b.k(this.F, str11);
                            lj.b.j(this.G, str11);
                        }
                        if ((j10 & 98320) != 0) {
                            ViewPager pager = this.F;
                            InfinitePagerTabLayout indicator = this.I;
                            int i12 = fo.t0.f14230b1;
                            Intrinsics.checkNotNullParameter(pager, "pager");
                            Intrinsics.checkNotNullParameter(items, "items");
                            Intrinsics.checkNotNullParameter(indicator, "indicator");
                            if (items.size() > 1) {
                                ArrayList D = zr.z.D(zr.o.b(zr.z.t(items)), zr.z.D(items, zr.o.b(zr.z.A(items))));
                                c5.a adapter = pager.getAdapter();
                                if (adapter instanceof fo.v1) {
                                    v1Var2 = (fo.v1) adapter;
                                } else {
                                    v1Var2 = null;
                                }
                                if (v1Var2 != null) {
                                    v1Var2.p(D);
                                }
                                indicator.setViewPager(pager);
                                if (i10 == 0) {
                                    pager.v(1, false);
                                } else {
                                    pager.v(i10, false);
                                }
                            } else {
                                c5.a adapter2 = pager.getAdapter();
                                if (adapter2 instanceof fo.v1) {
                                    v1Var = (fo.v1) adapter2;
                                } else {
                                    v1Var = null;
                                }
                                if (v1Var != null) {
                                    v1Var.p(items);
                                }
                            }
                        }
                        if (j12 != 0) {
                            i1.i.c(this.H, str5);
                        }
                        if ((j10 & 98368) != 0) {
                            lj.b.w(this.H, z12, null, null);
                        }
                        if ((j10 & 98308) != 0) {
                            lj.b.n(this.J, f10);
                            lj.b.o(this.J, f11);
                            lj.b.n(this.K, f12);
                        }
                        if ((98560 & j10) != 0) {
                            i1.i.c(this.J, str4);
                        }
                        if ((j10 & 98337) != 0) {
                            lj.b.w(this.J, z21, null, null);
                            lj.b.w(this.K, z21, null, null);
                        }
                        if (j11 != 0) {
                            i1.i.c(this.L, str6);
                        }
                        if ((100352 & j10) != 0) {
                            lj.b.w(this.L, z14, null, null);
                        }
                        if ((j10 & 102400) != 0) {
                            i1.i.c(this.N, str3);
                            return;
                        }
                        return;
                    }
                }
                str6 = null;
                j11 = j10 & 98944;
                if (j11 != 0) {
                }
                j12 = j10 & 98434;
                if (j12 != 0) {
                }
                if ((j10 & 98312) != 0) {
                }
                if ((j10 & 99328) != 0) {
                }
                if ((j10 & 65536) != 0) {
                }
                if ((j10 & 73728) != 0) {
                }
                if ((j10 & 98320) != 0) {
                }
                if (j12 != 0) {
                }
                if ((j10 & 98368) != 0) {
                }
                if ((j10 & 98308) != 0) {
                }
                if ((98560 & j10) != 0) {
                }
                if ((j10 & 98337) != 0) {
                }
                if (j11 != 0) {
                }
                if ((100352 & j10) != 0) {
                }
                if ((j10 & 102400) != 0) {
                }
            }
        } else {
            str4 = str2;
        }
        str5 = null;
        if ((j10 & 131072) != 0) {
        }
        str6 = null;
        j11 = j10 & 98944;
        if (j11 != 0) {
        }
        j12 = j10 & 98434;
        if (j12 != 0) {
        }
        if ((j10 & 98312) != 0) {
        }
        if ((j10 & 99328) != 0) {
        }
        if ((j10 & 65536) != 0) {
        }
        if ((j10 & 73728) != 0) {
        }
        if ((j10 & 98320) != 0) {
        }
        if (j12 != 0) {
        }
        if ((j10 & 98368) != 0) {
        }
        if ((j10 & 98308) != 0) {
        }
        if ((98560 & j10) != 0) {
        }
        if ((j10 & 98337) != 0) {
        }
        if (j11 != 0) {
        }
        if ((100352 & j10) != 0) {
        }
        if ((j10 & 102400) != 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.U != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.U = 65536L;
        }
        f0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mj.c.a
    public final void a(View view, int i10) {
        Object[] objArr;
        String str;
        Object[] objArr2;
        FavoriteButton favoriteButton = null;
        String str2 = null;
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    wl.i1 i1Var = this.P;
                    if (i1Var != null) {
                        z10 = true;
                    }
                    if (z10) {
                        i1Var.getClass();
                        return;
                    }
                    return;
                }
                return;
            }
            wl.i1 i1Var2 = this.P;
            if (i1Var2 != null) {
                objArr = true;
            } else {
                objArr = false;
            }
            if (objArr != false) {
                an.f2 f2Var = i1Var2.M;
                String d5 = f2Var.f1489a.d();
                w7.b bVar = f2Var.f1490b;
                String baseUrl = d5 + "/" + bVar.B0() + "/" + bVar.getLocale();
                xl.y yVar = i1Var2.f34605r3;
                if (yVar != null) {
                    str = yVar.h;
                } else {
                    str = null;
                }
                String productId = i1Var2.f34557h3;
                if (productId != null) {
                    String str3 = i1Var2.f34572k3;
                    String str4 = i1Var2.f34580m1;
                    String str5 = i1Var2.f34584n1;
                    String str6 = i1Var2.f34589o1;
                    Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                    Intrinsics.checkNotNullParameter(productId, "productId");
                    if (productId.length() == 0) {
                        objArr2 = true;
                    } else {
                        objArr2 = false;
                    }
                    if (objArr2 == false) {
                        Uri.Builder appendPath = Uri.parse(baseUrl).buildUpon().appendPath("products").appendPath(productId);
                        if (str3 != null) {
                            appendPath.appendPath(str3);
                        }
                        if (str4 != null) {
                            appendPath.appendQueryParameter("colorCode", str4);
                        }
                        if (str5 != null) {
                            appendPath.appendQueryParameter("sizeCode", str5);
                        }
                        if (str6 != null) {
                            appendPath.appendQueryParameter("pldCode", str6);
                        }
                        appendPath.appendQueryParameter("utm_medium", "social");
                        appendPath.appendQueryParameter("utm_source", "appshare");
                        if (lj.o0.f(str)) {
                            baseUrl = str + "\n" + appendPath.build();
                        } else {
                            baseUrl = String.valueOf(appendPath.build());
                        }
                    }
                    i1Var2.f34564j0.c(baseUrl);
                    xl.y yVar2 = i1Var2.f34605r3;
                    if (yVar2 != null) {
                        str2 = yVar2.f36174b;
                    }
                    String str7 = i1Var2.D3;
                    hj.j jVar = i1Var2.I;
                    jVar.getClass();
                    Bundle a10 = r0.d.a(new Pair("ua_event_category", "product_detail"), new Pair("ua_event_action", "click_share"));
                    if (str2 != null) {
                        a10.putString("ua_event_label", str2);
                    }
                    if (str7 != null) {
                        a10.putString("item_id", str7);
                    }
                    jVar.d(a10, "share");
                    return;
                }
                Intrinsics.k("productId");
                throw null;
            }
            return;
        }
        wl.i1 i1Var3 = this.P;
        if (i1Var3 != null) {
            z10 = true;
        }
        if (z10) {
            i1Var3.getClass();
            FavoriteButton view2 = this.D;
            Intrinsics.checkNotNullParameter(view2, "view");
            if (!i1Var3.f34590o2.f15069b) {
                if (view2 instanceof FavoriteButton) {
                    favoriteButton = view2;
                }
                if (favoriteButton != null) {
                    favoriteButton.i(new wl.y1(i1Var3));
                    return;
                }
                return;
            }
            i1Var3.G0.c(an.o1.f1589a);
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
                    this.U |= 1;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 2;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 4;
                }
                return true;
            case 3:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 8;
                }
                return true;
            case 4:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 16;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 32;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 64;
                }
                return true;
            case 7:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 128;
                }
                return true;
            case 8:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 256;
                }
                return true;
            case 9:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 512;
                }
                return true;
            case 10:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 1024;
                }
                return true;
            case 11:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 2048;
                }
                return true;
            case 12:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 4096;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // ij.mw
    public final void n0(String str) {
        this.Q = str;
        synchronized (this) {
            this.U |= 8192;
        }
        o(67);
        f0();
    }

    @Override // ij.mw
    public final void o0(wl.i1 i1Var) {
        this.P = i1Var;
        synchronized (this) {
            this.U |= 32768;
        }
        o(207);
        f0();
    }
}
