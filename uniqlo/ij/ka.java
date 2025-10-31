package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.ja.catalogue.view.widget.QuantityView;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;
import wl.i1;

/* compiled from: CellProductItemBasketBindingImpl.java */
/* loaded from: classes2.dex */
public final class ka extends ja implements c.a {
    public static final SparseIntArray U;
    public final mj.c P;
    public final mj.c Q;
    public final mj.c R;
    public final mj.c S;
    public long T;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        U = sparseIntArray;
        sparseIntArray.put(R.id.space, 12);
        sparseIntArray.put(R.id.bis_notice, 13);
        sparseIntArray.put(R.id.flowerAboutRecyclerView, 14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ka(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r9, r10, (TextView) r16[2], (ConstraintLayout) r16[7], (TextView) r16[11], (TextView) r16[4]);
        Object[] b02 = h1.v.b0(fVar, view, 15, null, U);
        ImageView imageView = (ImageView) b02[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[5];
        RecyclerView recyclerView = (RecyclerView) b02[14];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[10];
        TextView textView = (TextView) b02[3];
        ImageView imageView2 = (ImageView) b02[9];
        TextView textView2 = (TextView) b02[8];
        QuantityView quantityView = (QuantityView) b02[1];
        this.T = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.F.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.N.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.P = new mj.c(this, 2);
        this.Q = new mj.c(this, 3);
        this.R = new mj.c(this, 4);
        this.S = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ca A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0155  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        String str;
        String str2;
        h1.l lVar;
        int i11;
        i1.l action;
        boolean z10;
        boolean z11;
        Integer num;
        boolean z12;
        gk.r rVar;
        boolean z13;
        h1.n nVar;
        boolean z14;
        boolean z15;
        boolean z16;
        int i12;
        String str3;
        boolean z17;
        int i13;
        int i14;
        int i15;
        boolean z18;
        boolean z19;
        int i16;
        Integer num2;
        Integer num3;
        boolean z20;
        boolean z21;
        h1.n nVar2;
        int i17;
        int i18;
        boolean z22;
        long j11;
        boolean z23;
        Integer num4;
        String str4;
        boolean z24;
        i1.l lVar2;
        long j12;
        int i19;
        gk.r rVar2;
        boolean z25;
        boolean z26;
        int i20;
        boolean z27;
        h1.n nVar3;
        boolean z28;
        String str5;
        long j13;
        h1.l lVar3;
        h1.o<String> oVar;
        int i21;
        h1.n nVar4;
        h1.o<gk.r> oVar2;
        boolean z29;
        long j14;
        h1.o<String> oVar3;
        boolean z30;
        h1.o<Integer> oVar4;
        h1.n nVar5;
        h1.n nVar6;
        h1.n nVar7;
        boolean z31;
        long j15;
        synchronized (this) {
            j10 = this.T;
            this.T = 0L;
        }
        wl.i1 i1Var = this.O;
        if ((4095 & j10) != 0) {
            long j16 = j10 & 3073;
            if (j16 != 0) {
                if (i1Var != null) {
                    nVar7 = i1Var.f34646z3;
                } else {
                    nVar7 = null;
                }
                k0(0, nVar7);
                if (nVar7 != null) {
                    z31 = nVar7.f15069b;
                } else {
                    z31 = false;
                }
                if (j16 != 0) {
                    if (z31) {
                        j15 = 8192;
                    } else {
                        j15 = 4096;
                    }
                    j10 |= j15;
                }
                if (!z31) {
                    i18 = 8;
                    if ((j10 & 3074) != 0) {
                        if (i1Var != null) {
                            nVar6 = i1Var.Z2;
                        } else {
                            nVar6 = null;
                        }
                        k0(1, nVar6);
                        if (nVar6 != null) {
                            z22 = nVar6.f15069b;
                            j11 = j10 & 3204;
                            if (j11 != 0) {
                                if (i1Var != null) {
                                    nVar5 = i1Var.f34525a3;
                                } else {
                                    nVar5 = null;
                                }
                                k0(2, nVar5);
                                if (nVar5 != null) {
                                    z23 = nVar5.f15069b;
                                } else {
                                    z23 = false;
                                }
                                if (j11 != 0) {
                                    if (z23) {
                                        j10 |= 131072;
                                    } else {
                                        j10 |= 65536;
                                    }
                                }
                            } else {
                                z23 = false;
                            }
                            if ((j10 & 3080) != 0) {
                                if (i1Var != null) {
                                    oVar4 = i1Var.f34553g3;
                                } else {
                                    oVar4 = null;
                                }
                                k0(3, oVar4);
                                if (oVar4 != null) {
                                    num4 = oVar4.f15070b;
                                    if ((j10 & 3088) == 0) {
                                        if (i1Var != null) {
                                            oVar3 = i1Var.M1;
                                        } else {
                                            oVar3 = null;
                                        }
                                        k0(4, oVar3);
                                        if (oVar3 != null) {
                                            str4 = oVar3.f15070b;
                                        } else {
                                            str4 = null;
                                        }
                                        if (str4 != null) {
                                            z30 = str4.isEmpty();
                                        } else {
                                            z30 = false;
                                        }
                                        z24 = !z30;
                                    } else {
                                        str4 = null;
                                        z24 = false;
                                    }
                                    if ((j10 & 3072) == 0 && i1Var != null) {
                                        z13 = i1Var.f34561i2;
                                        lVar2 = i1Var.O4;
                                    } else {
                                        lVar2 = null;
                                        z13 = false;
                                    }
                                    j12 = j10 & 3104;
                                    if (j12 == 0) {
                                        if (i1Var != null) {
                                            oVar2 = i1Var.f34585n2;
                                        } else {
                                            oVar2 = null;
                                        }
                                        k0(5, oVar2);
                                        if (oVar2 != null) {
                                            rVar2 = oVar2.f15070b;
                                        } else {
                                            rVar2 = null;
                                        }
                                        if (rVar2 != null) {
                                            z29 = rVar2.isAvailable();
                                        } else {
                                            z29 = false;
                                        }
                                        if (j12 != 0) {
                                            if (z29) {
                                                j14 = 524288;
                                            } else {
                                                j14 = 262144;
                                            }
                                            j10 |= j14;
                                        }
                                        if (rVar2 == null) {
                                            z25 = true;
                                        } else {
                                            z25 = false;
                                        }
                                        if ((j10 & 3104) != 0) {
                                            if (z25) {
                                                j10 |= 32768;
                                            } else {
                                                j10 |= 16384;
                                            }
                                        }
                                        if (z29) {
                                            i19 = h1.v.I(this.K, R.color.tertiary_gray_500);
                                        } else {
                                            i19 = h1.v.I(this.K, R.color.error_red);
                                        }
                                    } else {
                                        i19 = 0;
                                        rVar2 = null;
                                        z25 = false;
                                    }
                                    if ((j10 & 3136) != 0) {
                                        if (i1Var != null) {
                                            nVar4 = i1Var.Z1;
                                        } else {
                                            nVar4 = null;
                                        }
                                        k0(6, nVar4);
                                        if (nVar4 != null) {
                                            z26 = nVar4.f15069b;
                                            if ((j10 & 3200) != 0) {
                                                if (i1Var != null) {
                                                    nVar3 = i1Var.f34535c3;
                                                    i20 = i19;
                                                    i21 = 7;
                                                } else {
                                                    i20 = i19;
                                                    i21 = 7;
                                                    nVar3 = null;
                                                }
                                                k0(i21, nVar3);
                                                if (nVar3 != null) {
                                                    z27 = nVar3.f15069b;
                                                } else {
                                                    z27 = false;
                                                }
                                            } else {
                                                i20 = i19;
                                                z27 = false;
                                                nVar3 = null;
                                            }
                                            if ((j10 & 3328) != 0) {
                                                if (i1Var != null) {
                                                    z16 = z27;
                                                    oVar = i1Var.f34595p2;
                                                    z28 = z26;
                                                } else {
                                                    z16 = z27;
                                                    z28 = z26;
                                                    oVar = null;
                                                }
                                                k0(8, oVar);
                                                if (oVar != null) {
                                                    str5 = oVar.f15070b;
                                                    if ((j10 & 3584) == 0) {
                                                        if (i1Var != null) {
                                                            lVar3 = i1Var.f34581m2;
                                                            j13 = j10;
                                                        } else {
                                                            j13 = j10;
                                                            lVar3 = null;
                                                        }
                                                        l0(9, lVar3);
                                                        j10 = j13;
                                                        h1.l lVar4 = lVar3;
                                                        str = str5;
                                                        i10 = i20;
                                                        z15 = z25;
                                                        z14 = z28;
                                                        nVar = nVar3;
                                                        rVar = rVar2;
                                                        z12 = z24;
                                                        num = num4;
                                                        z10 = z23;
                                                        i11 = i18;
                                                        str2 = str4;
                                                        z11 = z22;
                                                        action = lVar2;
                                                        lVar = lVar4;
                                                    } else {
                                                        str = str5;
                                                        i10 = i20;
                                                        z15 = z25;
                                                        z14 = z28;
                                                        nVar = nVar3;
                                                        rVar = rVar2;
                                                        z12 = z24;
                                                        num = num4;
                                                        z10 = z23;
                                                        i11 = i18;
                                                        str2 = str4;
                                                        z11 = z22;
                                                        action = lVar2;
                                                        lVar = null;
                                                    }
                                                }
                                            } else {
                                                z16 = z27;
                                                z28 = z26;
                                            }
                                            str5 = null;
                                            if ((j10 & 3584) == 0) {
                                            }
                                        }
                                    }
                                    z26 = false;
                                    if ((j10 & 3200) != 0) {
                                    }
                                    if ((j10 & 3328) != 0) {
                                    }
                                    str5 = null;
                                    if ((j10 & 3584) == 0) {
                                    }
                                }
                            }
                            num4 = null;
                            if ((j10 & 3088) == 0) {
                            }
                            if ((j10 & 3072) == 0) {
                            }
                            lVar2 = null;
                            z13 = false;
                            j12 = j10 & 3104;
                            if (j12 == 0) {
                            }
                            if ((j10 & 3136) != 0) {
                            }
                            z26 = false;
                            if ((j10 & 3200) != 0) {
                            }
                            if ((j10 & 3328) != 0) {
                            }
                            str5 = null;
                            if ((j10 & 3584) == 0) {
                            }
                        }
                    }
                    z22 = false;
                    j11 = j10 & 3204;
                    if (j11 != 0) {
                    }
                    if ((j10 & 3080) != 0) {
                    }
                    num4 = null;
                    if ((j10 & 3088) == 0) {
                    }
                    if ((j10 & 3072) == 0) {
                    }
                    lVar2 = null;
                    z13 = false;
                    j12 = j10 & 3104;
                    if (j12 == 0) {
                    }
                    if ((j10 & 3136) != 0) {
                    }
                    z26 = false;
                    if ((j10 & 3200) != 0) {
                    }
                    if ((j10 & 3328) != 0) {
                    }
                    str5 = null;
                    if ((j10 & 3584) == 0) {
                    }
                }
            }
            i18 = 0;
            if ((j10 & 3074) != 0) {
            }
            z22 = false;
            j11 = j10 & 3204;
            if (j11 != 0) {
            }
            if ((j10 & 3080) != 0) {
            }
            num4 = null;
            if ((j10 & 3088) == 0) {
            }
            if ((j10 & 3072) == 0) {
            }
            lVar2 = null;
            z13 = false;
            j12 = j10 & 3104;
            if (j12 == 0) {
            }
            if ((j10 & 3136) != 0) {
            }
            z26 = false;
            if ((j10 & 3200) != 0) {
            }
            if ((j10 & 3328) != 0) {
            }
            str5 = null;
            if ((j10 & 3584) == 0) {
            }
        } else {
            i10 = 0;
            str = null;
            str2 = null;
            lVar = null;
            i11 = 0;
            action = null;
            z10 = false;
            z11 = false;
            num = null;
            z12 = false;
            rVar = null;
            z13 = false;
            nVar = null;
            z14 = false;
            z15 = false;
            z16 = false;
        }
        if ((j10 & 16384) != 0) {
            if (rVar != null) {
                i17 = rVar.getStockTextResId();
                i12 = i10;
            } else {
                i12 = i10;
                i17 = 0;
            }
            str3 = this.f15082e.getContext().getString(i17);
        } else {
            i12 = i10;
            str3 = null;
        }
        if ((j10 & 65536) != 0) {
            if (i1Var != null) {
                nVar2 = i1Var.f34535c3;
            } else {
                nVar2 = nVar;
            }
            k0(7, nVar2);
            if (nVar2 != null) {
                z17 = nVar2.f15069b;
                i13 = ((j10 & 3104) > 0L ? 1 : ((j10 & 3104) == 0L ? 0 : -1));
                if (i13 == 0) {
                    if (z15) {
                        i14 = i13;
                        str3 = this.K.getResources().getString(R.string.ng_product);
                    } else {
                        i14 = i13;
                    }
                } else {
                    i14 = i13;
                    str3 = null;
                }
                i15 = ((j10 & 3204) > 0L ? 1 : ((j10 & 3204) == 0L ? 0 : -1));
                if (i15 == 0) {
                    if (z10) {
                        z21 = true;
                    } else {
                        z21 = z17;
                    }
                    z18 = z21;
                } else {
                    z18 = false;
                }
                if ((j10 & 2048) == 0) {
                    i16 = i15;
                    z19 = z10;
                    this.C.setOnClickListener(this.P);
                    this.H.setOnClickListener(this.Q);
                    this.M.setOnClickListener(this.R);
                    this.N.setOnClickListener(this.S);
                } else {
                    z19 = z10;
                    i16 = i15;
                }
                if ((j10 & 3074) != 0) {
                    lj.b.w(this.D, z11, null, null);
                }
                if ((j10 & 3073) != 0) {
                    this.F.setVisibility(i11);
                }
                if ((j10 & 3088) == 0) {
                    i1.i.c(this.G, str2);
                    num2 = null;
                    lj.b.w(this.G, z12, null, null);
                } else {
                    num2 = null;
                }
                if ((3200 & j10) != 0) {
                    lj.b.w(this.H, z17, num2, num2);
                    lj.b.w(this.I, z17, num2, num2);
                }
                if ((3328 & j10) != 0) {
                    i1.i.c(this.I, str);
                }
                if ((j10 & 3072) != 0) {
                    QuantityView quantityView = this.J;
                    int i22 = QuantityView.f11125e;
                    Intrinsics.checkNotNullParameter(quantityView, "quantityView");
                    Intrinsics.checkNotNullParameter(action, "action");
                    quantityView.f11129d = action;
                    this.N.setIncludeFontPadding(z13);
                }
                if ((3584 & j10) != 0) {
                    QuantityView quantityView2 = this.J;
                    int i23 = QuantityView.f11125e;
                    Intrinsics.checkNotNullParameter(quantityView2, "quantityView");
                    if (lVar != null && !lVar.isEmpty()) {
                        z20 = false;
                    } else {
                        z20 = true;
                    }
                    if (!z20) {
                        quantityView2.getMaxLimit().s(zr.z.A(lVar));
                        quantityView2.getMinLimit().s(zr.z.t(lVar));
                    }
                }
                if ((j10 & 3080) != 0) {
                    QuantityView quantityView3 = this.J;
                    int i24 = QuantityView.f11125e;
                    Intrinsics.checkNotNullParameter(quantityView3, "quantityView");
                    quantityView3.getValue().s(num);
                }
                if (i14 != 0) {
                    i1.i.c(this.K, str3);
                    this.K.setTextColor(i12);
                }
                if ((3076 & j10) == 0) {
                    num3 = null;
                    lj.b.w(this.K, z19, null, null);
                } else {
                    num3 = null;
                }
                if (i16 != 0) {
                    lj.b.w(this.L, z18, num3, num3);
                }
                if ((j10 & 3136) == 0) {
                    lj.b.w(this.N, z14, num3, num3);
                    return;
                }
                return;
            }
        }
        z17 = z16;
        i13 = ((j10 & 3104) > 0L ? 1 : ((j10 & 3104) == 0L ? 0 : -1));
        if (i13 == 0) {
        }
        i15 = ((j10 & 3204) > 0L ? 1 : ((j10 & 3204) == 0L ? 0 : -1));
        if (i15 == 0) {
        }
        if ((j10 & 2048) == 0) {
        }
        if ((j10 & 3074) != 0) {
        }
        if ((j10 & 3073) != 0) {
        }
        if ((j10 & 3088) == 0) {
        }
        if ((3200 & j10) != 0) {
        }
        if ((3328 & j10) != 0) {
        }
        if ((j10 & 3072) != 0) {
        }
        if ((3584 & j10) != 0) {
        }
        if ((j10 & 3080) != 0) {
        }
        if (i14 != 0) {
        }
        if ((3076 & j10) == 0) {
        }
        if (i16 != 0) {
        }
        if ((j10 & 3136) == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.T != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.T = 2048L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        String str;
        xl.o0 o0Var;
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        wl.i1 i1Var = this.O;
                        if (i1Var != null) {
                            z10 = true;
                        }
                        if (z10) {
                            i1Var.getClass();
                            i1Var.V.c(new fo.a());
                            return;
                        }
                        return;
                    }
                    return;
                }
                wl.i1 i1Var2 = this.O;
                if (i1Var2 != null) {
                    z10 = true;
                }
                if (z10) {
                    i1Var2.F0.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            wl.i1 i1Var3 = this.O;
            if (i1Var3 != null) {
                z10 = true;
            }
            if (z10) {
                i1Var3.f34583n0.c(an.o1.f1589a);
                return;
            }
            return;
        }
        wl.i1 i1Var4 = this.O;
        if (i1Var4 != null) {
            z10 = true;
        }
        if (z10) {
            xl.y yVar = i1Var4.f34605r3;
            if (yVar != null && (o0Var = yVar.J) != null) {
                str = o0Var.f36016b;
            } else {
                str = null;
            }
            if (lj.o0.f(str)) {
                xl.y yVar2 = i1Var4.f34605r3;
                Intrinsics.c(yVar2);
                xl.o0 o0Var2 = yVar2.J;
                Intrinsics.c(o0Var2);
                i1Var4.f34522a0.c(o0Var2.f36016b);
            }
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
                    this.T |= 1;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 2;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 4;
                }
                return true;
            case 3:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 8;
                }
                return true;
            case 4:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 16;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 32;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 64;
                }
                return true;
            case 7:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 128;
                }
                return true;
            case 8:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 256;
                }
                return true;
            case 9:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.T |= 512;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // ij.ja
    public final void n0(wl.i1 i1Var) {
        this.O = i1Var;
        synchronized (this) {
            this.T |= 1024;
        }
        o(207);
        f0();
    }
}
