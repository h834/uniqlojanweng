package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.ChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: RecommendationItemWidgetBindingImpl.java */
/* loaded from: classes2.dex */
public final class qt extends pt implements c.a {
    public static final SparseIntArray S;

    @NonNull
    public final ConstraintLayout O;
    public final mj.c P;
    public final mj.c Q;
    public long R;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(R.id.product_content_container, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qt(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, (ImageView) r15[1], (TextView) r15[6], (TextView) r15[5]);
        Object[] b02 = h1.v.b0(fVar, view, 11, null, S);
        ChipImagesView chipImagesView = (ChipImagesView) b02[2];
        FavoriteCheckBox favoriteCheckBox = (FavoriteCheckBox) b02[3];
        FlagView flagView = (FlagView) b02[9];
        FlagView flagView2 = (FlagView) b02[7];
        TextView textView = (TextView) b02[4];
        PriceView priceView = (PriceView) b02[8];
        this.R = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.O = constraintLayout;
        constraintLayout.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.P = new mj.c(this, 1);
        this.Q = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0173  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        List<xl.g0> list;
        long j11;
        Float f10;
        String str2;
        String str3;
        List<String> list2;
        String str4;
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        Float f11;
        String str5;
        Boolean bool;
        String str6;
        boolean z14;
        String str7;
        long j12;
        boolean z15;
        String str8;
        Float f12;
        String str9;
        Float f13;
        boolean z16;
        String str10;
        long j13;
        Boolean bool2;
        List<String> list3;
        String str11;
        String str12;
        int i11;
        boolean z17;
        long j14;
        boolean z18;
        Boolean bool3;
        boolean z19;
        long j15;
        synchronized (this) {
            j10 = this.R;
            this.R = 0L;
        }
        xl.p pVar = this.M;
        String str13 = this.N;
        xk.j jVar = this.L;
        if ((21 & j10) != 0) {
            if (pVar != null) {
                f12 = pVar.f36029m;
                str9 = pVar.f36020c;
                str8 = pVar.f36030n;
                f13 = pVar.f36021d;
            } else {
                str8 = null;
                f12 = null;
                str9 = null;
                f13 = null;
            }
            if (jVar != null) {
                z16 = jVar.f35801y;
            } else {
                z16 = false;
            }
            long j16 = j10 & 17;
            if (j16 != 0) {
                if (pVar != null) {
                    Boolean bool4 = pVar.f36024g;
                    str10 = pVar.f36019b;
                    List<xl.g0> list4 = pVar.f36023f;
                    String str14 = pVar.f36036t;
                    bool2 = bool4;
                    list3 = pVar.f36025i;
                    Boolean bool5 = pVar.h;
                    str12 = pVar.f36018a;
                    str = pVar.f36035s;
                    bool3 = bool5;
                    str11 = str14;
                    list = list4;
                } else {
                    bool3 = null;
                    str = null;
                    str10 = null;
                    list = null;
                    bool2 = null;
                    list3 = null;
                    str11 = null;
                    str12 = null;
                }
                if (str11 != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z17 = h1.v.i0(bool3);
                if (j16 != 0) {
                    if (z12) {
                        j10 |= 1024;
                    } else {
                        j10 |= 512;
                    }
                }
                if (str != null) {
                    z19 = str.isEmpty();
                } else {
                    z19 = false;
                }
                if ((j10 & 17) != 0) {
                    if (z19) {
                        j15 = 64;
                    } else {
                        j15 = 32;
                    }
                    j10 |= j15;
                }
                if (z19) {
                    i11 = 4;
                } else {
                    i11 = 0;
                }
                j13 = 20;
            } else {
                str = null;
                str10 = null;
                list = null;
                j13 = 20;
                bool2 = null;
                list3 = null;
                str11 = null;
                str12 = null;
                i11 = 0;
                z17 = false;
                z12 = false;
            }
            if ((j10 & j13) != 0 && jVar != null) {
                j14 = j10;
                if (jVar.u.x() == an.l.V2) {
                    z18 = true;
                    i10 = i11;
                    z13 = z16;
                    str3 = str10;
                    list2 = list3;
                    str4 = str11;
                    f11 = f13;
                    str5 = str9;
                    bool = bool2;
                    str6 = str12;
                    Float f14 = f12;
                    z10 = z17;
                    j11 = 512;
                    j10 = j14;
                    f10 = f14;
                    boolean z20 = z18;
                    str2 = str8;
                    z11 = z20;
                }
            } else {
                j14 = j10;
            }
            z18 = false;
            i10 = i11;
            z13 = z16;
            str3 = str10;
            list2 = list3;
            str4 = str11;
            f11 = f13;
            str5 = str9;
            bool = bool2;
            str6 = str12;
            Float f142 = f12;
            z10 = z17;
            j11 = 512;
            j10 = j14;
            f10 = f142;
            boolean z202 = z18;
            str2 = str8;
            z11 = z202;
        } else {
            str = null;
            list = null;
            j11 = 512;
            f10 = null;
            str2 = null;
            str3 = null;
            list2 = null;
            str4 = null;
            i10 = 0;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
            f11 = null;
            str5 = null;
            bool = null;
            str6 = null;
        }
        if ((j11 & j10) != 0 && pVar != null) {
            str = pVar.f36035s;
        }
        long j17 = j10 & 1024;
        if (j17 != 0) {
            if (str4 != null) {
                z15 = str4.isEmpty();
            } else {
                z15 = false;
            }
            z14 = !z15;
            if (j17 != 0) {
                if (z14) {
                    j10 |= 256;
                } else {
                    j10 |= 128;
                }
            }
        } else {
            z14 = false;
        }
        if ((j10 & 384) != 0) {
            if (pVar != null) {
                str = pVar.f36035s;
            }
            if ((j10 & 256) != 0) {
                str7 = a0.a.k(", ", str);
                if ((j10 & 1024) == 0) {
                    if (!z14) {
                        str7 = str;
                    }
                } else {
                    str7 = null;
                }
                j12 = 17 & j10;
                if (j12 == 0) {
                    if (z12) {
                        str = str7;
                    }
                } else {
                    str = null;
                }
                if (j12 != 0) {
                    ChipImagesView chipImagesView = this.C;
                    Boolean bool6 = Boolean.TRUE;
                    ChipImagesView.a(chipImagesView, list2, bool6, 4);
                    i1.e.a(this.D, z10);
                    FlagView.b(this.E, list, bool6);
                    FlagView.b(this.F, list, Boolean.FALSE);
                    i1.i.c(this.G, str4);
                    PriceView.e(this.H, null, list, bool);
                    lj.b.l(this.I, str3, true, lj.m0.THUMBNAIL_SMALL, false, false, null);
                    i1.i.c(this.J, str6);
                    this.K.setVisibility(i10);
                    i1.i.c(this.K, str);
                }
                if ((16 & j10) != 0) {
                    this.D.setOnClickListener(this.Q);
                    this.O.setOnClickListener(this.P);
                }
                if ((20 & j10) != 0) {
                    FavoriteCheckBox.c(this.D, z11);
                }
                if ((21 & j10) != 0) {
                    PriceView.g(this.H, f11, str5, false, Boolean.FALSE, f10, str2, false, z13);
                }
                if ((j10 & 18) == 0) {
                    lj.b.j(this.I, str13);
                    return;
                }
                return;
            }
        }
        str7 = null;
        if ((j10 & 1024) == 0) {
        }
        j12 = 17 & j10;
        if (j12 == 0) {
        }
        if (j12 != 0) {
        }
        if ((16 & j10) != 0) {
        }
        if ((20 & j10) != 0) {
        }
        if ((21 & j10) != 0) {
        }
        if ((j10 & 18) == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.R != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.R = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        double d5;
        String str7;
        String str8;
        String str9;
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                xk.j jVar = this.L;
                xl.p item = this.M;
                if (jVar != null) {
                    z10 = true;
                }
                if (z10) {
                    jVar.getClass();
                    Intrinsics.checkNotNullParameter(item, "item");
                    boolean a10 = Intrinsics.a(item.h, Boolean.TRUE);
                    String str10 = item.f36027k;
                    String str11 = item.f36026j;
                    if (!a10) {
                        mk.c cVar = jVar.f35795r;
                        String str12 = item.f36022e;
                        if (str12 == null) {
                            str3 = "";
                        } else {
                            str3 = str12;
                        }
                        String str13 = item.f36018a;
                        if (str13 == null) {
                            str4 = "";
                        } else {
                            str4 = str13;
                        }
                        if (str11 == null) {
                            str5 = "";
                        } else {
                            str5 = str11;
                        }
                        if (str10 == null) {
                            str6 = "";
                        } else {
                            str6 = str10;
                        }
                        cVar.u1(str3, str4, str5, str6, null, null, item.f36028l, true);
                        if (item.f36028l != null) {
                            Float f10 = item.f36021d;
                            if (f10 != null) {
                                d5 = f10.floatValue();
                            } else {
                                d5 = 0.0d;
                            }
                            hj.j jVar2 = jVar.f35796s;
                            String str14 = item.f36028l;
                            if (str13 == null) {
                                str7 = "";
                            } else {
                                str7 = str13;
                            }
                            Double valueOf = Double.valueOf(d5);
                            Double valueOf2 = Double.valueOf(d5);
                            yk.b bVar = jVar.A;
                            if (bVar != null) {
                                String gaCategory = bVar.getGaCategory();
                                if (str12 == null) {
                                    str8 = "";
                                } else {
                                    str8 = str12;
                                }
                                if (str11 == null) {
                                    str9 = "";
                                } else {
                                    str9 = str11;
                                }
                                jVar2.n(str14, str7, valueOf, valueOf2, null, gaCategory, str8, str9);
                                return;
                            }
                            Intrinsics.k("recommendationPageType");
                            throw null;
                        }
                        return;
                    }
                    if (str11 == null) {
                        str = "";
                    } else {
                        str = str11;
                    }
                    if (str10 == null) {
                        str2 = "";
                    } else {
                        str2 = str10;
                    }
                    jVar.f35795r.E2(new gk.k(str, str2, null, null, item.f36028l));
                    return;
                }
                return;
            }
            return;
        }
        xk.j jVar3 = this.L;
        xl.p item2 = this.M;
        if (jVar3 != null) {
            z10 = true;
        }
        if (z10) {
            jVar3.getClass();
            Intrinsics.checkNotNullParameter(item2, "item");
            hj.a aVar = jVar3.f35797t;
            yk.b bVar2 = jVar3.A;
            if (bVar2 != null) {
                String gaCategory2 = bVar2.getGaCategory();
                yk.b bVar3 = jVar3.A;
                if (bVar3 != null) {
                    hj.a.b(aVar, gaCategory2, bVar3.getGaAction(), item2.f36026j, 0L, item2.f36028l, null, null, null, null, null, null, null, null, null, 131000);
                    hj.j jVar4 = jVar3.f35796s;
                    yk.b bVar4 = jVar3.A;
                    if (bVar4 != null) {
                        String gaCategory3 = bVar4.getGaCategory();
                        yk.b bVar5 = jVar3.A;
                        if (bVar5 != null) {
                            hj.j.t(jVar4, gaCategory3, bVar5.getGaAction(), item2.f36026j, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                            jVar3.f35800x.c(item2);
                            return;
                        } else {
                            Intrinsics.k("recommendationPageType");
                            throw null;
                        }
                    }
                    Intrinsics.k("recommendationPageType");
                    throw null;
                }
                Intrinsics.k("recommendationPageType");
                throw null;
            }
            Intrinsics.k("recommendationPageType");
            throw null;
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.pt
    public final void n0(String str) {
        this.N = str;
        synchronized (this) {
            this.R |= 2;
        }
        o(67);
        f0();
    }

    @Override // ij.pt
    public final void p0(xl.p pVar) {
        this.M = pVar;
        synchronized (this) {
            this.R |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.pt
    public final void q0(xk.j jVar) {
        this.L = jVar;
        synchronized (this) {
            this.R |= 4;
        }
        o(155);
        f0();
    }

    @Override // ij.pt
    public final void o0(Boolean bool) {
    }
}
