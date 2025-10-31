package i9;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fastretailing.uqpay.screens.paycard.PaymentCardFragment;
import com.google.zxing.WriterException;
import com.uniqlo.sg.catalogue.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LibPaymentQrViewBindingImpl.java */
/* loaded from: classes.dex */
public final class r2 extends q2 {
    public static final SparseIntArray U;

    @NonNull
    public final View S;
    public long T;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        U = sparseIntArray;
        sparseIntArray.put(R.id.logo_uniqlo_kana, 16);
        sparseIntArray.put(R.id.logo_uniqlo_en, 17);
        sparseIntArray.put(R.id.right_arrow, 18);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r2(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r16, r16, r16, r16, (ImageView) r18[9]);
        Object[] b02 = h1.v.b0(fVar, view, 19, null, U);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[7];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[10];
        ImageView imageView = (ImageView) b02[11];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) b02[0];
        TextView textView = (TextView) b02[13];
        ImageView imageView2 = (ImageView) b02[12];
        TextView textView2 = (TextView) b02[14];
        TextView textView3 = (TextView) b02[8];
        TextView textView4 = (TextView) b02[6];
        ConstraintLayout constraintLayout4 = (ConstraintLayout) b02[5];
        ImageView imageView3 = (ImageView) b02[2];
        ConstraintLayout constraintLayout5 = (ConstraintLayout) b02[1];
        ProgressBar progressBar = (ProgressBar) b02[4];
        TextView textView5 = (TextView) b02[15];
        this.T = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        View view2 = (View) b02[3];
        this.S = view2;
        view2.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.N.setTag(null);
        this.O.setTag(null);
        this.P.setTag(null);
        this.Q.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Code restructure failed: missing block: B:219:0x0433, code lost:
    
        if (r8 != false) goto L284;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x05e5 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0145  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        Drawable drawable;
        Drawable drawable2;
        int i10;
        boolean z10;
        String str;
        boolean z11;
        h1.o<n9.a> oVar;
        String str2;
        String str3;
        int i11;
        int i12;
        boolean z12;
        boolean z13;
        String str4;
        h1.o<String> oVar2;
        h1.o<String> oVar3;
        boolean z14;
        int i13;
        n9.a aVar;
        int i14;
        boolean z15;
        int i15;
        int i16;
        int i17;
        long j11;
        String str5;
        String str6;
        boolean z16;
        boolean z17;
        String str7;
        boolean z18;
        boolean z19;
        boolean z20;
        long j12;
        int i18;
        long j13;
        int i19;
        boolean z21;
        boolean z22;
        boolean z23;
        long j14;
        long j15;
        h1.o<n9.a> oVar4;
        n9.a aVar2;
        String str8;
        boolean z24;
        Boolean bool;
        h1.n nVar;
        h1.o<String> oVar5;
        h1.o<String> oVar6;
        boolean z25;
        long j16;
        h1.o<String> oVar7;
        boolean z26;
        int i20;
        boolean z27;
        String str9;
        int i21;
        boolean z28;
        boolean z29;
        int i22;
        long j17;
        int i23;
        String str10;
        String str11;
        h1.o<String> oVar8;
        long j18;
        String str12;
        int i24;
        long j19;
        int i25;
        Drawable drawable3;
        Drawable drawable4;
        boolean z30;
        long j20;
        boolean z31;
        long j21;
        h1.o<n9.a> oVar9;
        n9.a aVar3;
        h1.o<n9.a> oVar10;
        v9.a aVar4;
        String str13;
        int i26;
        h1.o<s9.a> oVar11;
        s9.a aVar5;
        boolean z32;
        boolean z33;
        long j22;
        Drawable drawable5;
        long j23;
        long j24;
        long j25;
        long j26;
        h1.n nVar2;
        boolean z34;
        long j27;
        int i27;
        int i28;
        h1.o<String> oVar12;
        h1.n nVar3;
        boolean z35;
        long j28;
        h1.n nVar4;
        long j29;
        h1.n nVar5;
        long j30;
        long j31;
        synchronized (this) {
            j10 = this.T;
            this.T = 0L;
        }
        s9.k kVar = this.R;
        if ((4095 & j10) != 0) {
            if ((j10 & 3137) != 0) {
                if (kVar != null) {
                    oVar7 = kVar.T;
                } else {
                    oVar7 = null;
                }
                k0(0, oVar7);
                if (oVar7 != null) {
                    str9 = oVar7.f15070b;
                } else {
                    str9 = null;
                }
                long j32 = j10 & 3073;
                if (j32 != 0) {
                    if (str9 != "") {
                        z27 = true;
                    } else {
                        z27 = false;
                    }
                    if (j32 != 0) {
                        if (z27) {
                            j31 = 536870912;
                        } else {
                            j31 = 268435456;
                        }
                        j10 |= j31;
                    }
                    if (!z27) {
                        i21 = 8;
                        if (str9 != "") {
                            z26 = true;
                        } else {
                            z26 = false;
                        }
                        if ((j10 & 3073) != 0) {
                            if (z26) {
                                j30 = 8192;
                            } else {
                                j30 = 4096;
                            }
                            j10 |= j30;
                        }
                        if ((j10 & 3137) != 0) {
                            if (z26) {
                                j10 |= 137438953472L;
                            } else {
                                j10 |= 68719476736L;
                            }
                        }
                        if ((j10 & 3073) == 0 && !z26) {
                            i20 = 8;
                        } else {
                            i20 = 0;
                        }
                    }
                } else {
                    z27 = false;
                }
                i21 = 0;
                if (str9 != "") {
                }
                if ((j10 & 3073) != 0) {
                }
                if ((j10 & 3137) != 0) {
                }
                if ((j10 & 3073) == 0) {
                }
                i20 = 0;
            } else {
                oVar7 = null;
                z26 = false;
                i20 = 0;
                z27 = false;
                str9 = null;
                i21 = 0;
            }
            long j33 = j10 & 3075;
            if (j33 != 0) {
                if (kVar != null) {
                    nVar5 = kVar.R;
                } else {
                    nVar5 = null;
                }
                k0(1, nVar5);
                if (nVar5 != null) {
                    z28 = nVar5.f15069b;
                } else {
                    z28 = false;
                }
                if (j33 != 0) {
                    if (z28) {
                        j10 |= 8388608;
                    } else {
                        j10 |= 4194304;
                    }
                }
            } else {
                z28 = false;
            }
            if ((j10 & 3108) != 0) {
                if (kVar != null) {
                    nVar4 = kVar.f30614y;
                } else {
                    nVar4 = null;
                }
                k0(2, nVar4);
                if (nVar4 != null) {
                    z29 = nVar4.f15069b;
                } else {
                    z29 = false;
                }
                if ((j10 & 3076) != 0) {
                    if (z29) {
                        j29 = 33554432;
                    } else {
                        j29 = 16777216;
                    }
                    j10 |= j29;
                }
                if ((j10 & 3108) != 0) {
                    if (z29) {
                        j10 |= 34359738368L;
                    } else {
                        j10 |= 17179869184L;
                    }
                }
                if ((j10 & 3076) != 0 && z29) {
                    i22 = 4;
                    j17 = j10 & 3080;
                    if (j17 != 0) {
                        if (kVar != null) {
                            nVar3 = kVar.P;
                        } else {
                            nVar3 = null;
                        }
                        k0(3, nVar3);
                        if (nVar3 != null) {
                            z35 = nVar3.f15069b;
                        } else {
                            z35 = false;
                        }
                        if (j17 != 0) {
                            if (z35) {
                                j28 = 8589934592L;
                            } else {
                                j28 = 4294967296L;
                            }
                            j10 |= j28;
                        }
                        if (z35) {
                            i23 = 4;
                            if ((j10 & 3088) != 0) {
                                if (kVar != null) {
                                    oVar12 = kVar.f30613x;
                                    i28 = 4;
                                } else {
                                    i28 = 4;
                                    oVar12 = null;
                                }
                                k0(i28, oVar12);
                                if (oVar12 != null) {
                                    str10 = oVar12.f15070b;
                                    if ((j10 & 3104) == 0) {
                                        if (kVar != null) {
                                            oVar8 = kVar.K;
                                            i27 = 5;
                                        } else {
                                            i27 = 5;
                                            oVar8 = null;
                                        }
                                        k0(i27, oVar8);
                                        if (oVar8 != null) {
                                            str11 = oVar8.f15070b;
                                        } else {
                                            str11 = null;
                                        }
                                    } else {
                                        str11 = null;
                                        oVar8 = null;
                                    }
                                    j18 = j10 & 3200;
                                    if (j18 == 0) {
                                        if (kVar != null) {
                                            str12 = str10;
                                            nVar2 = kVar.N;
                                        } else {
                                            str12 = str10;
                                            nVar2 = null;
                                        }
                                        oVar2 = oVar8;
                                        k0(7, nVar2);
                                        if (nVar2 != null) {
                                            z34 = nVar2.f15069b;
                                        } else {
                                            z34 = false;
                                        }
                                        if (j18 != 0) {
                                            if (z34) {
                                                j27 = 134217728;
                                            } else {
                                                j27 = 67108864;
                                            }
                                            j10 |= j27;
                                        }
                                        if (z34) {
                                            i24 = 4;
                                            j19 = j10 & 3840;
                                            if (j19 != 0) {
                                                if (kVar != null) {
                                                    i25 = i24;
                                                    oVar11 = kVar.f30605b0;
                                                } else {
                                                    i25 = i24;
                                                    oVar11 = null;
                                                }
                                                oVar3 = oVar7;
                                                k0(8, oVar11);
                                                if (oVar11 != null) {
                                                    aVar5 = oVar11.f15070b;
                                                } else {
                                                    aVar5 = null;
                                                }
                                                if ((j10 & 3328) != 0 && aVar5 == s9.a.MODE_PAY_UNREGISTERED) {
                                                    z32 = true;
                                                } else {
                                                    z32 = false;
                                                }
                                                z31 = z32;
                                                if (aVar5 != s9.a.MODE_PAY_UNREGISTERED) {
                                                    z33 = true;
                                                } else {
                                                    z33 = false;
                                                }
                                                if (j19 != 0) {
                                                    if (z33) {
                                                        j25 = j10 | 32768;
                                                        j26 = 524288;
                                                    } else {
                                                        j25 = j10 | 16384;
                                                        j26 = 262144;
                                                    }
                                                    j10 = j25 | j26;
                                                }
                                                if ((j10 & 3328) != 0) {
                                                    if (z33) {
                                                        j23 = j10 | 2097152;
                                                        j24 = 549755813888L;
                                                    } else {
                                                        j23 = j10 | 1048576;
                                                        j24 = 274877906944L;
                                                    }
                                                    j10 = j23 | j24;
                                                }
                                                if ((j10 & 3328) != 0) {
                                                    if (z33) {
                                                        drawable3 = j.a.a(this.D.getContext(), R.drawable.lib_payment_background_white_rounded_rect);
                                                    } else {
                                                        drawable3 = null;
                                                    }
                                                    if (z33) {
                                                        j22 = j10;
                                                        drawable5 = j.a.a(this.Q.getContext(), R.drawable.lib_payment_ic_logo_uniqlopay_small);
                                                    } else {
                                                        j22 = j10;
                                                        drawable5 = j.a.a(this.Q.getContext(), R.drawable.lib_payment_ic_uqpay_logo_unregistered);
                                                    }
                                                } else {
                                                    j22 = j10;
                                                    drawable3 = null;
                                                    drawable5 = null;
                                                }
                                                j20 = 3584;
                                                z30 = z33;
                                                drawable4 = drawable5;
                                                j10 = j22;
                                            } else {
                                                i25 = i24;
                                                oVar3 = oVar7;
                                                drawable3 = null;
                                                drawable4 = null;
                                                z30 = false;
                                                j20 = 3584;
                                                z31 = false;
                                            }
                                            if ((j10 & j20) != 0) {
                                                if (kVar != null) {
                                                    j21 = j10;
                                                    oVar9 = kVar.f30615z;
                                                } else {
                                                    j21 = j10;
                                                    oVar9 = null;
                                                }
                                                k0(9, oVar9);
                                                if (oVar9 != null) {
                                                    aVar3 = oVar9.f15070b;
                                                } else {
                                                    aVar3 = null;
                                                }
                                                if (aVar3 != null) {
                                                    str13 = aVar3.a();
                                                    oVar10 = oVar9;
                                                    aVar4 = aVar3.f24304f;
                                                } else {
                                                    oVar10 = oVar9;
                                                    aVar4 = null;
                                                    str13 = null;
                                                }
                                                if (aVar4 != null) {
                                                    i26 = aVar4.getImageRes();
                                                } else {
                                                    i26 = 0;
                                                }
                                                boolean z36 = z27;
                                                i10 = i26;
                                                int i29 = i20;
                                                aVar = aVar3;
                                                j10 = j21;
                                                oVar = oVar10;
                                                i12 = i22;
                                                str2 = str12;
                                                z11 = z36;
                                                z10 = z26;
                                                i14 = i23;
                                                z15 = z28;
                                                i15 = i29;
                                                Drawable drawable6 = drawable3;
                                                drawable = drawable4;
                                                str3 = str13;
                                                i11 = i25;
                                                str = str11;
                                                z14 = z29;
                                                i13 = i21;
                                                z12 = z30;
                                                z13 = z31;
                                                str4 = str9;
                                                drawable2 = drawable6;
                                            } else {
                                                oVar = null;
                                                i12 = i22;
                                                z10 = z26;
                                                i14 = i23;
                                                z15 = z28;
                                                i15 = i20;
                                                aVar = null;
                                                j10 = j10;
                                                Drawable drawable7 = drawable3;
                                                drawable = drawable4;
                                                str3 = null;
                                                i11 = i25;
                                                str = str11;
                                                z14 = z29;
                                                i13 = i21;
                                                z12 = z30;
                                                z13 = z31;
                                                str4 = str9;
                                                drawable2 = drawable7;
                                                String str14 = str12;
                                                z11 = z27;
                                                i10 = 0;
                                                str2 = str14;
                                            }
                                        }
                                    } else {
                                        str12 = str10;
                                        oVar2 = oVar8;
                                    }
                                    i24 = 0;
                                    j19 = j10 & 3840;
                                    if (j19 != 0) {
                                    }
                                    if ((j10 & j20) != 0) {
                                    }
                                }
                            }
                            str10 = null;
                            if ((j10 & 3104) == 0) {
                            }
                            j18 = j10 & 3200;
                            if (j18 == 0) {
                            }
                            i24 = 0;
                            j19 = j10 & 3840;
                            if (j19 != 0) {
                            }
                            if ((j10 & j20) != 0) {
                            }
                        }
                    }
                    i23 = 0;
                    if ((j10 & 3088) != 0) {
                    }
                    str10 = null;
                    if ((j10 & 3104) == 0) {
                    }
                    j18 = j10 & 3200;
                    if (j18 == 0) {
                    }
                    i24 = 0;
                    j19 = j10 & 3840;
                    if (j19 != 0) {
                    }
                    if ((j10 & j20) != 0) {
                    }
                }
            } else {
                z29 = false;
            }
            i22 = 0;
            j17 = j10 & 3080;
            if (j17 != 0) {
            }
            i23 = 0;
            if ((j10 & 3088) != 0) {
            }
            str10 = null;
            if ((j10 & 3104) == 0) {
            }
            j18 = j10 & 3200;
            if (j18 == 0) {
            }
            i24 = 0;
            j19 = j10 & 3840;
            if (j19 != 0) {
            }
            if ((j10 & j20) != 0) {
            }
        } else {
            drawable = null;
            drawable2 = null;
            i10 = 0;
            z10 = false;
            str = null;
            z11 = false;
            oVar = null;
            str2 = null;
            str3 = null;
            i11 = 0;
            i12 = 0;
            z12 = false;
            z13 = false;
            str4 = null;
            oVar2 = null;
            oVar3 = null;
            z14 = false;
            i13 = 0;
            aVar = null;
            i14 = 0;
            z15 = false;
            i15 = 0;
        }
        if ((j10 & 4194304) != 0) {
            if (kVar != null) {
                i16 = i15;
                oVar6 = kVar.T;
                i17 = i13;
            } else {
                i16 = i15;
                i17 = i13;
                oVar6 = oVar3;
            }
            k0(0, oVar6);
            if (oVar6 != null) {
                str5 = oVar6.f15070b;
            } else {
                str5 = str4;
            }
            if (str5 != "") {
                z25 = true;
            } else {
                z25 = false;
            }
            z11 = z25;
            j11 = 0;
            if ((j10 & 3073) != 0) {
                if (z11) {
                    j16 = 536870912;
                } else {
                    j16 = 268435456;
                }
                j10 |= j16;
            }
        } else {
            i16 = i15;
            i17 = i13;
            j11 = 0;
            str5 = str4;
        }
        if ((j10 & 17179869184L) != j11) {
            if (kVar != null) {
                oVar5 = kVar.K;
                str6 = str5;
            } else {
                str6 = str5;
                oVar5 = oVar2;
            }
            k0(5, oVar5);
            if (oVar5 != null) {
                str = oVar5.f15070b;
            }
            z16 = TextUtils.isEmpty(str);
        } else {
            str6 = str5;
            z16 = false;
        }
        String str15 = str;
        if ((j10 & 137438953472L) != 0) {
            if (kVar != null) {
                z17 = z16;
                nVar = kVar.f30611v;
            } else {
                z17 = z16;
                nVar = null;
            }
            str7 = str15;
            k0(6, nVar);
            if (nVar != null) {
                z18 = nVar.f15069b;
                if ((j10 & 557056) == 0) {
                    if (kVar != null) {
                        oVar4 = kVar.f30615z;
                    } else {
                        oVar4 = oVar;
                    }
                    k0(9, oVar4);
                    if (oVar4 != null) {
                        aVar2 = oVar4.f15070b;
                    } else {
                        aVar2 = aVar;
                    }
                    if ((j10 & 524288) != 0) {
                        if (aVar2 != null) {
                            bool = aVar2.f24306p;
                        } else {
                            bool = null;
                        }
                        z20 = !h1.v.i0(bool);
                    } else {
                        z20 = false;
                    }
                    if ((j10 & 32768) != 0) {
                        if (aVar2 != null) {
                            str8 = aVar2.a();
                        } else {
                            str8 = null;
                        }
                        if (str8 != null) {
                            z24 = str8.isEmpty();
                        } else {
                            z24 = false;
                        }
                        z19 = !z24;
                    } else {
                        z19 = false;
                    }
                } else {
                    z19 = false;
                    z20 = false;
                }
                if ((j10 & 3840) == 0) {
                    if (!z12) {
                        z19 = false;
                    }
                } else {
                    z19 = false;
                }
                z20 = false;
                j12 = j10 & 3075;
                if (j12 != 0) {
                    if (z15) {
                        z11 = true;
                    }
                    if (j12 != 0) {
                        if (z11) {
                            j15 = 131072;
                        } else {
                            j15 = 65536;
                        }
                        j10 |= j15;
                    }
                    if (!z11) {
                        i18 = 8;
                        if ((j10 & 3108) != 0) {
                            if (z14) {
                                z17 = true;
                            }
                        } else {
                            z17 = false;
                        }
                        boolean z37 = z18;
                        boolean z38 = z17;
                        j13 = j10 & 3137;
                        if (j13 != 0) {
                            if (z10) {
                                z23 = z37;
                            } else {
                                z23 = false;
                            }
                            if (j13 != 0) {
                                if (z23) {
                                    j14 = 2147483648L;
                                } else {
                                    j14 = 1073741824;
                                }
                                j10 |= j14;
                            }
                            if (!z23) {
                                i19 = 8;
                                if ((j10 & 3075) == 0) {
                                    z21 = z14;
                                    this.C.setVisibility(i18);
                                } else {
                                    z21 = z14;
                                }
                                if ((j10 & 3328) != 0) {
                                    this.D.setBackground(drawable2);
                                    l9.c.a(this.E, z12, null, null);
                                    l9.c.a(this.P, z13, null, null);
                                    this.Q.setImageDrawable(drawable);
                                }
                                if ((j10 & 3137) != 0) {
                                    this.D.setVisibility(i19);
                                }
                                if ((3584 & j10) != 0) {
                                    ImageView imageView = this.E;
                                    int i30 = PaymentCardFragment.f8288q0;
                                    Intrinsics.checkNotNullParameter(imageView, "<this>");
                                    if (i10 != 0) {
                                        imageView.setImageResource(i10);
                                    }
                                    i1.i.c(this.I, str3);
                                }
                                if ((3080 & j10) != 0) {
                                    this.F.setVisibility(i14);
                                }
                                if ((j10 & 3840) != 0) {
                                    l9.c.a(this.G, z20, null, null);
                                    l9.c.a(this.H, z20, null, null);
                                    l9.c.a(this.I, z19, null, null);
                                }
                                if ((2048 & j10) == 0) {
                                    this.I.setTypeface(Typeface.defaultFromStyle(0));
                                    z22 = true;
                                    this.P.setTypeface(Typeface.defaultFromStyle(1));
                                } else {
                                    z22 = true;
                                }
                                if ((j10 & 3073) != 0) {
                                    i1.i.c(this.J, str6);
                                    this.J.setVisibility(i17);
                                    this.Q.setVisibility(i16);
                                }
                                if ((j10 & 3108) != 0) {
                                    l9.c.a(this.S, z38, null, null);
                                }
                                if ((3088 & j10) != 0) {
                                    PaymentCardFragment.w0(this.K, str2);
                                }
                                if ((3200 & j10) != 0) {
                                    int i31 = i11;
                                    this.L.setVisibility(i31);
                                    this.N.setVisibility(i31);
                                }
                                if ((j10 & 3076) != 0) {
                                    this.M.setVisibility(i12);
                                    l9.c.a(this.O, z21, null, null);
                                }
                                if ((j10 & 3104) == 0) {
                                    ImageView imageView2 = this.M;
                                    int i32 = PaymentCardFragment.f8288q0;
                                    Intrinsics.checkNotNullParameter(imageView2, "<this>");
                                    String data = str7;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    vt.a.f33658a.a(a0.a.k("setQRImage : ", data), new Object[0]);
                                    if (data.length() != 0) {
                                        z22 = false;
                                    }
                                    if (!z22) {
                                        try {
                                            HashMap hashMap = new HashMap();
                                            hashMap.put(sh.d.MARGIN, 0);
                                            imageView2.setImageBitmap(ui.b.a(data, sh.a.QR_CODE, (int) y9.c.b(104), (int) y9.c.b(104), hashMap));
                                            return;
                                        } catch (WriterException e10) {
                                            throw new AndroidRuntimeException("Barcode Error.", e10);
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        i19 = 0;
                        if ((j10 & 3075) == 0) {
                        }
                        if ((j10 & 3328) != 0) {
                        }
                        if ((j10 & 3137) != 0) {
                        }
                        if ((3584 & j10) != 0) {
                        }
                        if ((3080 & j10) != 0) {
                        }
                        if ((j10 & 3840) != 0) {
                        }
                        if ((2048 & j10) == 0) {
                        }
                        if ((j10 & 3073) != 0) {
                        }
                        if ((j10 & 3108) != 0) {
                        }
                        if ((3088 & j10) != 0) {
                        }
                        if ((3200 & j10) != 0) {
                        }
                        if ((j10 & 3076) != 0) {
                        }
                        if ((j10 & 3104) == 0) {
                        }
                    }
                }
                i18 = 0;
                if ((j10 & 3108) != 0) {
                }
                boolean z372 = z18;
                boolean z382 = z17;
                j13 = j10 & 3137;
                if (j13 != 0) {
                }
                i19 = 0;
                if ((j10 & 3075) == 0) {
                }
                if ((j10 & 3328) != 0) {
                }
                if ((j10 & 3137) != 0) {
                }
                if ((3584 & j10) != 0) {
                }
                if ((3080 & j10) != 0) {
                }
                if ((j10 & 3840) != 0) {
                }
                if ((2048 & j10) == 0) {
                }
                if ((j10 & 3073) != 0) {
                }
                if ((j10 & 3108) != 0) {
                }
                if ((3088 & j10) != 0) {
                }
                if ((3200 & j10) != 0) {
                }
                if ((j10 & 3076) != 0) {
                }
                if ((j10 & 3104) == 0) {
                }
            }
        } else {
            z17 = z16;
            str7 = str15;
        }
        z18 = false;
        if ((j10 & 557056) == 0) {
        }
        if ((j10 & 3840) == 0) {
        }
        z20 = false;
        j12 = j10 & 3075;
        if (j12 != 0) {
        }
        i18 = 0;
        if ((j10 & 3108) != 0) {
        }
        boolean z3722 = z18;
        boolean z3822 = z17;
        j13 = j10 & 3137;
        if (j13 != 0) {
        }
        i19 = 0;
        if ((j10 & 3075) == 0) {
        }
        if ((j10 & 3328) != 0) {
        }
        if ((j10 & 3137) != 0) {
        }
        if ((3584 & j10) != 0) {
        }
        if ((3080 & j10) != 0) {
        }
        if ((j10 & 3840) != 0) {
        }
        if ((2048 & j10) == 0) {
        }
        if ((j10 & 3073) != 0) {
        }
        if ((j10 & 3108) != 0) {
        }
        if ((3088 & j10) != 0) {
        }
        if ((3200 & j10) != 0) {
        }
        if ((j10 & 3076) != 0) {
        }
        if ((j10 & 3104) == 0) {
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

    @Override // i9.q2
    public final void n0(s9.k kVar) {
        this.R = kVar;
        synchronized (this) {
            this.T |= 1024;
        }
        o(211);
        f0();
    }
}
