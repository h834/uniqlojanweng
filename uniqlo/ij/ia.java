package ij;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellProductItemAlterationBindingImpl.java */
/* loaded from: classes2.dex */
public final class ia extends ha implements c.a {
    public static final SparseIntArray M;

    @NonNull
    public final TextView H;
    public final mj.c I;
    public final mj.c J;
    public final mj.c K;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.textBottomBarrier, 6);
        sparseIntArray.put(R.id.guidelineFifty, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ia(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, r8, r9, (TextView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, M);
        TextView textView = (TextView) b02[1];
        PriceView priceView = (PriceView) b02[4];
        TextView textView2 = (TextView) b02[3];
        this.L = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        TextView textView3 = (TextView) b02[5];
        this.H = textView3;
        textView3.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new mj.c(this, 3);
        this.J = new mj.c(this, 1);
        this.K = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04cf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:308:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0151  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        h1.o<gk.r> oVar;
        String str;
        h1.o<xl.v> oVar2;
        boolean z11;
        xl.u uVar;
        xl.v vVar;
        gk.r rVar;
        boolean z12;
        String str2;
        boolean z13;
        boolean z14;
        boolean z15;
        h1.o<xl.u> oVar3;
        String str3;
        xl.v vVar2;
        long j11;
        boolean z16;
        boolean z17;
        String str4;
        String str5;
        float f10;
        String str6;
        String str7;
        boolean z18;
        long j12;
        int i10;
        long j13;
        Drawable drawable;
        int i11;
        String str8;
        h1.o<xl.v> oVar4;
        String str9;
        String str10;
        xl.v vVar3;
        String str11;
        xl.v vVar4;
        boolean z19;
        long j14;
        long j15;
        int i12;
        Drawable drawable2;
        Drawable drawable3;
        boolean z20;
        long j16;
        String str12;
        boolean z21;
        Drawable drawable4;
        String str13;
        int i13;
        h1.o<xl.v> oVar5;
        xl.v vVar5;
        boolean z22;
        int i14;
        long j17;
        int I;
        long j18;
        long j19;
        long j20;
        h1.l lVar;
        boolean z23;
        h1.o<xl.v> oVar6;
        long j21;
        long j22;
        boolean z24;
        int i15;
        Context context;
        int i16;
        long j23;
        long j24;
        boolean z25;
        long j25;
        xl.v vVar6;
        h1.o<Float> oVar7;
        Float f11;
        String str14;
        String str15;
        boolean z26;
        h1.o<xl.u> oVar8;
        xl.u uVar2;
        boolean z27;
        boolean z28;
        String str16;
        long j26;
        long j27;
        xl.w wVar;
        h1.o<String> oVar9;
        long j28;
        h1.n nVar;
        long j29;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        wl.i1 i1Var = this.G;
        boolean z29 = true;
        boolean z30 = false;
        if ((511 & j10) != 0) {
            long j30 = j10 & 389;
            if (j30 != 0) {
                if (i1Var != null) {
                    nVar = i1Var.V1;
                } else {
                    nVar = null;
                }
                k0(0, nVar);
                if (nVar != null) {
                    z11 = nVar.f15069b;
                } else {
                    z11 = false;
                }
                if (j30 != 0) {
                    if (z11) {
                        j29 = 16384;
                    } else {
                        j29 = 8192;
                    }
                    j10 |= j29;
                }
            } else {
                z11 = false;
            }
            if ((j10 & 432) != 0 && i1Var != null) {
                z30 = i1Var.N0;
                z26 = i1Var.f34561i2;
            } else {
                z26 = false;
            }
            if ((j10 & 398) != 0) {
                if (i1Var != null) {
                    oVar9 = i1Var.f34638y1;
                } else {
                    oVar9 = null;
                }
                k0(1, oVar9);
                if (oVar9 != null) {
                    str = oVar9.f15070b;
                } else {
                    str = null;
                }
                if (str != null) {
                    z29 = false;
                }
                if ((j10 & 390) != 0) {
                    if (z29) {
                        j28 = 262144;
                    } else {
                        j28 = 131072;
                    }
                    j10 |= j28;
                }
                if ((j10 & 394) != 0) {
                    if (z29) {
                        j10 |= 274877906944L;
                    } else {
                        j10 |= 137438953472L;
                    }
                }
            } else {
                str = null;
                z29 = false;
            }
            long j31 = j10 & 484;
            if (j31 != 0) {
                if (i1Var != null) {
                    oVar = i1Var.f34585n2;
                } else {
                    oVar = null;
                }
                k0(2, oVar);
                if (oVar != null) {
                    rVar = oVar.f15070b;
                } else {
                    rVar = null;
                }
                if (rVar != null) {
                    z12 = rVar.isAvailable();
                } else {
                    z12 = false;
                }
                if (j31 != 0) {
                    if (z12) {
                        j10 |= 4096;
                    } else {
                        j10 |= 2048;
                    }
                }
            } else {
                oVar = null;
                rVar = null;
                z12 = false;
            }
            long j32 = j10 & 392;
            if (j32 != 0) {
                if (i1Var != null) {
                    oVar8 = i1Var.f34626w1;
                } else {
                    oVar8 = null;
                }
                k0(3, oVar8);
                if (oVar8 != null) {
                    uVar2 = oVar8.f15070b;
                } else {
                    uVar2 = null;
                }
                if (uVar2 == null) {
                    z27 = true;
                } else {
                    z27 = false;
                }
                if (j32 != 0) {
                    if (z27) {
                        j10 |= 4294967296L;
                    } else {
                        j10 |= 2147483648L;
                    }
                }
            } else {
                oVar8 = null;
                uVar2 = null;
                z27 = false;
            }
            if ((j10 & 436) != 0) {
                if (i1Var != null) {
                    oVar2 = i1Var.f34632x1;
                } else {
                    oVar2 = null;
                }
                uVar = uVar2;
                k0(5, oVar2);
                if (oVar2 != null) {
                    vVar = oVar2.f15070b;
                } else {
                    vVar = null;
                }
                long j33 = j10 & 432;
                if (j33 != 0) {
                    if (vVar != null) {
                        z28 = z27;
                        wVar = vVar.f36150d;
                    } else {
                        z28 = z27;
                        wVar = null;
                    }
                    if (wVar != null) {
                        str16 = wVar.f36157a;
                        if (vVar != null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (j33 != 0) {
                            if (z10) {
                                j27 = 1024;
                            } else {
                                j27 = 512;
                            }
                            j10 |= j27;
                        }
                        if ((j10 & 420) != 0) {
                            if (z10) {
                                j26 = 1073741824;
                            } else {
                                j26 = 536870912;
                            }
                            j10 |= j26;
                        }
                    }
                } else {
                    z28 = z27;
                }
                str16 = null;
                if (vVar != null) {
                }
                if (j33 != 0) {
                }
                if ((j10 & 420) != 0) {
                }
            } else {
                uVar = uVar2;
                z28 = z27;
                z10 = false;
                str16 = null;
                oVar2 = null;
                vVar = null;
            }
            z14 = z29;
            z15 = z26;
            oVar3 = oVar8;
            str2 = str16;
            z13 = z28;
        } else {
            z30 = false;
            z10 = false;
            oVar = null;
            str = null;
            oVar2 = null;
            z11 = false;
            uVar = null;
            vVar = null;
            rVar = null;
            z12 = false;
            str2 = null;
            z13 = false;
            z14 = false;
            z15 = false;
            oVar3 = null;
        }
        if ((j10 & 137438953472L) != 0) {
            str3 = String.valueOf(str);
        } else {
            str3 = null;
        }
        if ((j10 & 147456) != 0) {
            if (i1Var != null) {
                oVar = i1Var.f34585n2;
            }
            vVar2 = vVar;
            k0(2, oVar);
            if (oVar != null) {
                rVar = oVar.f15070b;
            }
            if (rVar != null) {
                z12 = rVar.isAvailable();
            }
            j11 = 0;
            if ((j10 & 484) != 0) {
                if (z12) {
                    j10 |= 4096;
                } else {
                    j10 |= 2048;
                }
            }
            if ((j10 & 131072) != 0) {
                z16 = !z12;
                if ((j10 & 139586437120L) == j11) {
                    if (i1Var != null) {
                        oVar3 = i1Var.f34626w1;
                    }
                    k0(3, oVar3);
                    if (oVar3 != null) {
                        uVar = oVar3.f15070b;
                    }
                    xl.u uVar3 = uVar;
                    if ((j10 & 2147483648L) != 0) {
                        if (uVar3 != null) {
                            str15 = uVar3.f36135b;
                        } else {
                            str15 = null;
                        }
                        z17 = z16;
                        str4 = String.format(this.C.getResources().getString(R.string.text_alteration_position), str15);
                    } else {
                        z17 = z16;
                        str4 = null;
                    }
                    if ((j10 & 137438953472L) != 0) {
                        if (uVar3 != null) {
                            str14 = uVar3.f36136c;
                        } else {
                            str14 = null;
                        }
                        str5 = a0.f.h(str3, str14);
                        if ((512 & j10) != 0) {
                            if (i1Var != null) {
                                oVar7 = i1Var.A1;
                            } else {
                                oVar7 = null;
                            }
                            k0(4, oVar7);
                            if (oVar7 != null) {
                                f11 = oVar7.f15070b;
                            } else {
                                f11 = null;
                            }
                            f10 = h1.v.g0(f11);
                        } else {
                            f10 = 0.0f;
                        }
                        if ((j10 & 536870912) != 0) {
                            if (i1Var != null) {
                                oVar2 = i1Var.f34632x1;
                            }
                            k0(5, oVar2);
                            if (oVar2 != null) {
                                vVar6 = oVar2.f15070b;
                            } else {
                                vVar6 = vVar2;
                            }
                            if (vVar6 != null) {
                                str7 = vVar6.f36148b;
                            } else {
                                str7 = null;
                            }
                            str6 = str4;
                            if (str7 == "") {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            vVar2 = vVar6;
                        } else {
                            str6 = str4;
                            str7 = null;
                            z18 = false;
                        }
                        if ((j10 & 432) != 0 || z10) {
                            f10 = 0.0f;
                        }
                        j12 = j10 & 389;
                        if (j12 != 0) {
                            if (z11) {
                                z25 = z12;
                            } else {
                                z25 = false;
                            }
                            if (j12 != 0) {
                                if (z25) {
                                    j25 = 68719476736L;
                                } else {
                                    j25 = 34359738368L;
                                }
                                j10 |= j25;
                            }
                            if (!z25) {
                                i10 = 4;
                                j13 = j10 & 390;
                                if (j13 == 0) {
                                    if (z14) {
                                        z24 = true;
                                    } else {
                                        z24 = z17;
                                    }
                                    if (j13 != 0) {
                                        if (z24) {
                                            j23 = j10 | 1048576;
                                            j24 = 4194304;
                                        } else {
                                            j23 = j10 | 524288;
                                            j24 = 2097152;
                                        }
                                        j10 = j23 | j24;
                                    }
                                    TextView textView = this.E;
                                    if (z24) {
                                        i15 = R.color.tertiary_gray_350;
                                    } else {
                                        i15 = R.color.primary_black;
                                    }
                                    long j34 = j10;
                                    int I2 = h1.v.I(textView, i15);
                                    if (z24) {
                                        context = this.E.getContext();
                                        i16 = R.drawable.ic_arrow_spinner_gray;
                                    } else {
                                        context = this.E.getContext();
                                        i16 = R.drawable.ic_arrow_spinner_enabled;
                                    }
                                    Drawable a10 = j.a.a(context, i16);
                                    i11 = I2;
                                    drawable = a10;
                                    j10 = j34;
                                } else {
                                    drawable = null;
                                    i11 = 0;
                                }
                                if ((j10 & 420) == 0) {
                                    if (z10) {
                                        z18 = true;
                                    }
                                    if ((j10 & 416) != 0) {
                                        if (z18) {
                                            j22 = 16777216;
                                        } else {
                                            j22 = 8388608;
                                        }
                                        j10 |= j22;
                                    }
                                    if ((j10 & 420) != 0) {
                                        if (z18) {
                                            j21 = 17179869184L;
                                        } else {
                                            j21 = 8589934592L;
                                        }
                                        j10 |= j21;
                                    }
                                } else {
                                    z18 = false;
                                }
                                if ((j10 & 392) == 0) {
                                    if (z13) {
                                        str8 = "";
                                    } else {
                                        str8 = str6;
                                    }
                                } else {
                                    str8 = null;
                                }
                                if ((j10 & 394) == 0) {
                                    if (z14) {
                                        oVar4 = oVar2;
                                        str5 = this.E.getResources().getString(R.string.text_length_no_colon);
                                    } else {
                                        oVar4 = oVar2;
                                    }
                                } else {
                                    oVar4 = oVar2;
                                    str5 = null;
                                }
                                String str17 = str5;
                                if ((j10 & 8589934592L) != 0) {
                                    z17 = !z12;
                                }
                                if ((j10 & 8388608) == 0) {
                                    if (i1Var != null) {
                                        oVar6 = i1Var.f34632x1;
                                        str9 = str17;
                                    } else {
                                        str9 = str17;
                                        oVar6 = oVar4;
                                    }
                                    k0(5, oVar6);
                                    if (oVar6 != null) {
                                        vVar2 = oVar6.f15070b;
                                    }
                                    vVar3 = vVar2;
                                    oVar4 = oVar6;
                                    if (vVar3 != null) {
                                        str10 = vVar3.f36152f;
                                        if ((j10 & 4096) != 0) {
                                            if (i1Var != null) {
                                                str11 = str10;
                                                lVar = i1Var.t1;
                                            } else {
                                                str11 = str10;
                                                lVar = null;
                                            }
                                            vVar4 = vVar3;
                                            l0(6, lVar);
                                            if (lVar != null) {
                                                z23 = lVar.isEmpty();
                                            } else {
                                                z23 = false;
                                            }
                                            z19 = !z23;
                                        } else {
                                            str11 = str10;
                                            vVar4 = vVar3;
                                            z19 = false;
                                        }
                                        j14 = j10 & 484;
                                        if (j14 != 0) {
                                            if (!z12) {
                                                z19 = false;
                                            }
                                            if (j14 != 0) {
                                                if (z19) {
                                                    j20 = 67108864;
                                                } else {
                                                    j20 = 33554432;
                                                }
                                                j10 |= j20;
                                            }
                                        } else {
                                            z19 = false;
                                        }
                                        int i17 = i11;
                                        if ((j10 & 416) != 0) {
                                            if (z18) {
                                                str11 = this.F.getResources().getString(R.string.text_none);
                                            }
                                        } else {
                                            str11 = null;
                                        }
                                        String str18 = str11;
                                        j15 = j10 & 420;
                                        if (j15 != 0) {
                                            if (z18) {
                                                z17 = true;
                                            }
                                            if (j15 != 0) {
                                                if (z17) {
                                                    j18 = j10 | 65536;
                                                    j19 = 268435456;
                                                } else {
                                                    j18 = j10 | 32768;
                                                    j19 = 134217728;
                                                }
                                                j10 = j18 | j19;
                                            }
                                            Context context2 = this.F.getContext();
                                            if (z17) {
                                                i14 = R.drawable.ic_arrow_spinner_gray;
                                            } else {
                                                i14 = R.drawable.ic_arrow_spinner_enabled;
                                            }
                                            Drawable a11 = j.a.a(context2, i14);
                                            if (z17) {
                                                j17 = j10;
                                                I = h1.v.I(this.F, R.color.tertiary_gray_350);
                                            } else {
                                                j17 = j10;
                                                I = h1.v.I(this.F, R.color.primary_black);
                                            }
                                            drawable2 = a11;
                                            i12 = I;
                                            j10 = j17;
                                        } else {
                                            i12 = 0;
                                            drawable2 = null;
                                        }
                                        if ((j10 & 67108864) != 0) {
                                            if (i1Var != null) {
                                                oVar5 = i1Var.f34632x1;
                                                drawable3 = drawable2;
                                            } else {
                                                drawable3 = drawable2;
                                                oVar5 = oVar4;
                                            }
                                            k0(5, oVar5);
                                            if (oVar5 != null) {
                                                vVar5 = oVar5.f15070b;
                                            } else {
                                                vVar5 = vVar4;
                                            }
                                            if (vVar5 != null) {
                                                str7 = vVar5.f36148b;
                                            }
                                            if (str7 != null) {
                                                z22 = str7.contentEquals(this.E.getResources().getString(R.string.text_none));
                                            } else {
                                                z22 = false;
                                            }
                                            z20 = !z22;
                                        } else {
                                            drawable3 = drawable2;
                                            z20 = false;
                                        }
                                        j16 = j10 & 484;
                                        if (j16 != 0 || !z19) {
                                            z20 = false;
                                        }
                                        if ((j10 & 392) != 0) {
                                            i1.i.c(this.C, str8);
                                        }
                                        if ((j10 & 389) != 0) {
                                            this.D.setVisibility(i10);
                                        }
                                        if ((j10 & 432) != 0) {
                                            drawable4 = drawable3;
                                            str13 = str9;
                                            str12 = str18;
                                            i13 = i17;
                                            z21 = z12;
                                            PriceView.g(this.D, Float.valueOf(f10), str2, true, Boolean.valueOf(z30), null, null, false, z15);
                                        } else {
                                            str12 = str18;
                                            z21 = z12;
                                            drawable4 = drawable3;
                                            str13 = str9;
                                            i13 = i17;
                                        }
                                        if ((256 & j10) != 0) {
                                            PriceView priceView = this.D;
                                            PriceView.e(priceView, Integer.valueOf(h1.v.I(priceView, R.color.secondary)), null, null);
                                            this.H.setOnClickListener(this.I);
                                        }
                                        if ((j10 & 390) != 0) {
                                            i1.i.b(this.E, drawable);
                                            this.E.setTextColor(i13);
                                        }
                                        if ((394 & j10) != 0) {
                                            i1.i.c(this.E, str13);
                                        }
                                        if (j16 != 0) {
                                            i1.j.b(this.E, this.K, z20);
                                        }
                                        if ((384 & j10) != 0) {
                                            this.H.setIncludeFontPadding(z15);
                                        }
                                        if ((j10 & 420) != 0) {
                                            i1.i.b(this.F, drawable4);
                                            this.F.setTextColor(i12);
                                        }
                                        if ((j10 & 416) != 0) {
                                            i1.i.c(this.F, str12);
                                        }
                                        if ((j10 & 388) != 0) {
                                            i1.j.b(this.F, this.J, z21);
                                            return;
                                        }
                                        return;
                                    }
                                    vVar2 = vVar3;
                                } else {
                                    str9 = str17;
                                }
                                str10 = null;
                                oVar4 = oVar4;
                                vVar3 = vVar2;
                                if ((j10 & 4096) != 0) {
                                }
                                j14 = j10 & 484;
                                if (j14 != 0) {
                                }
                                int i172 = i11;
                                if ((j10 & 416) != 0) {
                                }
                                String str182 = str11;
                                j15 = j10 & 420;
                                if (j15 != 0) {
                                }
                                if ((j10 & 67108864) != 0) {
                                }
                                j16 = j10 & 484;
                                if (j16 != 0) {
                                }
                                z20 = false;
                                if ((j10 & 392) != 0) {
                                }
                                if ((j10 & 389) != 0) {
                                }
                                if ((j10 & 432) != 0) {
                                }
                                if ((256 & j10) != 0) {
                                }
                                if ((j10 & 390) != 0) {
                                }
                                if ((394 & j10) != 0) {
                                }
                                if (j16 != 0) {
                                }
                                if ((384 & j10) != 0) {
                                }
                                if ((j10 & 420) != 0) {
                                }
                                if ((j10 & 416) != 0) {
                                }
                                if ((j10 & 388) != 0) {
                                }
                            }
                        }
                        i10 = 0;
                        j13 = j10 & 390;
                        if (j13 == 0) {
                        }
                        if ((j10 & 420) == 0) {
                        }
                        if ((j10 & 392) == 0) {
                        }
                        if ((j10 & 394) == 0) {
                        }
                        String str172 = str5;
                        if ((j10 & 8589934592L) != 0) {
                        }
                        if ((j10 & 8388608) == 0) {
                        }
                        str10 = null;
                        oVar4 = oVar4;
                        vVar3 = vVar2;
                        if ((j10 & 4096) != 0) {
                        }
                        j14 = j10 & 484;
                        if (j14 != 0) {
                        }
                        int i1722 = i11;
                        if ((j10 & 416) != 0) {
                        }
                        String str1822 = str11;
                        j15 = j10 & 420;
                        if (j15 != 0) {
                        }
                        if ((j10 & 67108864) != 0) {
                        }
                        j16 = j10 & 484;
                        if (j16 != 0) {
                        }
                        z20 = false;
                        if ((j10 & 392) != 0) {
                        }
                        if ((j10 & 389) != 0) {
                        }
                        if ((j10 & 432) != 0) {
                        }
                        if ((256 & j10) != 0) {
                        }
                        if ((j10 & 390) != 0) {
                        }
                        if ((394 & j10) != 0) {
                        }
                        if (j16 != 0) {
                        }
                        if ((384 & j10) != 0) {
                        }
                        if ((j10 & 420) != 0) {
                        }
                        if ((j10 & 416) != 0) {
                        }
                        if ((j10 & 388) != 0) {
                        }
                    }
                } else {
                    z17 = z16;
                    str4 = null;
                }
                str5 = null;
                if ((512 & j10) != 0) {
                }
                if ((j10 & 536870912) != 0) {
                }
                if ((j10 & 432) != 0) {
                }
                f10 = 0.0f;
                j12 = j10 & 389;
                if (j12 != 0) {
                }
                i10 = 0;
                j13 = j10 & 390;
                if (j13 == 0) {
                }
                if ((j10 & 420) == 0) {
                }
                if ((j10 & 392) == 0) {
                }
                if ((j10 & 394) == 0) {
                }
                String str1722 = str5;
                if ((j10 & 8589934592L) != 0) {
                }
                if ((j10 & 8388608) == 0) {
                }
                str10 = null;
                oVar4 = oVar4;
                vVar3 = vVar2;
                if ((j10 & 4096) != 0) {
                }
                j14 = j10 & 484;
                if (j14 != 0) {
                }
                int i17222 = i11;
                if ((j10 & 416) != 0) {
                }
                String str18222 = str11;
                j15 = j10 & 420;
                if (j15 != 0) {
                }
                if ((j10 & 67108864) != 0) {
                }
                j16 = j10 & 484;
                if (j16 != 0) {
                }
                z20 = false;
                if ((j10 & 392) != 0) {
                }
                if ((j10 & 389) != 0) {
                }
                if ((j10 & 432) != 0) {
                }
                if ((256 & j10) != 0) {
                }
                if ((j10 & 390) != 0) {
                }
                if ((394 & j10) != 0) {
                }
                if (j16 != 0) {
                }
                if ((384 & j10) != 0) {
                }
                if ((j10 & 420) != 0) {
                }
                if ((j10 & 416) != 0) {
                }
                if ((j10 & 388) != 0) {
                }
            }
        } else {
            vVar2 = vVar;
            j11 = 0;
        }
        z16 = false;
        if ((j10 & 139586437120L) == j11) {
        }
        str5 = null;
        if ((512 & j10) != 0) {
        }
        if ((j10 & 536870912) != 0) {
        }
        if ((j10 & 432) != 0) {
        }
        f10 = 0.0f;
        j12 = j10 & 389;
        if (j12 != 0) {
        }
        i10 = 0;
        j13 = j10 & 390;
        if (j13 == 0) {
        }
        if ((j10 & 420) == 0) {
        }
        if ((j10 & 392) == 0) {
        }
        if ((j10 & 394) == 0) {
        }
        String str17222 = str5;
        if ((j10 & 8589934592L) != 0) {
        }
        if ((j10 & 8388608) == 0) {
        }
        str10 = null;
        oVar4 = oVar4;
        vVar3 = vVar2;
        if ((j10 & 4096) != 0) {
        }
        j14 = j10 & 484;
        if (j14 != 0) {
        }
        int i172222 = i11;
        if ((j10 & 416) != 0) {
        }
        String str182222 = str11;
        j15 = j10 & 420;
        if (j15 != 0) {
        }
        if ((j10 & 67108864) != 0) {
        }
        j16 = j10 & 484;
        if (j16 != 0) {
        }
        z20 = false;
        if ((j10 & 392) != 0) {
        }
        if ((j10 & 389) != 0) {
        }
        if ((j10 & 432) != 0) {
        }
        if ((256 & j10) != 0) {
        }
        if ((j10 & 390) != 0) {
        }
        if ((394 & j10) != 0) {
        }
        if (j16 != 0) {
        }
        if ((384 & j10) != 0) {
        }
        if ((j10 & 420) != 0) {
        }
        if ((j10 & 416) != 0) {
        }
        if ((j10 & 388) != 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 256L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    wl.i1 i1Var = this.G;
                    if (i1Var != null) {
                        z10 = true;
                    }
                    if (z10) {
                        i1Var.f34588o0.c(an.o1.f1589a);
                        return;
                    }
                    return;
                }
                return;
            }
            wl.i1 i1Var2 = this.G;
            if (i1Var2 != null) {
                z10 = true;
            }
            if (z10) {
                i1Var2.f34546f0.c(an.o1.f1589a);
                return;
            }
            return;
        }
        wl.i1 i1Var3 = this.G;
        if (i1Var3 != null) {
            z10 = true;
        }
        if (z10) {
            i1Var3.e0.c(an.o1.f1589a);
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
                    this.L |= 1;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 2;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 4;
                }
                return true;
            case 3:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 8;
                }
                return true;
            case 4:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 16;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 32;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 64;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // ij.ha
    public final void n0(wl.i1 i1Var) {
        this.G = i1Var;
        synchronized (this) {
            this.L |= 128;
        }
        o(207);
        f0();
    }
}
