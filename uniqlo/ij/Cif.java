package ij;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellStoreBindingImpl.java */
/* renamed from: ij.if, reason: invalid class name */
/* loaded from: classes2.dex */
public final class Cif extends hf implements c.a {
    public static final SparseIntArray X;

    @NonNull
    public final ConstraintLayout Q;

    @NonNull
    public final ConstraintLayout R;
    public final mj.c S;
    public final mj.c T;
    public final mj.c U;
    public final mj.c V;
    public long W;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        X = sparseIntArray;
        sparseIntArray.put(R.id.divider, 12);
        sparseIntArray.put(R.id.linearLayout, 13);
        sparseIntArray.put(R.id.tooltipLayout, 14);
        sparseIntArray.put(R.id.tooltipText, 15);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Cif(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r9, r10, r17, r18);
        Object[] b02 = h1.v.b0(fVar, view, 16, null, X);
        ImageView imageView = (ImageView) b02[10];
        TextView textView = (TextView) b02[2];
        TextView textView2 = (TextView) b02[3];
        ImageView imageView2 = (ImageView) b02[5];
        TextView textView3 = (TextView) b02[6];
        Button button = (Button) b02[7];
        ProgressBar progressBar = (ProgressBar) b02[11];
        Button button2 = (Button) b02[8];
        TextView textView4 = (TextView) b02[1];
        TextView textView5 = (TextView) b02[4];
        this.W = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.Q = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[9];
        this.R = constraintLayout2;
        constraintLayout2.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.S = new mj.c(this, 4);
        this.T = new mj.c(this, 1);
        this.U = new mj.c(this, 2);
        this.V = new mj.c(this, 3);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x044b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0474 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x047e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:273:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x01fa  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        long j11;
        boolean z10;
        Integer num;
        String str;
        String str2;
        boolean z11;
        Integer num2;
        Integer num3;
        boolean z12;
        boolean z13;
        List<gk.q> list;
        gk.x xVar;
        boolean z14;
        boolean z15;
        boolean z16;
        int i10;
        String str3;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        h1.n nVar;
        long j12;
        boolean z22;
        boolean z23;
        float f10;
        long j13;
        boolean z24;
        float f11;
        boolean z25;
        gk.x xVar2;
        String str4;
        boolean z26;
        String str5;
        boolean z27;
        boolean z28;
        boolean z29;
        boolean z30;
        boolean z31;
        String str6;
        String str7;
        boolean z32;
        boolean z33;
        String str8;
        String str9;
        String str10;
        boolean z34;
        boolean z35;
        boolean z36;
        boolean z37;
        long j14;
        boolean z38;
        long j15;
        long j16;
        boolean z39;
        boolean z40;
        long j17;
        long j18;
        boolean z41;
        boolean z42;
        Integer num4;
        long j19;
        long j20;
        h1.n nVar2;
        long j21;
        boolean z43;
        boolean z44;
        boolean z45;
        h1.n nVar3;
        boolean z46;
        boolean z47;
        long j22;
        String str11;
        Integer num5;
        long j23;
        int i11;
        int i12;
        h1.o<String> oVar;
        String str12;
        h1.n nVar4;
        boolean z48;
        Integer num6;
        Integer num7;
        List<gk.q> list2;
        gk.x xVar3;
        Integer num8;
        boolean z49;
        int i13;
        String str13;
        Boolean bool;
        gk.b0 b0Var;
        boolean z50;
        long j24;
        synchronized (this) {
            j10 = this.W;
            this.W = 0L;
        }
        qm.g gVar = this.M;
        pm.l0 l0Var = this.N;
        Boolean bool2 = this.P;
        Boolean bool3 = this.O;
        if ((223 & j10) != 0) {
            long j25 = j10 & 136;
            if (j25 != 0) {
                if (gVar != null) {
                    xVar3 = gVar.f28573g;
                    str2 = gVar.f28567a;
                    z11 = gVar.f28574i;
                    b0Var = gVar.f28568b;
                    list2 = gVar.f28569c;
                } else {
                    str2 = null;
                    z11 = false;
                    b0Var = null;
                    list2 = null;
                    xVar3 = null;
                }
                if (j25 != 0) {
                    if (z11) {
                        j10 |= 8388608;
                    } else {
                        j10 |= 4194304;
                    }
                }
                if (xVar3 != null) {
                    num6 = xVar3.getStockTextResId();
                    num8 = xVar3.getStockImageResId();
                } else {
                    num6 = null;
                    num8 = null;
                }
                boolean isEmpty = TextUtils.isEmpty(str2);
                if (list2 != null) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if ((j10 & 136) != 0) {
                    if (z14) {
                        j10 |= 8192;
                    } else {
                        j10 |= 4096;
                    }
                }
                if (b0Var != null) {
                    num7 = b0Var.getLabel();
                } else {
                    num7 = null;
                }
                if (num6 != null) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z49 = !isEmpty;
                if (num7 == null) {
                    z50 = true;
                } else {
                    z50 = false;
                }
                if (num7 != null) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if ((j10 & 136) != 0) {
                    if (z15) {
                        j10 |= 33554432;
                    } else {
                        j10 |= 16777216;
                    }
                }
                if ((j10 & 136) != 0) {
                    if (z50) {
                        j24 = 32768;
                    } else {
                        j24 = 16384;
                    }
                    j10 |= j24;
                }
                if ((j10 & 136) != 0) {
                    if (z16) {
                        j10 |= 131072;
                    } else {
                        j10 |= 65536;
                    }
                }
                if (z50) {
                    i13 = 8;
                } else {
                    i13 = 0;
                }
            } else {
                num6 = null;
                str2 = null;
                z11 = false;
                num7 = null;
                list2 = null;
                xVar3 = null;
                num8 = null;
                z49 = false;
                z14 = false;
                z15 = false;
                i13 = 0;
                z16 = false;
            }
            long j26 = j10 & 220;
            if (j26 != 0) {
                if (gVar != null && gVar.f28573g != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (j26 != 0) {
                    if (z12) {
                        j10 |= 512;
                    } else {
                        j10 |= 256;
                    }
                }
            } else {
                z12 = false;
            }
            long j27 = j10 & 152;
            if (j27 != 0) {
                if (gVar != null) {
                    bool = gVar.f28575j;
                } else {
                    bool = null;
                }
                z10 = h1.v.i0(bool);
                if (j27 != 0) {
                    if (z10) {
                        j10 |= 34359738368L;
                    } else {
                        j10 |= 17179869184L;
                    }
                }
            } else {
                z10 = false;
            }
            j11 = 0;
            if ((j10 & 155) != 0 && gVar != null) {
                str13 = gVar.f28576k;
            } else {
                str13 = null;
            }
            i10 = i13;
            Integer num9 = num6;
            str = str13;
            num = num8;
            list = list2;
            num3 = num7;
            num2 = num9;
            boolean z51 = z49;
            xVar = xVar3;
            z13 = z51;
        } else {
            j11 = 0;
            z10 = false;
            num = null;
            str = null;
            str2 = null;
            z11 = false;
            num2 = null;
            num3 = null;
            z12 = false;
            z13 = false;
            list = null;
            xVar = null;
            z14 = false;
            z15 = false;
            z16 = false;
            i10 = 0;
        }
        long j28 = j10 & 155;
        if (j28 != j11) {
            if (l0Var != null) {
                z17 = z13;
                oVar = l0Var.f27682y0;
                str3 = str2;
                i12 = 0;
            } else {
                z17 = z13;
                str3 = str2;
                i12 = 0;
                oVar = null;
            }
            k0(i12, oVar);
            if (oVar != null) {
                str12 = oVar.f15070b;
            } else {
                str12 = null;
            }
            if (str12 == str) {
                z19 = true;
            } else {
                z19 = false;
            }
            if (j28 != j11) {
                if (z19) {
                    j10 |= 2097152;
                } else {
                    j10 |= 1048576;
                }
            }
            if ((j10 & 146) != 0) {
                if (l0Var != null) {
                    nVar4 = l0Var.f27684z0;
                } else {
                    nVar4 = null;
                }
                k0(1, nVar4);
                if (nVar4 != null) {
                    z48 = nVar4.f15069b;
                } else {
                    z48 = false;
                }
                nVar = nVar4;
                z20 = z48;
                z21 = !z48;
                j12 = j10 & 160;
                if (j12 == 0) {
                    z22 = h1.v.i0(bool2);
                    if (j12 != 0) {
                        if (z22) {
                            j10 |= 536870912;
                        } else {
                            j10 |= 268435456;
                        }
                    }
                    long j29 = j10;
                    Resources resources = this.Q.getResources();
                    if (z22) {
                        i11 = R.dimen.no_spacer;
                    } else {
                        i11 = R.dimen.l_spacing;
                    }
                    z23 = z20;
                    f10 = resources.getDimension(i11);
                    j10 = j29;
                } else {
                    z22 = false;
                    z23 = z20;
                    f10 = 0.0f;
                }
                j13 = j10 & 224;
                if (j13 == 0) {
                    z24 = h1.v.i0(bool3);
                    if (j13 != 0) {
                        if (z24) {
                            j10 |= 8589934592L;
                        } else {
                            j10 |= 4294967296L;
                        }
                    }
                } else {
                    z24 = false;
                }
                if ((j10 & 8389120) == 0) {
                    long j30 = j10 & 512;
                    if (j30 != 0) {
                        if (gVar != null) {
                            z25 = z21;
                            xVar2 = gVar.f28573g;
                            f11 = f10;
                        } else {
                            z25 = z21;
                            f11 = f10;
                            xVar2 = xVar;
                        }
                        if (xVar2 == gk.x.LOW_STOCK) {
                            z47 = true;
                        } else {
                            z47 = false;
                        }
                        if (j30 != 0) {
                            if (z47) {
                                j23 = 524288;
                            } else {
                                j23 = 262144;
                            }
                            j10 |= j23;
                        }
                    } else {
                        f11 = f10;
                        z25 = z21;
                        xVar2 = xVar;
                        z47 = false;
                    }
                    if ((j10 & 8388608) != 0) {
                        if (gVar != null) {
                            j22 = j10;
                            num5 = gVar.f28572f;
                            str11 = gVar.f28571e;
                        } else {
                            j22 = j10;
                            str11 = null;
                            num5 = null;
                        }
                        z26 = z47;
                        str4 = this.f15082e.getContext().getString(h1.v.h0(num5), str11);
                        j10 = j22;
                        xVar2 = xVar2;
                    } else {
                        z26 = z47;
                        str4 = null;
                    }
                } else {
                    f11 = f10;
                    z25 = z21;
                    xVar2 = xVar;
                    str4 = null;
                    z26 = false;
                }
                if ((j10 & 34361835520L) == 0) {
                    if ((j10 & 34359738368L) != 0 && l0Var != null) {
                        z44 = l0Var.f27677w.a0();
                    } else {
                        z44 = false;
                    }
                    if ((j10 & 2097152) != 0) {
                        if (l0Var != null) {
                            str5 = str4;
                            nVar3 = l0Var.f27684z0;
                            z45 = z44;
                        } else {
                            str5 = str4;
                            z45 = z44;
                            nVar3 = nVar;
                        }
                        k0(1, nVar3);
                        if (nVar3 != null) {
                            z46 = nVar3.f15069b;
                        } else {
                            z46 = z23;
                        }
                        if (z46) {
                            z28 = z45;
                            z27 = true;
                        }
                    } else {
                        str5 = str4;
                        z45 = z44;
                    }
                    z28 = z45;
                    z27 = false;
                } else {
                    str5 = str4;
                    z27 = false;
                    z28 = false;
                }
                if ((j10 & 8192) == 0) {
                    if (list != null) {
                        z43 = list.isEmpty();
                    } else {
                        z43 = false;
                    }
                    z29 = true;
                    z30 = !z43;
                } else {
                    z29 = true;
                    z30 = false;
                }
                if ((j10 & 33554432) == 0) {
                    z31 = z27;
                    str6 = this.f15082e.getContext().getString(h1.v.h0(num2));
                } else {
                    z31 = z27;
                    str6 = null;
                }
                if ((j10 & 131072) == 0) {
                    str7 = this.f15082e.getContext().getString(h1.v.h0(num3));
                } else {
                    str7 = null;
                }
                if ((j10 & 136) == 0) {
                    if (!z14) {
                        z30 = false;
                    }
                    if (!z16) {
                        str7 = "";
                    }
                    if (!z11) {
                        str5 = "";
                    }
                    if (!z15) {
                        str6 = "";
                    }
                    str10 = str6;
                    z33 = z30;
                    String str14 = str5;
                    z32 = z28;
                    str8 = str7;
                    str9 = str14;
                } else {
                    z32 = z28;
                    z33 = false;
                    str8 = null;
                    str9 = null;
                    str10 = null;
                }
                if ((j10 & 155) == 0 && z19) {
                    z34 = z31;
                } else {
                    z34 = false;
                }
                if ((j10 & 152) == 0) {
                    if (!z10) {
                        z32 = false;
                    }
                    z35 = z32;
                } else {
                    z35 = false;
                }
                if ((j10 & 262144) == 0) {
                    z36 = z34;
                    if (xVar2 == gk.x.IN_STOCK) {
                        z37 = z29;
                        if ((j10 & 512) != 0) {
                            if (!z26) {
                                z29 = z37;
                            }
                        } else {
                            z29 = false;
                        }
                        j14 = j10 & 220;
                        if (j14 != 0) {
                            if (!z12) {
                                z29 = false;
                            }
                            if (j14 != 0) {
                                if (z29) {
                                    j21 = 2048;
                                } else {
                                    j21 = 1024;
                                }
                                j10 |= j21;
                            }
                        } else {
                            z29 = false;
                        }
                        if ((j10 & 2048) != 0) {
                            if (l0Var != null) {
                                nVar2 = l0Var.G0;
                            } else {
                                nVar2 = null;
                            }
                            k0(2, nVar2);
                            if (nVar2 != null) {
                                z38 = nVar2.f15069b;
                                j15 = j10 & 220;
                                if (j15 == 0) {
                                    if (!z29) {
                                        z38 = false;
                                    }
                                    if (j15 != 0) {
                                        if (z38) {
                                            j20 = 2147483648L;
                                        } else {
                                            j20 = 1073741824;
                                        }
                                        j10 |= j20;
                                    }
                                } else {
                                    z38 = false;
                                }
                                if ((j10 & 2147483648L) != 0) {
                                    z24 = h1.v.i0(bool3);
                                    if ((j10 & 224) != 0) {
                                        if (z24) {
                                            j10 |= 8589934592L;
                                        } else {
                                            j10 |= 4294967296L;
                                        }
                                    }
                                }
                                j16 = j10 & 220;
                                if (j16 == 0) {
                                    if (z38) {
                                        z39 = z24;
                                    } else {
                                        z39 = false;
                                    }
                                    if (j16 != 0) {
                                        if (z39) {
                                            j19 = 134217728;
                                        } else {
                                            j19 = 67108864;
                                        }
                                        j10 |= j19;
                                    }
                                } else {
                                    z39 = false;
                                }
                                if ((j10 & 134217728) == 0 && l0Var != null) {
                                    z40 = l0Var.f27677w.F0();
                                } else {
                                    z40 = false;
                                }
                                if ((j10 & 8589934592L) != 0) {
                                    z22 = h1.v.i0(bool2);
                                    if ((j10 & 160) != 0) {
                                        if (z22) {
                                            j10 |= 536870912;
                                        } else {
                                            j10 |= 268435456;
                                        }
                                    }
                                }
                                j17 = j10 & 220;
                                if (j17 != 0 || !z39) {
                                    z40 = false;
                                }
                                j18 = j10 & 224;
                                if (j18 == 0 && z24) {
                                    z41 = z22;
                                } else {
                                    z41 = false;
                                }
                                if ((j10 & 128) == 0) {
                                    z42 = z40;
                                    this.C.setOnClickListener(this.S);
                                    this.Q.setOnClickListener(this.T);
                                    this.H.setOnClickListener(this.U);
                                    this.J.setOnClickListener(this.V);
                                } else {
                                    z42 = z40;
                                }
                                if ((j10 & 136) != 0) {
                                    i1.i.c(this.D, str9);
                                    lj.b.w(this.D, z11, null, null);
                                    lj.b.w(this.E, z33, null, null);
                                    lj.b.f(this.F, num);
                                    lj.b.w(this.F, z12, null, null);
                                    i1.i.c(this.G, str10);
                                    lj.b.w(this.G, z12, null, null);
                                    i1.i.c(this.K, str3);
                                    lj.b.w(this.K, z17, null, null);
                                    i1.i.c(this.L, str8);
                                    this.L.setVisibility(i10);
                                }
                                if ((j10 & 160) != 0) {
                                    i1.j.c(this.Q, f11);
                                }
                                if (j18 != 0) {
                                    lj.b.w(this.R, z41, null, null);
                                }
                                if ((j10 & 146) != 0) {
                                    boolean z52 = z25;
                                    this.H.setEnabled(z52);
                                    this.J.setEnabled(z52);
                                }
                                if ((j10 & 152) == 0) {
                                    num4 = null;
                                    lj.b.w(this.H, z35, null, null);
                                } else {
                                    num4 = null;
                                }
                                if ((j10 & 155) != 0) {
                                    lj.b.w(this.I, z36, num4, num4);
                                }
                                if (j17 == 0) {
                                    lj.b.w(this.J, z42, num4, num4);
                                    return;
                                }
                                return;
                            }
                        }
                        z38 = false;
                        j15 = j10 & 220;
                        if (j15 == 0) {
                        }
                        if ((j10 & 2147483648L) != 0) {
                        }
                        j16 = j10 & 220;
                        if (j16 == 0) {
                        }
                        if ((j10 & 134217728) == 0) {
                        }
                        z40 = false;
                        if ((j10 & 8589934592L) != 0) {
                        }
                        j17 = j10 & 220;
                        if (j17 != 0) {
                        }
                        z40 = false;
                        j18 = j10 & 224;
                        if (j18 == 0) {
                        }
                        z41 = false;
                        if ((j10 & 128) == 0) {
                        }
                        if ((j10 & 136) != 0) {
                        }
                        if ((j10 & 160) != 0) {
                        }
                        if (j18 != 0) {
                        }
                        if ((j10 & 146) != 0) {
                        }
                        if ((j10 & 152) == 0) {
                        }
                        if ((j10 & 155) != 0) {
                        }
                        if (j17 == 0) {
                        }
                    }
                } else {
                    z36 = z34;
                }
                z37 = false;
                if ((j10 & 512) != 0) {
                }
                j14 = j10 & 220;
                if (j14 != 0) {
                }
                if ((j10 & 2048) != 0) {
                }
                z38 = false;
                j15 = j10 & 220;
                if (j15 == 0) {
                }
                if ((j10 & 2147483648L) != 0) {
                }
                j16 = j10 & 220;
                if (j16 == 0) {
                }
                if ((j10 & 134217728) == 0) {
                }
                z40 = false;
                if ((j10 & 8589934592L) != 0) {
                }
                j17 = j10 & 220;
                if (j17 != 0) {
                }
                z40 = false;
                j18 = j10 & 224;
                if (j18 == 0) {
                }
                z41 = false;
                if ((j10 & 128) == 0) {
                }
                if ((j10 & 136) != 0) {
                }
                if ((j10 & 160) != 0) {
                }
                if (j18 != 0) {
                }
                if ((j10 & 146) != 0) {
                }
                if ((j10 & 152) == 0) {
                }
                if ((j10 & 155) != 0) {
                }
                if (j17 == 0) {
                }
            } else {
                z18 = z19;
            }
        } else {
            str3 = str2;
            z17 = z13;
            z18 = false;
        }
        z19 = z18;
        z20 = false;
        z21 = false;
        nVar = null;
        j12 = j10 & 160;
        if (j12 == 0) {
        }
        j13 = j10 & 224;
        if (j13 == 0) {
        }
        if ((j10 & 8389120) == 0) {
        }
        if ((j10 & 34361835520L) == 0) {
        }
        if ((j10 & 8192) == 0) {
        }
        if ((j10 & 33554432) == 0) {
        }
        if ((j10 & 131072) == 0) {
        }
        if ((j10 & 136) == 0) {
        }
        if ((j10 & 155) == 0) {
        }
        z34 = false;
        if ((j10 & 152) == 0) {
        }
        if ((j10 & 262144) == 0) {
        }
        z37 = false;
        if ((j10 & 512) != 0) {
        }
        j14 = j10 & 220;
        if (j14 != 0) {
        }
        if ((j10 & 2048) != 0) {
        }
        z38 = false;
        j15 = j10 & 220;
        if (j15 == 0) {
        }
        if ((j10 & 2147483648L) != 0) {
        }
        j16 = j10 & 220;
        if (j16 == 0) {
        }
        if ((j10 & 134217728) == 0) {
        }
        z40 = false;
        if ((j10 & 8589934592L) != 0) {
        }
        j17 = j10 & 220;
        if (j17 != 0) {
        }
        z40 = false;
        j18 = j10 & 224;
        if (j18 == 0) {
        }
        z41 = false;
        if ((j10 & 128) == 0) {
        }
        if ((j10 & 136) != 0) {
        }
        if ((j10 & 160) != 0) {
        }
        if (j18 != 0) {
        }
        if ((j10 & 146) != 0) {
        }
        if ((j10 & 152) == 0) {
        }
        if ((j10 & 155) != 0) {
        }
        if (j17 == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.W != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.W = 128L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        List<qm.g> F;
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        pm.l0 l0Var = this.N;
                        if (l0Var != null) {
                            z10 = true;
                        }
                        if (z10) {
                            l0Var.f27664p.L1();
                            l0Var.I0.c(an.o1.f1589a);
                            return;
                        }
                        return;
                    }
                    return;
                }
                pm.l0 l0Var2 = this.N;
                qm.g item = this.M;
                if (l0Var2 != null) {
                    z10 = true;
                }
                if (z10) {
                    l0Var2.getClass();
                    Intrinsics.checkNotNullParameter(item, "item");
                    l0Var2.F0.c(item);
                    return;
                }
                return;
            }
            pm.l0 l0Var3 = this.N;
            qm.g gVar = this.M;
            if (l0Var3 != null) {
                z10 = true;
            }
            if (z10) {
                l0Var3.A(gVar);
                return;
            }
            return;
        }
        pm.l0 l0Var4 = this.N;
        qm.g item2 = this.M;
        if (l0Var4 != null) {
            z10 = true;
        }
        if (z10) {
            l0Var4.getClass();
            Intrinsics.checkNotNullParameter(item2, "item");
            List<qm.g> F2 = l0Var4.K.F();
            if (F2 != null) {
                int indexOf = F2.indexOf(item2);
                if (indexOf == -1 && (F = l0Var4.M.F()) != null) {
                    indexOf = F.indexOf(item2);
                }
                l0Var4.R.c(new Pair<>(Integer.valueOf(indexOf), item2));
                hj.j jVar = l0Var4.f27675v;
                String str = l0Var4.T;
                if (str != null) {
                    hj.j.t(jVar, "find_in_store", "click_store_list", str, null, null, null, lj.o0.l(item2.f28576k), null, null, null, null, null, null, null, null, null, null, null, null, 1048504);
                } else {
                    Intrinsics.k("l1Id");
                    throw null;
                }
            }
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
                    this.W |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.W |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 1;
        }
        return true;
    }

    @Override // ij.hf
    public final void n0(Boolean bool) {
        this.O = bool;
        synchronized (this) {
            this.W |= 64;
        }
        o(77);
        f0();
    }

    @Override // ij.hf
    public final void o0(qm.g gVar) {
        this.M = gVar;
        synchronized (this) {
            this.W |= 8;
        }
        o(103);
        f0();
    }

    @Override // ij.hf
    public final void p0(Boolean bool) {
        this.P = bool;
        synchronized (this) {
            this.W |= 32;
        }
        o(168);
        f0();
    }

    @Override // ij.hf
    public final void q0(pm.l0 l0Var) {
        this.N = l0Var;
        synchronized (this) {
            this.W |= 16;
        }
        o(211);
        f0();
    }
}
