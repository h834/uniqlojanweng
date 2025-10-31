package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import rj.a;

/* compiled from: FragmentStoreDetailsBindingImpl.java */
/* loaded from: classes2.dex */
public final class vo extends uo {
    public static final v.f M;
    public static final SparseIntArray N;
    public final ow K;
    public long L;

    static {
        v.f fVar = new v.f(8);
        M = fVar;
        fVar.a(0, new int[]{5}, new int[]{R.layout.view_store_detail_loading}, new String[]{"view_store_detail_loading"});
        fVar.a(1, new int[]{4}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.error, 3);
        sparseIntArray.put(R.id.app_bar, 6);
        sparseIntArray.put(R.id.toolbar, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vo(@NonNull View view, h1.f fVar) {
        super(fVar, view, (CollapsingToolbarLayout) r0[1], (RecyclerView) r0[2], (View) r0[3], (zx) r0[5], (Toolbar) r0[7]);
        Object[] b02 = h1.v.b0(fVar, view, 8, M, N);
        this.L = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        zx zxVar = this.F;
        if (zxVar != null) {
            zxVar.f15088s = this;
        }
        ((CoordinatorLayout) b02[0]).setTag(null);
        ow owVar = (ow) b02[4];
        this.K = owVar;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x068c  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00af  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        om.b bVar;
        int i10;
        int i11;
        boolean z11;
        h1.n nVar;
        boolean z12;
        boolean z13;
        long j11;
        boolean z14;
        int i12;
        boolean z15;
        int i13;
        Integer num;
        String str;
        String str2;
        boolean z16;
        boolean z17;
        xo.h hVar;
        gp.l lVar;
        List<gk.q> list;
        boolean z18;
        boolean z19;
        xo.h hVar2;
        char c10;
        gp.l lVar2;
        Map<om.a, String> map;
        boolean z20;
        gp.d lVar3;
        char c11;
        String str3;
        xo.h hVar3;
        int i14;
        gp.l lVar4;
        String str4;
        xo.h hVar4;
        gp.l lVar5;
        hp.a aVar;
        boolean z21;
        boolean z22;
        xo.h hVar5;
        char c12;
        gp.l lVar6;
        boolean z23;
        xo.h hVar6;
        gp.l lVar7;
        String str5;
        xo.h hVar7;
        char c13;
        gp.l lVar8;
        String str6;
        gp.l lVar9;
        String str7;
        String str8;
        boolean z24;
        String str9;
        xo.h hVar8;
        int i15;
        gp.l lVar10;
        String str10;
        xo.h hVar9;
        gp.l lVar11;
        String str11;
        xo.h hVar10;
        gp.l lVar12;
        String str12;
        boolean z25;
        boolean z26;
        xo.h hVar11;
        gp.l lVar13;
        hp.a aVar2;
        String str13;
        xo.l lVar14;
        char c14;
        String str14;
        boolean z27;
        String str15;
        String str16;
        String str17;
        boolean z28;
        String str18;
        String str19;
        Map<om.a, String> map2;
        boolean z29;
        Map<om.a, String> map3;
        Map<om.a, String> map4;
        char c15;
        xo.l lVar15;
        char c16;
        xo.l lVar16;
        gk.b0 b0Var;
        Integer label;
        List<gk.q> list2;
        Integer num2;
        gk.b0 b0Var2;
        String str20;
        long j12;
        h1.o<om.b> oVar;
        a.b bVar2;
        h1.n nVar2;
        boolean z30;
        long j13;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        xo.h hVar12 = this.I;
        nm.j jVar = this.H;
        long j14 = 512;
        if ((254 & j10) != 0) {
            if ((j10 & 202) != 0) {
                if (jVar != null) {
                    nVar2 = jVar.f24531t;
                } else {
                    nVar2 = null;
                }
                k0(1, nVar2);
                if (nVar2 != null) {
                    z30 = nVar2.f15069b;
                } else {
                    z30 = false;
                }
                if ((j10 & 194) != 0) {
                    if (z30) {
                        j13 = 2048;
                    } else {
                        j13 = 1024;
                    }
                    j10 |= j13;
                }
                if ((j10 & 194) != 0 && !z30) {
                    i10 = 8;
                } else {
                    i10 = 0;
                }
                z10 = !z30;
                if ((j10 & 202) != 0) {
                    if (z10) {
                        j10 |= 8192;
                    } else {
                        j10 |= 4096;
                    }
                }
            } else {
                z10 = false;
                i10 = 0;
            }
            if ((196 & j10) != 0) {
                if (jVar != null) {
                    bVar2 = jVar.f29714f;
                } else {
                    bVar2 = null;
                }
                k0(2, bVar2);
                if (bVar2 != null) {
                    z11 = bVar2.f15069b;
                    j12 = j10 & 200;
                    if (j12 == 0) {
                        if (jVar != null) {
                            nVar = jVar.u;
                        } else {
                            nVar = null;
                        }
                        k0(3, nVar);
                        if (nVar != null) {
                            z12 = nVar.f15069b;
                        } else {
                            z12 = false;
                        }
                        if (j12 != 0) {
                            if (z12) {
                                j10 |= 512;
                            } else {
                                j10 |= 256;
                            }
                        }
                        if (!z12) {
                            i11 = 8;
                            if ((j10 & 240) != 0) {
                                if (jVar != null) {
                                    oVar = jVar.f24530s;
                                } else {
                                    oVar = null;
                                }
                                k0(4, oVar);
                                if (oVar != null) {
                                    bVar = oVar.f15070b;
                                }
                            }
                            bVar = null;
                        }
                    } else {
                        nVar = null;
                        z12 = false;
                    }
                    i11 = 0;
                    if ((j10 & 240) != 0) {
                    }
                    bVar = null;
                }
            }
            z11 = false;
            j12 = j10 & 200;
            if (j12 == 0) {
            }
            i11 = 0;
            if ((j10 & 240) != 0) {
            }
            bVar = null;
        } else {
            z10 = false;
            bVar = null;
            i10 = 0;
            i11 = 0;
            z11 = false;
            nVar = null;
            z12 = false;
        }
        int i16 = i10;
        if ((j10 & 8192) != 0) {
            if (jVar != null) {
                nVar = jVar.u;
            }
            k0(3, nVar);
            if (nVar != null) {
                z12 = nVar.f15069b;
            }
            if ((j10 & 200) != 0) {
                if (!z12) {
                    j14 = 256;
                }
                j10 |= j14;
            }
            z13 = !z12;
        } else {
            z13 = false;
        }
        long j15 = j10 & 202;
        if (j15 == 0 || !z10) {
            z13 = false;
        }
        if ((240 & j10) != 0) {
            RecyclerView recyclerView = this.D;
            Intrinsics.checkNotNullParameter(recyclerView, "<this>");
            if (hVar12 != null) {
                Resources res = recyclerView.getContext().getResources();
                Intrinsics.checkNotNullExpressionValue(res, "getResources(...)");
                Intrinsics.checkNotNullParameter(res, "res");
                gp.e<gp.h> eVar = hVar12.f36343c;
                if (eVar != null) {
                    gp.l[] elements = new gp.l[8];
                    nm.j jVar2 = hVar12.f36344d;
                    if (jVar2 != null) {
                        xo.i iVar = new xo.i(jVar2);
                        xo.k[] elements2 = new xo.k[2];
                        z15 = z11;
                        i13 = i16;
                        nm.j jVar3 = hVar12.f36344d;
                        if (jVar3 != null) {
                            xo.e eVar2 = new xo.e(jVar3);
                            if (bVar != null) {
                                str = bVar.f26701w;
                            } else {
                                str = null;
                            }
                            elements2[0] = new xo.k(eVar2, str, Integer.valueOf(R.drawable.icn_location), Integer.valueOf(R.string.text_unavailable), "address", 16);
                            i12 = i11;
                            nm.j jVar4 = hVar12.f36344d;
                            if (jVar4 != null) {
                                xo.f fVar = new xo.f(jVar4);
                                if (bVar != null) {
                                    str2 = bVar.f26702x;
                                } else {
                                    str2 = null;
                                }
                                elements2[1] = new xo.k(fVar, str2, Integer.valueOf(R.drawable.icn_call), Integer.valueOf(R.string.text_unavailable), Integer.valueOf(R.string.text_inventory_annotation2), "phone");
                                Intrinsics.checkNotNullParameter(elements2, "elements");
                                elements[0] = new gp.l(iVar, zr.m.h(elements2));
                                if (bVar != null && bVar.f26696q == 1) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                if (z16 && lj.o0.f(bVar.f26695p)) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                if (z17) {
                                    hVar = hVar12;
                                } else {
                                    hVar = null;
                                }
                                if (hVar != null) {
                                    String string = res.getString(R.string.text_store_pickup_location_title_colon);
                                    if (bVar != null) {
                                        str20 = bVar.f26695p;
                                    } else {
                                        str20 = null;
                                    }
                                    lVar = new gp.l(new xo.k((xo.e) null, a0.f.h(string, str20), Integer.valueOf(R.drawable.ic_shopper), (Integer) null, "pickup location", 25));
                                } else {
                                    lVar = null;
                                }
                                elements[1] = lVar;
                                if (bVar != null) {
                                    list = bVar.f26687g;
                                } else {
                                    list = null;
                                }
                                List<gk.q> list3 = list;
                                if (list3 != null && !list3.isEmpty()) {
                                    z18 = false;
                                } else {
                                    z18 = true;
                                }
                                if (z18) {
                                    if (bVar != null && (b0Var2 = bVar.f26684d) != null) {
                                        num2 = b0Var2.getLabel();
                                    } else {
                                        num2 = null;
                                    }
                                    if (num2 == null) {
                                        z19 = false;
                                        if (!z19) {
                                            hVar2 = hVar12;
                                        } else {
                                            hVar2 = null;
                                        }
                                        if (hVar2 == null) {
                                            gp.i[] elements3 = new gp.i[3];
                                            if (bVar != null && (list2 = bVar.f26687g) != null) {
                                                lVar15 = new xo.l(2, null, zr.z.z(list2, ", ", null, null, new xo.g(res), 30), "cat");
                                                c15 = 0;
                                            } else {
                                                c15 = 0;
                                                lVar15 = null;
                                            }
                                            elements3[c15] = lVar15;
                                            if (bVar != null && (b0Var = bVar.f26684d) != null && (label = b0Var.getLabel()) != null) {
                                                c16 = 1;
                                                lVar16 = new xo.l(1, Integer.valueOf(label.intValue()), null, "type");
                                            } else {
                                                c16 = 1;
                                                lVar16 = null;
                                            }
                                            elements3[c16] = lVar16;
                                            c10 = 2;
                                            elements3[2] = new xo.b();
                                            Intrinsics.checkNotNullParameter(elements3, "elements");
                                            lVar2 = new gp.l(null, zr.m.h(elements3));
                                        } else {
                                            c10 = 2;
                                            lVar2 = null;
                                        }
                                        elements[c10] = lVar2;
                                        gp.d[] elements4 = new gp.d[4];
                                        elements4[0] = new xo.n(1, Integer.valueOf(R.string.text_openinghour), "hours");
                                        if (bVar == null) {
                                            map = bVar.h;
                                        } else {
                                            map = null;
                                        }
                                        if (map == null && !map.isEmpty()) {
                                            z20 = false;
                                        } else {
                                            z20 = true;
                                        }
                                        if (!z20) {
                                            if (bVar != null) {
                                                map2 = bVar.f26688i;
                                            } else {
                                                map2 = null;
                                            }
                                            if (map2 != null && !map2.isEmpty()) {
                                                z29 = false;
                                            } else {
                                                z29 = true;
                                            }
                                            if (!z29) {
                                                if (bVar != null) {
                                                    map3 = bVar.h;
                                                } else {
                                                    map3 = null;
                                                }
                                                if (bVar != null) {
                                                    map4 = bVar.f26688i;
                                                } else {
                                                    map4 = null;
                                                }
                                                lVar3 = new xo.m(map3, map4, hVar12.f36341a);
                                                c11 = 1;
                                                elements4[c11] = lVar3;
                                                if (bVar != null) {
                                                    str3 = bVar.f26689j;
                                                } else {
                                                    str3 = null;
                                                }
                                                if (lj.o0.f(str3)) {
                                                    hVar3 = hVar12;
                                                } else {
                                                    hVar3 = null;
                                                }
                                                if (hVar3 != null) {
                                                    xo.a[] elements5 = new xo.a[2];
                                                    j11 = j10;
                                                    elements5[0] = new xo.j(1, Integer.valueOf(R.string.text_irregular_opening_day), "irregular hours");
                                                    if (bVar != null) {
                                                        str19 = bVar.f26689j;
                                                    } else {
                                                        str19 = null;
                                                    }
                                                    z14 = z13;
                                                    i14 = 2;
                                                    elements5[1] = new xo.l(2, null, str19, "irregular hours");
                                                    Intrinsics.checkNotNullParameter(elements5, "elements");
                                                    lVar4 = new gp.l(null, zr.m.h(elements5));
                                                } else {
                                                    j11 = j10;
                                                    z14 = z13;
                                                    i14 = 2;
                                                    lVar4 = null;
                                                }
                                                elements4[i14] = lVar4;
                                                if (bVar != null) {
                                                    str4 = bVar.f26690k;
                                                } else {
                                                    str4 = null;
                                                }
                                                if (lj.o0.f(str4)) {
                                                    hVar4 = hVar12;
                                                } else {
                                                    hVar4 = null;
                                                }
                                                if (hVar4 != null) {
                                                    xo.a[] elements6 = new xo.a[i14];
                                                    elements6[0] = new xo.j(1, Integer.valueOf(R.string.text_store_holiday), "holidays");
                                                    if (bVar != null) {
                                                        str18 = bVar.f26690k;
                                                    } else {
                                                        str18 = null;
                                                    }
                                                    aVar = null;
                                                    elements6[1] = new xo.l(2, null, str18, "holidays");
                                                    Intrinsics.checkNotNullParameter(elements6, "elements");
                                                    lVar5 = new gp.l(null, zr.m.h(elements6));
                                                } else {
                                                    lVar5 = null;
                                                    aVar = null;
                                                }
                                                elements4[3] = lVar5;
                                                Intrinsics.checkNotNullParameter(elements4, "elements");
                                                elements[3] = new gp.l(aVar, zr.m.h(elements4));
                                                z21 = hVar12.f36342b;
                                                if (z21) {
                                                    if (bVar != null && (bVar.f26685e || lj.o0.f(bVar.A) || lj.o0.f(bVar.C) || lj.o0.f(bVar.D))) {
                                                        z28 = true;
                                                    } else {
                                                        z28 = false;
                                                    }
                                                    if (z28) {
                                                        z22 = true;
                                                        if (!z22) {
                                                            hVar5 = hVar12;
                                                        } else {
                                                            hVar5 = null;
                                                        }
                                                        if (hVar5 == null) {
                                                            gp.d[] elements7 = new gp.d[6];
                                                            elements7[0] = new xo.b();
                                                            elements7[1] = new xo.n(1, Integer.valueOf(R.string.text_access), "access");
                                                            if (bVar != null) {
                                                                str9 = bVar.D;
                                                            } else {
                                                                str9 = null;
                                                            }
                                                            if (lj.o0.f(str9)) {
                                                                hVar8 = hVar12;
                                                            } else {
                                                                hVar8 = null;
                                                            }
                                                            if (hVar8 != null) {
                                                                xo.a[] elements8 = new xo.a[2];
                                                                elements8[0] = new xo.j(5, Integer.valueOf(R.string.text_train), null);
                                                                if (bVar != null) {
                                                                    str17 = bVar.D;
                                                                } else {
                                                                    str17 = null;
                                                                }
                                                                i15 = 2;
                                                                elements8[1] = new xo.l(2, null, str17, "trainAccess");
                                                                Intrinsics.checkNotNullParameter(elements8, "elements");
                                                                lVar10 = new gp.l(null, zr.m.h(elements8));
                                                            } else {
                                                                i15 = 2;
                                                                lVar10 = null;
                                                            }
                                                            elements7[i15] = lVar10;
                                                            if (bVar != null) {
                                                                str10 = bVar.C;
                                                            } else {
                                                                str10 = null;
                                                            }
                                                            if (lj.o0.f(str10)) {
                                                                hVar9 = hVar12;
                                                            } else {
                                                                hVar9 = null;
                                                            }
                                                            if (hVar9 != null) {
                                                                xo.a[] elements9 = new xo.a[i15];
                                                                elements9[0] = new xo.j(5, Integer.valueOf(R.string.text_bus), null);
                                                                if (bVar != null) {
                                                                    str16 = bVar.C;
                                                                } else {
                                                                    str16 = null;
                                                                }
                                                                elements9[1] = new xo.l(2, null, str16, "busAccess");
                                                                Intrinsics.checkNotNullParameter(elements9, "elements");
                                                                lVar11 = new gp.l(null, zr.m.h(elements9));
                                                            } else {
                                                                lVar11 = null;
                                                            }
                                                            elements7[3] = lVar11;
                                                            if (bVar != null) {
                                                                str11 = bVar.A;
                                                            } else {
                                                                str11 = null;
                                                            }
                                                            if (lj.o0.f(str11)) {
                                                                hVar10 = hVar12;
                                                            } else {
                                                                hVar10 = null;
                                                            }
                                                            if (hVar10 != null) {
                                                                xo.a[] elements10 = new xo.a[2];
                                                                elements10[0] = new xo.j(5, Integer.valueOf(R.string.text_car), null);
                                                                if (bVar != null) {
                                                                    str15 = bVar.A;
                                                                } else {
                                                                    str15 = null;
                                                                }
                                                                elements10[1] = new xo.l(2, null, str15, "carAccess");
                                                                Intrinsics.checkNotNullParameter(elements10, "elements");
                                                                lVar12 = new gp.l(null, zr.m.h(elements10));
                                                            } else {
                                                                lVar12 = null;
                                                            }
                                                            elements7[4] = lVar12;
                                                            if (bVar != null) {
                                                                str12 = bVar.B;
                                                            } else {
                                                                str12 = null;
                                                            }
                                                            if (str12 != null && str12.length() != 0) {
                                                                z25 = false;
                                                            } else {
                                                                z25 = true;
                                                            }
                                                            if (z25) {
                                                                if (bVar != null) {
                                                                    z27 = bVar.f26685e;
                                                                } else {
                                                                    z27 = false;
                                                                }
                                                                if (!z27) {
                                                                    z26 = true;
                                                                    if (z26) {
                                                                        hVar11 = hVar12;
                                                                    } else {
                                                                        hVar11 = null;
                                                                    }
                                                                    if (hVar11 == null) {
                                                                        xo.a[] elements11 = new xo.a[2];
                                                                        elements11[0] = new xo.j(1, Integer.valueOf(R.string.text_parkinglot), "parking");
                                                                        if (bVar != null) {
                                                                            str13 = bVar.B;
                                                                        } else {
                                                                            str13 = null;
                                                                        }
                                                                        if (lj.o0.f(str13)) {
                                                                            if (bVar != null) {
                                                                                str14 = bVar.B;
                                                                            } else {
                                                                                str14 = null;
                                                                            }
                                                                            aVar2 = null;
                                                                            lVar14 = new xo.l(2, null, str14, "parking");
                                                                            c14 = 1;
                                                                        } else {
                                                                            aVar2 = null;
                                                                            lVar14 = new xo.l(1, Integer.valueOf(R.string.text_parkinglot_available), null, "parking");
                                                                            c14 = 1;
                                                                        }
                                                                        elements11[c14] = lVar14;
                                                                        Intrinsics.checkNotNullParameter(elements11, "elements");
                                                                        lVar13 = new gp.l(aVar2, zr.m.h(elements11));
                                                                    } else {
                                                                        lVar13 = null;
                                                                        aVar2 = null;
                                                                    }
                                                                    elements7[5] = lVar13;
                                                                    Intrinsics.checkNotNullParameter(elements7, "elements");
                                                                    lVar6 = new gp.l(aVar2, zr.m.h(elements7));
                                                                    c12 = 4;
                                                                }
                                                            }
                                                            z26 = false;
                                                            if (z26) {
                                                            }
                                                            if (hVar11 == null) {
                                                            }
                                                            elements7[5] = lVar13;
                                                            Intrinsics.checkNotNullParameter(elements7, "elements");
                                                            lVar6 = new gp.l(aVar2, zr.m.h(elements7));
                                                            c12 = 4;
                                                        } else {
                                                            c12 = 4;
                                                            lVar6 = null;
                                                        }
                                                        elements[c12] = lVar6;
                                                        if (!z21) {
                                                            if (bVar != null && bVar.f26685e) {
                                                                z24 = true;
                                                            } else {
                                                                z24 = false;
                                                            }
                                                            if (z24) {
                                                                z23 = true;
                                                                if (z23) {
                                                                    hVar6 = hVar12;
                                                                } else {
                                                                    hVar6 = null;
                                                                }
                                                                if (hVar6 != null) {
                                                                    gp.i[] elements12 = {new xo.b(), new xo.n(1, Integer.valueOf(R.string.text_parkinglot), "parking"), new xo.l(1, Integer.valueOf(R.string.text_parkinglot_available), null, "parking")};
                                                                    Intrinsics.checkNotNullParameter(elements12, "elements");
                                                                    lVar7 = new gp.l(null, zr.m.h(elements12));
                                                                } else {
                                                                    lVar7 = null;
                                                                }
                                                                elements[5] = lVar7;
                                                                if (bVar != null) {
                                                                    str5 = bVar.U;
                                                                } else {
                                                                    str5 = null;
                                                                }
                                                                if (lj.o0.f(str5)) {
                                                                    hVar7 = hVar12;
                                                                } else {
                                                                    hVar7 = null;
                                                                }
                                                                if (hVar7 != null) {
                                                                    gp.i[] elements13 = new gp.i[3];
                                                                    elements13[0] = new xo.b();
                                                                    elements13[1] = new xo.n(1, Integer.valueOf(R.string.text_info_from_store), "news");
                                                                    if (bVar != null) {
                                                                        str8 = bVar.U;
                                                                    } else {
                                                                        str8 = null;
                                                                    }
                                                                    elements13[2] = new xo.l(2, null, str8, "news");
                                                                    Intrinsics.checkNotNullParameter(elements13, "elements");
                                                                    lVar8 = new gp.l(null, zr.m.h(elements13));
                                                                    c13 = 6;
                                                                } else {
                                                                    c13 = 6;
                                                                    lVar8 = null;
                                                                }
                                                                elements[c13] = lVar8;
                                                                if (bVar != null) {
                                                                    str6 = bVar.S;
                                                                } else {
                                                                    str6 = null;
                                                                }
                                                                if (!lj.o0.f(str6)) {
                                                                    hVar12 = null;
                                                                }
                                                                if (hVar12 != null) {
                                                                    gp.i[] elements14 = new gp.i[3];
                                                                    elements14[0] = new xo.b();
                                                                    elements14[1] = new xo.n(1, Integer.valueOf(R.string.text_store_available_payment_method), "payment");
                                                                    if (bVar != null) {
                                                                        str7 = bVar.S;
                                                                    } else {
                                                                        str7 = null;
                                                                    }
                                                                    num = null;
                                                                    elements14[2] = new xo.l(2, null, str7, "payment");
                                                                    Intrinsics.checkNotNullParameter(elements14, "elements");
                                                                    lVar9 = new gp.l(null, zr.m.h(elements14));
                                                                } else {
                                                                    lVar9 = null;
                                                                    num = null;
                                                                }
                                                                elements[7] = lVar9;
                                                                Intrinsics.checkNotNullParameter(elements, "elements");
                                                                eVar.L(zr.m.h(elements));
                                                                if (j15 != 0) {
                                                                    lj.b.w(this.D, z14, num, num);
                                                                }
                                                                if ((j11 & 200) != 0) {
                                                                    this.E.setVisibility(i12);
                                                                }
                                                                if ((j11 & 194) != 0) {
                                                                    this.F.f15082e.setVisibility(i13);
                                                                }
                                                                if ((j11 & 196) != 0) {
                                                                    this.K.n0(Boolean.valueOf(z15));
                                                                }
                                                                this.K.D();
                                                                this.F.D();
                                                            }
                                                        }
                                                        z23 = false;
                                                        if (z23) {
                                                        }
                                                        if (hVar6 != null) {
                                                        }
                                                        elements[5] = lVar7;
                                                        if (bVar != null) {
                                                        }
                                                        if (lj.o0.f(str5)) {
                                                        }
                                                        if (hVar7 != null) {
                                                        }
                                                        elements[c13] = lVar8;
                                                        if (bVar != null) {
                                                        }
                                                        if (!lj.o0.f(str6)) {
                                                        }
                                                        if (hVar12 != null) {
                                                        }
                                                        elements[7] = lVar9;
                                                        Intrinsics.checkNotNullParameter(elements, "elements");
                                                        eVar.L(zr.m.h(elements));
                                                        if (j15 != 0) {
                                                        }
                                                        if ((j11 & 200) != 0) {
                                                        }
                                                        if ((j11 & 194) != 0) {
                                                        }
                                                        if ((j11 & 196) != 0) {
                                                        }
                                                        this.K.D();
                                                        this.F.D();
                                                    }
                                                }
                                                z22 = false;
                                                if (!z22) {
                                                }
                                                if (hVar5 == null) {
                                                }
                                                elements[c12] = lVar6;
                                                if (!z21) {
                                                }
                                                z23 = false;
                                                if (z23) {
                                                }
                                                if (hVar6 != null) {
                                                }
                                                elements[5] = lVar7;
                                                if (bVar != null) {
                                                }
                                                if (lj.o0.f(str5)) {
                                                }
                                                if (hVar7 != null) {
                                                }
                                                elements[c13] = lVar8;
                                                if (bVar != null) {
                                                }
                                                if (!lj.o0.f(str6)) {
                                                }
                                                if (hVar12 != null) {
                                                }
                                                elements[7] = lVar9;
                                                Intrinsics.checkNotNullParameter(elements, "elements");
                                                eVar.L(zr.m.h(elements));
                                                if (j15 != 0) {
                                                }
                                                if ((j11 & 200) != 0) {
                                                }
                                                if ((j11 & 194) != 0) {
                                                }
                                                if ((j11 & 196) != 0) {
                                                }
                                                this.K.D();
                                                this.F.D();
                                            }
                                        }
                                        lVar3 = new xo.l(1, Integer.valueOf(R.string.text_unavailable), null, "hours");
                                        c11 = 1;
                                        elements4[c11] = lVar3;
                                        if (bVar != null) {
                                        }
                                        if (lj.o0.f(str3)) {
                                        }
                                        if (hVar3 != null) {
                                        }
                                        elements4[i14] = lVar4;
                                        if (bVar != null) {
                                        }
                                        if (lj.o0.f(str4)) {
                                        }
                                        if (hVar4 != null) {
                                        }
                                        elements4[3] = lVar5;
                                        Intrinsics.checkNotNullParameter(elements4, "elements");
                                        elements[3] = new gp.l(aVar, zr.m.h(elements4));
                                        z21 = hVar12.f36342b;
                                        if (z21) {
                                        }
                                        z22 = false;
                                        if (!z22) {
                                        }
                                        if (hVar5 == null) {
                                        }
                                        elements[c12] = lVar6;
                                        if (!z21) {
                                        }
                                        z23 = false;
                                        if (z23) {
                                        }
                                        if (hVar6 != null) {
                                        }
                                        elements[5] = lVar7;
                                        if (bVar != null) {
                                        }
                                        if (lj.o0.f(str5)) {
                                        }
                                        if (hVar7 != null) {
                                        }
                                        elements[c13] = lVar8;
                                        if (bVar != null) {
                                        }
                                        if (!lj.o0.f(str6)) {
                                        }
                                        if (hVar12 != null) {
                                        }
                                        elements[7] = lVar9;
                                        Intrinsics.checkNotNullParameter(elements, "elements");
                                        eVar.L(zr.m.h(elements));
                                        if (j15 != 0) {
                                        }
                                        if ((j11 & 200) != 0) {
                                        }
                                        if ((j11 & 194) != 0) {
                                        }
                                        if ((j11 & 196) != 0) {
                                        }
                                        this.K.D();
                                        this.F.D();
                                    }
                                }
                                z19 = true;
                                if (!z19) {
                                }
                                if (hVar2 == null) {
                                }
                                elements[c10] = lVar2;
                                gp.d[] elements42 = new gp.d[4];
                                elements42[0] = new xo.n(1, Integer.valueOf(R.string.text_openinghour), "hours");
                                if (bVar == null) {
                                }
                                if (map == null) {
                                }
                                z20 = true;
                                if (!z20) {
                                }
                                lVar3 = new xo.l(1, Integer.valueOf(R.string.text_unavailable), null, "hours");
                                c11 = 1;
                                elements42[c11] = lVar3;
                                if (bVar != null) {
                                }
                                if (lj.o0.f(str3)) {
                                }
                                if (hVar3 != null) {
                                }
                                elements42[i14] = lVar4;
                                if (bVar != null) {
                                }
                                if (lj.o0.f(str4)) {
                                }
                                if (hVar4 != null) {
                                }
                                elements42[3] = lVar5;
                                Intrinsics.checkNotNullParameter(elements42, "elements");
                                elements[3] = new gp.l(aVar, zr.m.h(elements42));
                                z21 = hVar12.f36342b;
                                if (z21) {
                                }
                                z22 = false;
                                if (!z22) {
                                }
                                if (hVar5 == null) {
                                }
                                elements[c12] = lVar6;
                                if (!z21) {
                                }
                                z23 = false;
                                if (z23) {
                                }
                                if (hVar6 != null) {
                                }
                                elements[5] = lVar7;
                                if (bVar != null) {
                                }
                                if (lj.o0.f(str5)) {
                                }
                                if (hVar7 != null) {
                                }
                                elements[c13] = lVar8;
                                if (bVar != null) {
                                }
                                if (!lj.o0.f(str6)) {
                                }
                                if (hVar12 != null) {
                                }
                                elements[7] = lVar9;
                                Intrinsics.checkNotNullParameter(elements, "elements");
                                eVar.L(zr.m.h(elements));
                                if (j15 != 0) {
                                }
                                if ((j11 & 200) != 0) {
                                }
                                if ((j11 & 194) != 0) {
                                }
                                if ((j11 & 196) != 0) {
                                }
                                this.K.D();
                                this.F.D();
                            }
                            Intrinsics.k("vm");
                            throw null;
                        }
                        Intrinsics.k("vm");
                        throw null;
                    }
                    Intrinsics.k("vm");
                    throw null;
                }
                Intrinsics.k("adapter");
                throw null;
            }
        }
        j11 = j10;
        z14 = z13;
        i12 = i11;
        z15 = z11;
        i13 = i16;
        num = null;
        if (j15 != 0) {
        }
        if ((j11 & 200) != 0) {
        }
        if ((j11 & 194) != 0) {
        }
        if ((j11 & 196) != 0) {
        }
        this.K.D();
        this.F.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            if (this.K.X() || this.F.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 128L;
        }
        this.K.Z();
        this.F.Z();
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            return false;
                        }
                        if (i11 != 0) {
                            return false;
                        }
                        synchronized (this) {
                            this.L |= 16;
                        }
                        return true;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.L |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 1;
        }
        return true;
    }

    @Override // ij.uo
    public final void n0(xo.h hVar) {
        this.I = hVar;
        synchronized (this) {
            this.L |= 32;
        }
        o(56);
        f0();
    }

    @Override // ij.uo
    public final void o0(nm.j jVar) {
        this.H = jVar;
        synchronized (this) {
            this.L |= 64;
        }
        o(207);
        f0();
    }
}
