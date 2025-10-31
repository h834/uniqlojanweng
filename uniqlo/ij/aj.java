package ij;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: DialogCartAddedBottomSheetBindingImpl.java */
/* loaded from: classes2.dex */
public final class aj extends zi implements c.a {

    /* renamed from: a0, reason: collision with root package name */
    public static final SparseIntArray f17022a0;
    public final mj.c X;
    public final mj.c Y;
    public long Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f17022a0 = sparseIntArray;
        sparseIntArray.put(R.id.product_number_label, 19);
        sparseIntArray.put(R.id.product_color_label, 20);
        sparseIntArray.put(R.id.product_size_label, 21);
        sparseIntArray.put(R.id.guideline_quantity, 22);
        sparseIntArray.put(R.id.add_cart_button_layout, 23);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public aj(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r9, r10, r11, r16, r16, r16, r16, r16, (ProgressBar) r21[18], (TextView) r21[13], (View) r21[14], (TextView) r21[1]);
        Object[] b02 = h1.v.b0(fVar, view, 24, null, f17022a0);
        Button button = (Button) b02[17];
        TextView textView = (TextView) b02[16];
        TextView textView2 = (TextView) b02[15];
        FlagView flagView = (FlagView) b02[10];
        FlagView flagView2 = (FlagView) b02[9];
        TextView textView3 = (TextView) b02[12];
        PriceView priceView = (PriceView) b02[11];
        TextView textView4 = (TextView) b02[5];
        ImageView imageView = (ImageView) b02[2];
        TextView textView5 = (TextView) b02[8];
        TextView textView6 = (TextView) b02[7];
        TextView textView7 = (TextView) b02[3];
        TextView textView8 = (TextView) b02[4];
        TextView textView9 = (TextView) b02[6];
        this.Z = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.N.setTag(null);
        this.O.setTag(null);
        this.P.setTag(null);
        this.Q.setTag(null);
        this.R.setTag(null);
        this.S.setTag(null);
        this.T.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.X = new mj.c(this, 1);
        this.Y = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ed  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        Integer num;
        Drawable drawable;
        h1.l lVar;
        boolean z10;
        String str;
        boolean z11;
        boolean z12;
        String str2;
        boolean z13;
        String str3;
        Drawable drawable2;
        String str4;
        String str5;
        boolean z14;
        boolean z15;
        String str6;
        boolean z16;
        int i10;
        String str7;
        boolean z17;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        boolean z18;
        String str15;
        boolean z19;
        int i11;
        boolean z20;
        String str16;
        Integer num2;
        h1.o<Boolean> oVar;
        Boolean bool;
        boolean z21;
        int i12;
        boolean z22;
        String str17;
        String str18;
        int i13;
        String str19;
        long j11;
        String str20;
        boolean z23;
        String str21;
        String str22;
        String str23;
        boolean z24;
        String str24;
        boolean z25;
        String str25;
        long j12;
        String str26;
        String str27;
        h1.n nVar;
        boolean z26;
        String string;
        long j13;
        h1.o<String> oVar2;
        h1.o<String> oVar3;
        boolean z27;
        h1.o<String> oVar4;
        h1.o<String> oVar5;
        boolean z28;
        h1.o<String> oVar6;
        String str28;
        h1.o<String> oVar7;
        h1.n nVar2;
        boolean z29;
        int i14;
        long j14;
        String str29;
        long j15;
        h1.o<Integer> oVar8;
        h1.o<String> oVar9;
        h1.n nVar3;
        h1.o<String> oVar10;
        h1.n nVar4;
        h1.o<String> oVar11;
        h1.p pVar;
        synchronized (this) {
            j10 = this.Z;
            this.Z = 0L;
        }
        wl.i1 i1Var = this.V;
        wl.k kVar = this.U;
        float f10 = 0.0f;
        if ((750726 & j10) != 0) {
            if ((j10 & 663554) != 0) {
                if (i1Var != null) {
                    oVar11 = i1Var.D1;
                    z11 = i1Var.N0;
                    pVar = i1Var.C1;
                } else {
                    oVar11 = null;
                    pVar = null;
                    z11 = false;
                }
                k0(1, oVar11);
                k0(13, pVar);
                if (oVar11 != null) {
                    str29 = oVar11.f15070b;
                } else {
                    str29 = null;
                }
                if (pVar != null) {
                    f10 = pVar.f15071b;
                }
            } else {
                str29 = null;
                z11 = false;
            }
            if ((j10 & 655492) != 0) {
                if (i1Var != null) {
                    lVar = i1Var.f34576l2;
                    nVar4 = i1Var.E1;
                } else {
                    lVar = null;
                    nVar4 = null;
                }
                l0(2, lVar);
                k0(7, nVar4);
                if (nVar4 != null) {
                    z10 = nVar4.f15069b;
                    if ((j10 & 656384) != 0) {
                        if (i1Var != null) {
                            oVar10 = i1Var.J1;
                        } else {
                            oVar10 = null;
                        }
                        k0(10, oVar10);
                        if (oVar10 != null) {
                            str = oVar10.f15070b;
                            if ((j10 & 659456) != 0) {
                                if (i1Var != null) {
                                    nVar3 = i1Var.V1;
                                } else {
                                    nVar3 = null;
                                }
                                k0(12, nVar3);
                                if (nVar3 != null) {
                                    z12 = nVar3.f15069b;
                                    if ((j10 & 671744) != 0) {
                                        if (i1Var != null) {
                                            oVar9 = i1Var.R1;
                                        } else {
                                            oVar9 = null;
                                        }
                                        k0(14, oVar9);
                                        if (oVar9 != null) {
                                            str2 = oVar9.f15070b;
                                            j15 = j10 & 720896;
                                            if (j15 != 0) {
                                                if (i1Var != null) {
                                                    oVar8 = i1Var.f34553g3;
                                                } else {
                                                    oVar8 = null;
                                                }
                                                k0(16, oVar8);
                                                if (oVar8 != null) {
                                                    num = oVar8.f15070b;
                                                } else {
                                                    num = null;
                                                }
                                                if (num == null) {
                                                    z13 = true;
                                                } else {
                                                    z13 = false;
                                                }
                                                if (j15 != 0) {
                                                    if (z13) {
                                                        j10 = j10 | 8388608 | 33554432;
                                                    } else {
                                                        j10 = j10 | 4194304 | 16777216;
                                                    }
                                                }
                                                if (z13) {
                                                    drawable = j.a.a(this.R.getContext(), R.drawable.ic_arrow_spinner_gray);
                                                } else {
                                                    drawable = j.a.a(this.R.getContext(), R.drawable.ic_arrow_spinner_enabled);
                                                }
                                                str3 = str29;
                                            } else {
                                                str3 = str29;
                                                num = null;
                                                drawable = null;
                                                z13 = false;
                                            }
                                        }
                                    }
                                    str2 = null;
                                    j15 = j10 & 720896;
                                    if (j15 != 0) {
                                    }
                                }
                            }
                            z12 = false;
                            if ((j10 & 671744) != 0) {
                            }
                            str2 = null;
                            j15 = j10 & 720896;
                            if (j15 != 0) {
                            }
                        }
                    }
                    str = null;
                    if ((j10 & 659456) != 0) {
                    }
                    z12 = false;
                    if ((j10 & 671744) != 0) {
                    }
                    str2 = null;
                    j15 = j10 & 720896;
                    if (j15 != 0) {
                    }
                }
            } else {
                lVar = null;
            }
            z10 = false;
            if ((j10 & 656384) != 0) {
            }
            str = null;
            if ((j10 & 659456) != 0) {
            }
            z12 = false;
            if ((j10 & 671744) != 0) {
            }
            str2 = null;
            j15 = j10 & 720896;
            if (j15 != 0) {
            }
        } else {
            num = null;
            drawable = null;
            lVar = null;
            z10 = false;
            str = null;
            z11 = false;
            z12 = false;
            str2 = null;
            z13 = false;
            str3 = null;
        }
        if ((j10 & 822137) != 0) {
            long j16 = j10 & 786433;
            if (j16 != 0) {
                if (kVar != null) {
                    nVar2 = kVar.f34724t;
                } else {
                    nVar2 = null;
                }
                k0(0, nVar2);
                if (nVar2 != null) {
                    z29 = nVar2.f15069b;
                } else {
                    z29 = false;
                }
                if (j16 != 0) {
                    if (z29) {
                        j14 = 2097152;
                    } else {
                        j14 = 1048576;
                    }
                    j10 |= j14;
                }
                View view = this.S;
                if (z29) {
                    i14 = R.color.error_red;
                } else {
                    i14 = R.color.tertiary_gray_350;
                }
                boolean z30 = z29;
                i12 = h1.v.I(view, i14);
                z21 = z30;
            } else {
                z21 = false;
                i12 = 0;
            }
            if ((j10 & 786440) != 0) {
                if (kVar != null) {
                    oVar7 = kVar.f34718f;
                    z22 = z21;
                } else {
                    z22 = z21;
                    oVar7 = null;
                }
                k0(3, oVar7);
                if (oVar7 != null) {
                    str17 = oVar7.f15070b;
                    if ((j10 & 786448) == 0) {
                        if (kVar != null) {
                            oVar6 = kVar.f34717e;
                            str18 = str17;
                        } else {
                            str18 = str17;
                            oVar6 = null;
                        }
                        k0(4, oVar6);
                        if (oVar6 != null) {
                            str28 = oVar6.f15070b;
                        } else {
                            str28 = null;
                        }
                        drawable2 = drawable;
                        i13 = i12;
                        str19 = this.T.getResources().getString(R.string.text_store_inventory_purchase_add_to_cart_title, str28);
                    } else {
                        drawable2 = drawable;
                        str18 = str17;
                        i13 = i12;
                        str19 = null;
                    }
                    j11 = j10 & 819232;
                    if (j11 == 0) {
                        if (kVar != null) {
                            oVar5 = kVar.f34720p;
                        } else {
                            oVar5 = null;
                        }
                        k0(5, oVar5);
                        if (oVar5 != null) {
                            str20 = oVar5.f15070b;
                        } else {
                            str20 = null;
                        }
                        if (str20 != null) {
                            z28 = str20.isEmpty();
                        } else {
                            z28 = false;
                        }
                        z23 = !z28;
                        if (j11 != 0) {
                            if (z23) {
                                j10 |= 134217728;
                            } else {
                                j10 |= 67108864;
                            }
                        }
                    } else {
                        str20 = null;
                        z23 = false;
                    }
                    if ((j10 & 786496) == 0) {
                        if (kVar != null) {
                            oVar4 = kVar.f34716d;
                            str21 = str19;
                        } else {
                            str21 = str19;
                            oVar4 = null;
                        }
                        k0(6, oVar4);
                        if (oVar4 != null) {
                            str22 = oVar4.f15070b;
                            if ((j10 & 786688) != 0) {
                                if (kVar != null) {
                                    oVar3 = kVar.f34722r;
                                    str11 = str22;
                                } else {
                                    str11 = str22;
                                    oVar3 = null;
                                }
                                k0(8, oVar3);
                                if (oVar3 != null) {
                                    str23 = oVar3.f15070b;
                                } else {
                                    str23 = null;
                                }
                                if (str23 != null) {
                                    z27 = str23.isEmpty();
                                } else {
                                    z27 = false;
                                }
                                z24 = !z27;
                            } else {
                                str11 = str22;
                                str23 = null;
                                z24 = false;
                            }
                            if ((j10 & 786944) != 0) {
                                if (kVar != null) {
                                    str24 = str23;
                                    oVar2 = kVar.f34719i;
                                    z25 = z24;
                                } else {
                                    str24 = str23;
                                    z25 = z24;
                                    oVar2 = null;
                                }
                                k0(9, oVar2);
                                if (oVar2 != null) {
                                    str25 = oVar2.f15070b;
                                    j12 = j10 & 788480;
                                    if (j12 == 0) {
                                        if (kVar != null) {
                                            str26 = str25;
                                            nVar = kVar.f34723s;
                                            str27 = str20;
                                        } else {
                                            str26 = str25;
                                            str27 = str20;
                                            nVar = null;
                                        }
                                        k0(11, nVar);
                                        if (nVar != null) {
                                            z26 = nVar.f15069b;
                                        } else {
                                            z26 = false;
                                        }
                                        if (j12 != 0) {
                                            if (z26) {
                                                j13 = 536870912;
                                            } else {
                                                j13 = 268435456;
                                            }
                                            j10 |= j13;
                                        }
                                        if (z26) {
                                            string = null;
                                        } else {
                                            string = this.C.getResources().getString(R.string.text_store_inventory_purchase_add_to_cart_submit_button);
                                        }
                                        str4 = str;
                                        str5 = str2;
                                        i10 = i13;
                                        str6 = str24;
                                        z16 = z25;
                                        str9 = str26;
                                        str12 = str27;
                                        String str30 = string;
                                        z15 = z26;
                                        z14 = z22;
                                        z17 = z23;
                                        str7 = str30;
                                        String str31 = str21;
                                        str10 = str18;
                                        str8 = str31;
                                    } else {
                                        String str32 = str25;
                                        String str33 = str20;
                                        str4 = str;
                                        str5 = str2;
                                        z14 = z22;
                                        i10 = i13;
                                        str6 = str24;
                                        z16 = z25;
                                        str9 = str32;
                                        str12 = str33;
                                        z15 = false;
                                        z17 = z23;
                                        str7 = null;
                                        String str34 = str21;
                                        str10 = str18;
                                        str8 = str34;
                                    }
                                }
                            } else {
                                str24 = str23;
                                z25 = z24;
                            }
                            str25 = null;
                            j12 = j10 & 788480;
                            if (j12 == 0) {
                            }
                        }
                    } else {
                        str21 = str19;
                    }
                    str22 = null;
                    if ((j10 & 786688) != 0) {
                    }
                    if ((j10 & 786944) != 0) {
                    }
                    str25 = null;
                    j12 = j10 & 788480;
                    if (j12 == 0) {
                    }
                }
            } else {
                z22 = z21;
            }
            str17 = null;
            if ((j10 & 786448) == 0) {
            }
            j11 = j10 & 819232;
            if (j11 == 0) {
            }
            if ((j10 & 786496) == 0) {
            }
            str22 = null;
            if ((j10 & 786688) != 0) {
            }
            if ((j10 & 786944) != 0) {
            }
            str25 = null;
            j12 = j10 & 788480;
            if (j12 == 0) {
            }
        } else {
            drawable2 = drawable;
            str4 = str;
            str5 = str2;
            z14 = false;
            z15 = false;
            str6 = null;
            z16 = false;
            i10 = 0;
            str7 = null;
            z17 = false;
            str8 = null;
            str9 = null;
            str10 = null;
            str11 = null;
            str12 = null;
        }
        if ((j10 & 16777216) != 0) {
            str13 = String.valueOf(h1.v.h0(num));
        } else {
            str13 = null;
        }
        if ((j10 & 134217728) != 0) {
            if (kVar != null) {
                oVar = kVar.f34721q;
                str14 = str13;
            } else {
                str14 = str13;
                oVar = null;
            }
            k0(15, oVar);
            if (oVar != null) {
                bool = oVar.f15070b;
            } else {
                bool = null;
            }
            z18 = !h1.v.i0(bool);
        } else {
            str14 = str13;
            z18 = false;
        }
        int i15 = ((j10 & 720896) > 0L ? 1 : ((j10 & 720896) == 0L ? 0 : -1));
        if (i15 != 0) {
            if (z13) {
                str15 = "";
            } else {
                str15 = str14;
            }
        } else {
            str15 = null;
        }
        long j17 = j10 & 819232;
        if (j17 == 0 || !z17) {
            z18 = false;
        }
        if ((j10 & 524288) != 0) {
            str16 = str15;
            i11 = i15;
            lj.b.a(this.Y, this.C);
            TextView textView = this.M;
            StringBuilder sb2 = new StringBuilder();
            z19 = z18;
            z20 = z10;
            sb2.append(this.M.getResources().getString(R.string.text_length_no_colon));
            sb2.append(this.M.getResources().getString(R.string.text_symbol_colon));
            i1.i.c(textView, sb2.toString());
            this.R.setOnClickListener(this.X);
        } else {
            z19 = z18;
            i11 = i15;
            z20 = z10;
            str16 = str15;
        }
        if ((j10 & 788480) != 0) {
            i1.i.c(this.C, str7);
            num2 = null;
            lj.b.w(this.Q, z15, null, null);
        } else {
            num2 = null;
        }
        if ((659456 & j10) != 0) {
            lj.b.w(this.D, z12, num2, num2);
        }
        if ((j10 & 786433) != 0) {
            lj.b.w(this.E, z14, num2, num2);
            this.S.setBackground(new ColorDrawable(i10));
        }
        if ((655364 & j10) != 0) {
            FlagView.b(this.F, lVar, Boolean.TRUE);
            FlagView.b(this.G, lVar, Boolean.FALSE);
        }
        if ((j10 & 786688) != 0) {
            i1.i.c(this.H, str6);
            lj.b.w(this.H, z16, null, null);
        }
        if ((j10 & 663554) != 0) {
            PriceView.g(this.I, Float.valueOf(f10), str3, false, Boolean.valueOf(z11), null, null, false, false);
        }
        if ((j10 & 655492) != 0) {
            PriceView.e(this.I, null, lVar, Boolean.valueOf(z20));
        }
        if ((j10 & 786440) != 0) {
            i1.i.c(this.J, str10);
        }
        if ((j10 & 786496) != 0) {
            lj.b.l(this.K, str11, false, null, false, false, null);
        }
        if ((786464 & j10) != 0) {
            i1.i.c(this.L, str12);
        }
        if (j17 != 0) {
            boolean z31 = z19;
            lj.b.w(this.L, z31, null, null);
            lj.b.w(this.M, z31, null, null);
        }
        if ((656384 & j10) != 0) {
            i1.i.c(this.N, str4);
        }
        if ((671744 & j10) != 0) {
            i1.i.c(this.O, str5);
        }
        if ((j10 & 786944) != 0) {
            i1.i.c(this.P, str9);
        }
        if (i11 != 0) {
            i1.i.b(this.R, drawable2);
            i1.i.c(this.R, str16);
        }
        if ((j10 & 786448) != 0) {
            i1.i.c(this.T, str8);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.Z != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.Z = 524288L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                wl.k kVar = this.U;
                if (kVar != null) {
                    z10 = true;
                }
                if (z10) {
                    kVar.f34726w.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            return;
        }
        wl.k kVar2 = this.U;
        if (kVar2 != null) {
            z10 = true;
        }
        if (z10) {
            kVar2.f34725v.c(an.o1.f1589a);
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
                    this.Z |= 1;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 2;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 4;
                }
                return true;
            case 3:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 8;
                }
                return true;
            case 4:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 16;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 32;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 64;
                }
                return true;
            case 7:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 128;
                }
                return true;
            case 8:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 256;
                }
                return true;
            case 9:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 512;
                }
                return true;
            case 10:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 1024;
                }
                return true;
            case 11:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 2048;
                }
                return true;
            case 12:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 4096;
                }
                return true;
            case 13:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 8192;
                }
                return true;
            case 14:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 16384;
                }
                return true;
            case 15:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 32768;
                }
                return true;
            case 16:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Z |= 65536;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // ij.zi
    public final void n0(wl.i1 i1Var) {
        this.V = i1Var;
        synchronized (this) {
            this.Z |= 131072;
        }
        o(148);
        f0();
    }

    @Override // ij.zi
    public final void o0(wl.k kVar) {
        this.U = kVar;
        synchronized (this) {
            this.Z |= 262144;
        }
        o(207);
        f0();
    }
}
