package i9;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import ar.a;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.uniqlo.sg.catalogue.R;
import g9.b;
import h1.v;
import jp.cafis.sppay.sdk.dto.account.instant.CSPAccountInstantInputInformationQueryResultDto;
import kotlin.jvm.internal.Intrinsics;
import l7.a;
import l9.g;
import m9.b;
import m9.c;

/* compiled from: LibPaymentFragmentBankInputFormBindingImpl.java */
/* loaded from: classes.dex */
public final class h1 extends g1 implements b.a, c.a {

    /* renamed from: l0, reason: collision with root package name */
    public static final v.f f16951l0;

    /* renamed from: m0, reason: collision with root package name */
    public static final SparseIntArray f16952m0;
    public final c3 Y;

    @NonNull
    public final ImageView Z;

    /* renamed from: a0, reason: collision with root package name */
    public final m9.b f16953a0;

    /* renamed from: b0, reason: collision with root package name */
    public final m9.b f16954b0;

    /* renamed from: c0, reason: collision with root package name */
    public final m9.c f16955c0;

    /* renamed from: d0, reason: collision with root package name */
    public final m9.c f16956d0;
    public final m9.c e0;

    /* renamed from: f0, reason: collision with root package name */
    public final m9.c f16957f0;
    public final a g0;

    /* renamed from: h0, reason: collision with root package name */
    public final b f16958h0;

    /* renamed from: i0, reason: collision with root package name */
    public final c f16959i0;

    /* renamed from: j0, reason: collision with root package name */
    public final d f16960j0;

    /* renamed from: k0, reason: collision with root package name */
    public long f16961k0;

    /* compiled from: LibPaymentFragmentBankInputFormBindingImpl.java */
    /* loaded from: classes.dex */
    public class a implements h1.h {
        public a() {
        }

        @Override // h1.h
        public final void a() {
            boolean z10;
            h1 h1Var = h1.this;
            String a10 = i1.i.a(h1Var.E);
            u9.i0 i0Var = h1Var.W;
            boolean z11 = true;
            if (i0Var != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                h1.o<String> oVar = i0Var.u;
                if (oVar == null) {
                    z11 = false;
                }
                if (z11) {
                    oVar.s(a10);
                }
            }
        }
    }

    /* compiled from: LibPaymentFragmentBankInputFormBindingImpl.java */
    /* loaded from: classes.dex */
    public class b implements h1.h {
        public b() {
        }

        @Override // h1.h
        public final void a() {
            boolean z10;
            h1 h1Var = h1.this;
            String a10 = i1.i.a(h1Var.G);
            u9.i0 i0Var = h1Var.W;
            boolean z11 = true;
            if (i0Var != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                h1.o<String> oVar = i0Var.f32409v;
                if (oVar == null) {
                    z11 = false;
                }
                if (z11) {
                    oVar.s(a10);
                }
            }
        }
    }

    /* compiled from: LibPaymentFragmentBankInputFormBindingImpl.java */
    /* loaded from: classes.dex */
    public class c implements h1.h {
        public c() {
        }

        @Override // h1.h
        public final void a() {
            boolean z10;
            h1 h1Var = h1.this;
            String a10 = i1.i.a(h1Var.J);
            u9.i0 i0Var = h1Var.W;
            boolean z11 = true;
            if (i0Var != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                h1.o<String> oVar = i0Var.f32412y;
                if (oVar == null) {
                    z11 = false;
                }
                if (z11) {
                    oVar.s(a10);
                }
            }
        }
    }

    /* compiled from: LibPaymentFragmentBankInputFormBindingImpl.java */
    /* loaded from: classes.dex */
    public class d implements h1.h {
        public d() {
        }

        @Override // h1.h
        public final void a() {
            boolean z10;
            h1 h1Var = h1.this;
            String a10 = i1.i.a(h1Var.N);
            u9.i0 i0Var = h1Var.W;
            boolean z11 = true;
            if (i0Var != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                h1.o<String> oVar = i0Var.f32411x;
                if (oVar == null) {
                    z11 = false;
                }
                if (z11) {
                    oVar.s(a10);
                }
            }
        }
    }

    static {
        v.f fVar = new v.f(24);
        f16951l0 = fVar;
        fVar.a(1, new int[]{20}, new int[]{R.layout.lib_payment_view_progressbar}, new String[]{"lib_payment_view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16952m0 = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 21);
        sparseIntArray.put(R.id.container, 22);
        sparseIntArray.put(R.id.form_bank_name_title, 23);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h1(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r9, r16, r16, r16, r16, (TextInputEditText) r23[15], (TextInputLayout) r23[14], (TextView) r23[13], (TextInputEditText) r23[11], (TextInputLayout) r23[10], (TextView) r23[9], (TextView) r23[19], (Guideline) r23[6], (Toolbar) r23[21]);
        Object[] b02 = h1.v.b0(fVar, view, 24, f16951l0, f16952m0);
        AppBarLayout appBarLayout = (AppBarLayout) b02[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[22];
        TextInputEditText textInputEditText = (TextInputEditText) b02[5];
        TextInputLayout textInputLayout = (TextInputLayout) b02[4];
        TextInputEditText textInputEditText2 = (TextInputEditText) b02[8];
        TextInputLayout textInputLayout2 = (TextInputLayout) b02[7];
        TextView textView = (TextView) b02[3];
        TextInputEditText textInputEditText3 = (TextInputEditText) b02[18];
        TextInputLayout textInputLayout3 = (TextInputLayout) b02[17];
        TextView textView2 = (TextView) b02[16];
        TextView textView3 = (TextView) b02[2];
        this.g0 = new a();
        this.f16958h0 = new b();
        this.f16959i0 = new c();
        this.f16960j0 = new d();
        this.f16961k0 = -1L;
        this.C.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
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
        this.U.setTag(null);
        ((CoordinatorLayout) b02[0]).setTag(null);
        c3 c3Var = (c3) b02[20];
        this.Y = c3Var;
        if (c3Var != null) {
            c3Var.f15088s = this;
        }
        ImageView imageView = (ImageView) b02[12];
        this.Z = imageView;
        imageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f16953a0 = new m9.b(this, 3);
        this.f16954b0 = new m9.b(this, 6);
        this.f16955c0 = new m9.c(this, 4);
        this.f16956d0 = new m9.c(this, 1);
        this.e0 = new m9.c(this, 2);
        this.f16957f0 = new m9.c(this, 5);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x018d  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        String str2;
        String str3;
        String str4;
        int i10;
        boolean z10;
        String str5;
        boolean z11;
        boolean z12;
        int i11;
        String str6;
        String str7;
        boolean z13;
        int i12;
        int i13;
        boolean z14;
        boolean z15;
        String str8;
        int i14;
        String str9;
        String str10;
        String string;
        String string2;
        String str11;
        int i15;
        boolean z16;
        int i16;
        String str12;
        long j11;
        boolean z17;
        int i17;
        String str13;
        int i18;
        boolean z18;
        boolean z19;
        long j12;
        boolean z20;
        long j13;
        boolean z21;
        String str14;
        long j14;
        String str15;
        String str16;
        h1.o<String> oVar;
        h1.n nVar;
        boolean z22;
        long j15;
        h1.n nVar2;
        boolean z23;
        long j16;
        h1.o<CSPAccountInstantInputInformationQueryResultDto> oVar2;
        CSPAccountInstantInputInformationQueryResultDto cSPAccountInstantInputInformationQueryResultDto;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        h1.o<u9.z0> oVar3;
        u9.z0 z0Var;
        h1.o<String> oVar4;
        h1.n nVar3;
        int i19;
        long j17;
        h1.o<String> oVar5;
        h1.o<u9.a1> oVar6;
        u9.a1 a1Var;
        b.C0196b c0196b;
        h1.o<u9.a> oVar7;
        u9.a aVar;
        h1.o<String> oVar8;
        h1.o<String> oVar9;
        synchronized (this) {
            j10 = this.f16961k0;
            this.f16961k0 = 0L;
        }
        u9.i0 i0Var = this.W;
        if ((32767 & j10) != 0) {
            if ((j10 & 24577) != 0) {
                if (i0Var != null) {
                    oVar9 = i0Var.f32412y;
                } else {
                    oVar9 = null;
                }
                k0(0, oVar9);
                if (oVar9 != null) {
                    str11 = oVar9.f15070b;
                    if ((j10 & 24578) != 0) {
                        if (i0Var != null) {
                            oVar8 = i0Var.f32407s;
                        } else {
                            oVar8 = null;
                        }
                        k0(1, oVar8);
                        if (oVar8 != null) {
                            str5 = oVar8.f15070b;
                            if ((j10 & 24580) != 0) {
                                if (i0Var != null) {
                                    oVar7 = i0Var.C;
                                } else {
                                    oVar7 = null;
                                }
                                k0(2, oVar7);
                                if (oVar7 != null) {
                                    aVar = oVar7.f15070b;
                                } else {
                                    aVar = null;
                                }
                                if (aVar != null) {
                                    i15 = aVar.getResId();
                                    if ((j10 & 24584) != 0) {
                                        if (i0Var != null) {
                                            c0196b = i0Var.f14665e;
                                        } else {
                                            c0196b = null;
                                        }
                                        k0(3, c0196b);
                                        if (c0196b != null) {
                                            z16 = c0196b.f15069b;
                                            if ((j10 & 24592) != 0) {
                                                if (i0Var != null) {
                                                    oVar6 = i0Var.f32410w;
                                                } else {
                                                    oVar6 = null;
                                                }
                                                k0(4, oVar6);
                                                if (oVar6 != null) {
                                                    a1Var = oVar6.f15070b;
                                                } else {
                                                    a1Var = null;
                                                }
                                                if (a1Var != null) {
                                                    i16 = a1Var.getResId();
                                                    if ((j10 & 24608) != 0) {
                                                        if (i0Var != null) {
                                                            oVar5 = i0Var.u;
                                                        } else {
                                                            oVar5 = null;
                                                        }
                                                        k0(5, oVar5);
                                                        if (oVar5 != null) {
                                                            str12 = oVar5.f15070b;
                                                            j11 = j10 & 24640;
                                                            if (j11 != 0) {
                                                                if (i0Var != null) {
                                                                    nVar3 = i0Var.E;
                                                                } else {
                                                                    nVar3 = null;
                                                                }
                                                                k0(6, nVar3);
                                                                if (nVar3 != null) {
                                                                    z17 = nVar3.f15069b;
                                                                } else {
                                                                    z17 = false;
                                                                }
                                                                if (j11 != 0) {
                                                                    if (z17) {
                                                                        j17 = 65536;
                                                                    } else {
                                                                        j17 = 32768;
                                                                    }
                                                                    j10 |= j17;
                                                                }
                                                                TextView textView = this.T;
                                                                if (z17) {
                                                                    i19 = R.color.lib_payment_primary_black_900;
                                                                } else {
                                                                    i19 = R.color.lib_payment_tertiary_gray_150;
                                                                }
                                                                i17 = h1.v.I(textView, i19);
                                                            } else {
                                                                z17 = false;
                                                                i17 = 0;
                                                            }
                                                            if ((j10 & 24704) != 0) {
                                                                if (i0Var != null) {
                                                                    oVar4 = i0Var.f32409v;
                                                                } else {
                                                                    oVar4 = null;
                                                                }
                                                                k0(7, oVar4);
                                                                if (oVar4 != null) {
                                                                    str13 = oVar4.f15070b;
                                                                    if ((j10 & 24832) != 0) {
                                                                        if (i0Var != null) {
                                                                            oVar3 = i0Var.B;
                                                                        } else {
                                                                            oVar3 = null;
                                                                        }
                                                                        k0(8, oVar3);
                                                                        if (oVar3 != null) {
                                                                            z0Var = oVar3.f15070b;
                                                                        } else {
                                                                            z0Var = null;
                                                                        }
                                                                        if (z0Var != null) {
                                                                            i18 = z0Var.getResId();
                                                                            if ((j10 & 25088) != 0) {
                                                                                if (i0Var != null) {
                                                                                    oVar2 = i0Var.f32408t;
                                                                                } else {
                                                                                    oVar2 = null;
                                                                                }
                                                                                k0(9, oVar2);
                                                                                if (oVar2 != null) {
                                                                                    cSPAccountInstantInputInformationQueryResultDto = oVar2.f15070b;
                                                                                } else {
                                                                                    cSPAccountInstantInputInformationQueryResultDto = null;
                                                                                }
                                                                                if (cSPAccountInstantInputInformationQueryResultDto != null) {
                                                                                    bool2 = cSPAccountInstantInputInformationQueryResultDto.getDepositTypeFlag();
                                                                                    bool3 = cSPAccountInstantInputInformationQueryResultDto.getBranchCodeFlag();
                                                                                    bool4 = cSPAccountInstantInputInformationQueryResultDto.getAccountNumFlag();
                                                                                    bool = cSPAccountInstantInputInformationQueryResultDto.getAccountNameFlag();
                                                                                } else {
                                                                                    bool = null;
                                                                                    bool2 = null;
                                                                                    bool3 = null;
                                                                                    bool4 = null;
                                                                                }
                                                                                z13 = h1.v.i0(bool2);
                                                                                z19 = h1.v.i0(bool3);
                                                                                z20 = h1.v.i0(bool4);
                                                                                z18 = h1.v.i0(bool);
                                                                                j12 = 25600;
                                                                            } else {
                                                                                z18 = false;
                                                                                z13 = false;
                                                                                z19 = false;
                                                                                j12 = 25600;
                                                                                z20 = false;
                                                                            }
                                                                            j13 = j10 & j12;
                                                                            int i20 = i18;
                                                                            if (j13 != 0) {
                                                                                if (i0Var != null) {
                                                                                    nVar2 = i0Var.A;
                                                                                    z21 = z18;
                                                                                } else {
                                                                                    z21 = z18;
                                                                                    nVar2 = null;
                                                                                }
                                                                                k0(10, nVar2);
                                                                                if (nVar2 != null) {
                                                                                    z23 = nVar2.f15069b;
                                                                                } else {
                                                                                    z23 = false;
                                                                                }
                                                                                if (j13 != 0) {
                                                                                    if (z23) {
                                                                                        j16 = 1048576;
                                                                                    } else {
                                                                                        j16 = 524288;
                                                                                    }
                                                                                    j10 |= j16;
                                                                                }
                                                                                if (z23) {
                                                                                    str14 = this.H.getResources().getString(R.string.text_uqpay_error_full_width_kana);
                                                                                } else {
                                                                                    str14 = "";
                                                                                }
                                                                            } else {
                                                                                z21 = z18;
                                                                                str14 = null;
                                                                            }
                                                                            j14 = j10 & 26624;
                                                                            if (j14 != 0) {
                                                                                if (i0Var != null) {
                                                                                    str15 = str14;
                                                                                    nVar = i0Var.f32413z;
                                                                                    str16 = str11;
                                                                                } else {
                                                                                    str15 = str14;
                                                                                    str16 = str11;
                                                                                    nVar = null;
                                                                                }
                                                                                k0(11, nVar);
                                                                                if (nVar != null) {
                                                                                    z22 = nVar.f15069b;
                                                                                } else {
                                                                                    z22 = false;
                                                                                }
                                                                                if (j14 != 0) {
                                                                                    if (z22) {
                                                                                        j15 = 262144;
                                                                                    } else {
                                                                                        j15 = 131072;
                                                                                    }
                                                                                    j10 |= j15;
                                                                                }
                                                                                if (z22) {
                                                                                    str2 = this.F.getResources().getString(R.string.text_uqpay_error_full_width_kana);
                                                                                } else {
                                                                                    str2 = "";
                                                                                }
                                                                            } else {
                                                                                str15 = str14;
                                                                                str16 = str11;
                                                                                str2 = null;
                                                                            }
                                                                            if ((j10 & 28672) != 0) {
                                                                                if (i0Var != null) {
                                                                                    oVar = i0Var.f32411x;
                                                                                } else {
                                                                                    oVar = null;
                                                                                }
                                                                                k0(12, oVar);
                                                                                if (oVar != null) {
                                                                                    str = oVar.f15070b;
                                                                                    z14 = z17;
                                                                                    z15 = z16;
                                                                                    i13 = i16;
                                                                                    z12 = z19;
                                                                                    str3 = str15;
                                                                                    i10 = i20;
                                                                                    str4 = str16;
                                                                                    i12 = i17;
                                                                                    i11 = i15;
                                                                                    z11 = z20;
                                                                                    z10 = z21;
                                                                                    String str17 = str13;
                                                                                    str7 = str12;
                                                                                    str6 = str17;
                                                                                }
                                                                            }
                                                                            str = null;
                                                                            z14 = z17;
                                                                            z15 = z16;
                                                                            i13 = i16;
                                                                            z12 = z19;
                                                                            str3 = str15;
                                                                            i10 = i20;
                                                                            str4 = str16;
                                                                            i12 = i17;
                                                                            i11 = i15;
                                                                            z11 = z20;
                                                                            z10 = z21;
                                                                            String str172 = str13;
                                                                            str7 = str12;
                                                                            str6 = str172;
                                                                        }
                                                                    }
                                                                    i18 = 0;
                                                                    if ((j10 & 25088) != 0) {
                                                                    }
                                                                    j13 = j10 & j12;
                                                                    int i202 = i18;
                                                                    if (j13 != 0) {
                                                                    }
                                                                    j14 = j10 & 26624;
                                                                    if (j14 != 0) {
                                                                    }
                                                                    if ((j10 & 28672) != 0) {
                                                                    }
                                                                    str = null;
                                                                    z14 = z17;
                                                                    z15 = z16;
                                                                    i13 = i16;
                                                                    z12 = z19;
                                                                    str3 = str15;
                                                                    i10 = i202;
                                                                    str4 = str16;
                                                                    i12 = i17;
                                                                    i11 = i15;
                                                                    z11 = z20;
                                                                    z10 = z21;
                                                                    String str1722 = str13;
                                                                    str7 = str12;
                                                                    str6 = str1722;
                                                                }
                                                            }
                                                            str13 = null;
                                                            if ((j10 & 24832) != 0) {
                                                            }
                                                            i18 = 0;
                                                            if ((j10 & 25088) != 0) {
                                                            }
                                                            j13 = j10 & j12;
                                                            int i2022 = i18;
                                                            if (j13 != 0) {
                                                            }
                                                            j14 = j10 & 26624;
                                                            if (j14 != 0) {
                                                            }
                                                            if ((j10 & 28672) != 0) {
                                                            }
                                                            str = null;
                                                            z14 = z17;
                                                            z15 = z16;
                                                            i13 = i16;
                                                            z12 = z19;
                                                            str3 = str15;
                                                            i10 = i2022;
                                                            str4 = str16;
                                                            i12 = i17;
                                                            i11 = i15;
                                                            z11 = z20;
                                                            z10 = z21;
                                                            String str17222 = str13;
                                                            str7 = str12;
                                                            str6 = str17222;
                                                        }
                                                    }
                                                    str12 = null;
                                                    j11 = j10 & 24640;
                                                    if (j11 != 0) {
                                                    }
                                                    if ((j10 & 24704) != 0) {
                                                    }
                                                    str13 = null;
                                                    if ((j10 & 24832) != 0) {
                                                    }
                                                    i18 = 0;
                                                    if ((j10 & 25088) != 0) {
                                                    }
                                                    j13 = j10 & j12;
                                                    int i20222 = i18;
                                                    if (j13 != 0) {
                                                    }
                                                    j14 = j10 & 26624;
                                                    if (j14 != 0) {
                                                    }
                                                    if ((j10 & 28672) != 0) {
                                                    }
                                                    str = null;
                                                    z14 = z17;
                                                    z15 = z16;
                                                    i13 = i16;
                                                    z12 = z19;
                                                    str3 = str15;
                                                    i10 = i20222;
                                                    str4 = str16;
                                                    i12 = i17;
                                                    i11 = i15;
                                                    z11 = z20;
                                                    z10 = z21;
                                                    String str172222 = str13;
                                                    str7 = str12;
                                                    str6 = str172222;
                                                }
                                            }
                                            i16 = 0;
                                            if ((j10 & 24608) != 0) {
                                            }
                                            str12 = null;
                                            j11 = j10 & 24640;
                                            if (j11 != 0) {
                                            }
                                            if ((j10 & 24704) != 0) {
                                            }
                                            str13 = null;
                                            if ((j10 & 24832) != 0) {
                                            }
                                            i18 = 0;
                                            if ((j10 & 25088) != 0) {
                                            }
                                            j13 = j10 & j12;
                                            int i202222 = i18;
                                            if (j13 != 0) {
                                            }
                                            j14 = j10 & 26624;
                                            if (j14 != 0) {
                                            }
                                            if ((j10 & 28672) != 0) {
                                            }
                                            str = null;
                                            z14 = z17;
                                            z15 = z16;
                                            i13 = i16;
                                            z12 = z19;
                                            str3 = str15;
                                            i10 = i202222;
                                            str4 = str16;
                                            i12 = i17;
                                            i11 = i15;
                                            z11 = z20;
                                            z10 = z21;
                                            String str1722222 = str13;
                                            str7 = str12;
                                            str6 = str1722222;
                                        }
                                    }
                                    z16 = false;
                                    if ((j10 & 24592) != 0) {
                                    }
                                    i16 = 0;
                                    if ((j10 & 24608) != 0) {
                                    }
                                    str12 = null;
                                    j11 = j10 & 24640;
                                    if (j11 != 0) {
                                    }
                                    if ((j10 & 24704) != 0) {
                                    }
                                    str13 = null;
                                    if ((j10 & 24832) != 0) {
                                    }
                                    i18 = 0;
                                    if ((j10 & 25088) != 0) {
                                    }
                                    j13 = j10 & j12;
                                    int i2022222 = i18;
                                    if (j13 != 0) {
                                    }
                                    j14 = j10 & 26624;
                                    if (j14 != 0) {
                                    }
                                    if ((j10 & 28672) != 0) {
                                    }
                                    str = null;
                                    z14 = z17;
                                    z15 = z16;
                                    i13 = i16;
                                    z12 = z19;
                                    str3 = str15;
                                    i10 = i2022222;
                                    str4 = str16;
                                    i12 = i17;
                                    i11 = i15;
                                    z11 = z20;
                                    z10 = z21;
                                    String str17222222 = str13;
                                    str7 = str12;
                                    str6 = str17222222;
                                }
                            }
                            i15 = 0;
                            if ((j10 & 24584) != 0) {
                            }
                            z16 = false;
                            if ((j10 & 24592) != 0) {
                            }
                            i16 = 0;
                            if ((j10 & 24608) != 0) {
                            }
                            str12 = null;
                            j11 = j10 & 24640;
                            if (j11 != 0) {
                            }
                            if ((j10 & 24704) != 0) {
                            }
                            str13 = null;
                            if ((j10 & 24832) != 0) {
                            }
                            i18 = 0;
                            if ((j10 & 25088) != 0) {
                            }
                            j13 = j10 & j12;
                            int i20222222 = i18;
                            if (j13 != 0) {
                            }
                            j14 = j10 & 26624;
                            if (j14 != 0) {
                            }
                            if ((j10 & 28672) != 0) {
                            }
                            str = null;
                            z14 = z17;
                            z15 = z16;
                            i13 = i16;
                            z12 = z19;
                            str3 = str15;
                            i10 = i20222222;
                            str4 = str16;
                            i12 = i17;
                            i11 = i15;
                            z11 = z20;
                            z10 = z21;
                            String str172222222 = str13;
                            str7 = str12;
                            str6 = str172222222;
                        }
                    }
                    str5 = null;
                    if ((j10 & 24580) != 0) {
                    }
                    i15 = 0;
                    if ((j10 & 24584) != 0) {
                    }
                    z16 = false;
                    if ((j10 & 24592) != 0) {
                    }
                    i16 = 0;
                    if ((j10 & 24608) != 0) {
                    }
                    str12 = null;
                    j11 = j10 & 24640;
                    if (j11 != 0) {
                    }
                    if ((j10 & 24704) != 0) {
                    }
                    str13 = null;
                    if ((j10 & 24832) != 0) {
                    }
                    i18 = 0;
                    if ((j10 & 25088) != 0) {
                    }
                    j13 = j10 & j12;
                    int i202222222 = i18;
                    if (j13 != 0) {
                    }
                    j14 = j10 & 26624;
                    if (j14 != 0) {
                    }
                    if ((j10 & 28672) != 0) {
                    }
                    str = null;
                    z14 = z17;
                    z15 = z16;
                    i13 = i16;
                    z12 = z19;
                    str3 = str15;
                    i10 = i202222222;
                    str4 = str16;
                    i12 = i17;
                    i11 = i15;
                    z11 = z20;
                    z10 = z21;
                    String str1722222222 = str13;
                    str7 = str12;
                    str6 = str1722222222;
                }
            }
            str11 = null;
            if ((j10 & 24578) != 0) {
            }
            str5 = null;
            if ((j10 & 24580) != 0) {
            }
            i15 = 0;
            if ((j10 & 24584) != 0) {
            }
            z16 = false;
            if ((j10 & 24592) != 0) {
            }
            i16 = 0;
            if ((j10 & 24608) != 0) {
            }
            str12 = null;
            j11 = j10 & 24640;
            if (j11 != 0) {
            }
            if ((j10 & 24704) != 0) {
            }
            str13 = null;
            if ((j10 & 24832) != 0) {
            }
            i18 = 0;
            if ((j10 & 25088) != 0) {
            }
            j13 = j10 & j12;
            int i2022222222 = i18;
            if (j13 != 0) {
            }
            j14 = j10 & 26624;
            if (j14 != 0) {
            }
            if ((j10 & 28672) != 0) {
            }
            str = null;
            z14 = z17;
            z15 = z16;
            i13 = i16;
            z12 = z19;
            str3 = str15;
            i10 = i2022222222;
            str4 = str16;
            i12 = i17;
            i11 = i15;
            z11 = z20;
            z10 = z21;
            String str17222222222 = str13;
            str7 = str12;
            str6 = str17222222222;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            i10 = 0;
            z10 = false;
            str5 = null;
            z11 = false;
            z12 = false;
            i11 = 0;
            str6 = null;
            str7 = null;
            z13 = false;
            i12 = 0;
            i13 = 0;
            z14 = false;
            z15 = false;
        }
        if ((j10 & 16384) != 0) {
            i14 = i10;
            str8 = str;
            this.E.setOnFocusChangeListener(this.f16956d0);
            str9 = str5;
            i1.i.d(this.E, null, this.g0);
            this.G.setOnFocusChangeListener(this.e0);
            i1.i.d(this.G, null, this.f16958h0);
            this.J.setOnFocusChangeListener(this.f16957f0);
            i1.i.d(this.J, null, this.f16959i0);
            this.N.setOnFocusChangeListener(this.f16955c0);
            i1.i.d(this.N, null, this.f16960j0);
            this.Q.setOnClickListener(this.f16953a0);
        } else {
            str8 = str;
            i14 = i10;
            str9 = str5;
        }
        if ((j10 & 24608) != 0) {
            i1.i.c(this.E, str7);
        }
        if ((j10 & 25088) != 0) {
            str10 = null;
            l9.c.a(this.E, z10, null, null);
            l9.c.a(this.F, z10, null, null);
            l9.c.a(this.G, z10, null, null);
            l9.c.a(this.H, z10, null, null);
            l9.c.a(this.I, z10, null, null);
            l9.c.a(this.J, z11, null, null);
            l9.c.a(this.K, z11, null, null);
            l9.c.a(this.L, z11, null, null);
            l9.c.a(this.N, z12, null, null);
            l9.c.a(this.O, z12, null, null);
            l9.c.a(this.P, z12, null, null);
            l9.c.a(this.Q, z13, null, null);
            l9.c.a(this.R, z13, null, null);
            l9.c.a(this.S, z13, null, null);
            l9.c.a(this.U, z10, null, null);
            l9.c.a(this.Z, z13, null, null);
        } else {
            str10 = null;
        }
        if ((j10 & 26624) != 0) {
            this.F.setError(str2);
        }
        if ((j10 & 24704) != 0) {
            i1.i.c(this.G, str6);
        }
        if ((25600 & j10) != 0) {
            this.H.setError(str3);
        }
        if ((j10 & 24577) != 0) {
            i1.i.c(this.J, str4);
        }
        if ((j10 & 24580) != 0) {
            TextInputLayout textInputLayout = this.K;
            int i21 = u9.e.f32377m0;
            Intrinsics.checkNotNullParameter(textInputLayout, "<this>");
            if (i11 == 0) {
                string2 = str10;
            } else {
                string2 = textInputLayout.getContext().getString(i11);
            }
            textInputLayout.setError(string2);
        }
        if ((j10 & 24578) != 0) {
            i1.i.c(this.M, str9);
        }
        if ((28672 & j10) != 0) {
            i1.i.c(this.N, str8);
        }
        if ((24832 & j10) != 0) {
            TextInputLayout textInputLayout2 = this.O;
            int i22 = u9.e.f32377m0;
            Intrinsics.checkNotNullParameter(textInputLayout2, "<this>");
            if (i14 == 0) {
                string = str10;
            } else {
                string = textInputLayout2.getContext().getString(i14);
            }
            textInputLayout2.setError(string);
        }
        if ((24592 & j10) != 0) {
            this.Q.setText(i13);
        }
        if ((24640 & j10) != 0) {
            this.T.setBackground(new ColorDrawable(i12));
            boolean z24 = z14;
            this.T.setFocusable(z24);
            i1.j.b(this.T, this.f16954b0, z24);
        }
        if ((j10 & 24584) != 0) {
            this.Y.n0(z15);
        }
        this.Y.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.f16961k0 != 0) {
                return true;
            }
            if (this.Y.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.f16961k0 = 16384L;
        }
        this.Y.Z();
        f0();
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10;
        boolean z11 = true;
        if (i10 != 3) {
            if (i10 == 6) {
                u9.i0 i0Var = this.W;
                if (i0Var != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    i0Var.getClass();
                    vt.a.f33658a.a("onClickRegisterButton clicked", new Object[0]);
                    if (i0Var.O != null) {
                        i0Var.E.s(false);
                        i0Var.F.s(true);
                        i0Var.H.c(y9.g.f36739a);
                        wq.b a10 = a.C0288a.a(i0Var.f32406r, false, true, true, false, 9);
                        u9.q qVar = new u9.q(i0Var);
                        a.i iVar = ar.a.f6229d;
                        a.h hVar = ar.a.f6228c;
                        dr.o k10 = a10.h(qVar, iVar, hVar, hVar).o(sr.a.f31337c).k(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
                        or.a.a(or.c.f(k10, new u9.r(i0Var), new u9.s(i0Var)), i0Var.f14664d);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        u9.i0 i0Var2 = this.W;
        if (i0Var2 == null) {
            z11 = false;
        }
        if (z11) {
            u9.a1 a1Var = i0Var2.f32410w.f15070b;
            if (a1Var == null) {
                a1Var = u9.a1.NONE;
            }
            i0Var2.G.c(a1Var);
        }
    }

    @Override // m9.c.a
    public final void b(int i10, boolean z10) {
        boolean z11;
        CSPAccountInstantInputInformationQueryResultDto cSPAccountInstantInputInformationQueryResultDto;
        u9.z0 z0Var;
        boolean z12;
        CSPAccountInstantInputInformationQueryResultDto cSPAccountInstantInputInformationQueryResultDto2;
        u9.a aVar;
        String str = "";
        boolean z13 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 4) {
                    if (i10 == 5) {
                        u9.i0 i0Var = this.W;
                        if (i0Var != null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            if (z10) {
                                i0Var.getClass();
                                return;
                            }
                            String str2 = i0Var.f32412y.f15070b;
                            if (str2 != null) {
                                str = str2;
                            }
                            if (str.length() > 0) {
                                z13 = true;
                            }
                            if (z13 && (cSPAccountInstantInputInformationQueryResultDto2 = i0Var.f32408t.f15070b) != null) {
                                if (i0Var.A(cSPAccountInstantInputInformationQueryResultDto2)) {
                                    aVar = u9.a.NONE;
                                } else {
                                    aVar = u9.a.MISSING_DIGITS;
                                }
                                i0Var.C.s(aVar);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                u9.i0 i0Var2 = this.W;
                if (i0Var2 != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    if (z10) {
                        i0Var2.getClass();
                        return;
                    }
                    String str3 = i0Var2.f32411x.f15070b;
                    if (str3 != null) {
                        str = str3;
                    }
                    if (str.length() > 0) {
                        z13 = true;
                    }
                    if (z13 && (cSPAccountInstantInputInformationQueryResultDto = i0Var2.f32408t.f15070b) != null) {
                        if (i0Var2.B(cSPAccountInstantInputInformationQueryResultDto)) {
                            z0Var = u9.z0.NONE;
                        } else {
                            z0Var = u9.z0.MISSING_DIGITS;
                        }
                        i0Var2.B.s(z0Var);
                        return;
                    }
                    return;
                }
                return;
            }
            u9.i0 i0Var3 = this.W;
            if (i0Var3 != null) {
                z13 = true;
            }
            if (z13) {
                if (z10) {
                    i0Var3.getClass();
                    return;
                }
                h1.o<String> oVar = i0Var3.f32409v;
                String str4 = oVar.f15070b;
                if (str4 != null) {
                    str = str4;
                }
                oVar.s(g.a.d(g.a.c(str)));
                if (i0Var3.f32408t.f15070b != null) {
                    i0Var3.A.s(!u9.i0.z(r6, r0));
                }
                i0Var3.C();
                return;
            }
            return;
        }
        u9.i0 i0Var4 = this.W;
        if (i0Var4 != null) {
            z13 = true;
        }
        if (z13) {
            if (z10) {
                i0Var4.getClass();
                return;
            }
            h1.o<String> oVar2 = i0Var4.u;
            String str5 = oVar2.f15070b;
            if (str5 != null) {
                str = str5;
            }
            oVar2.s(g.a.d(g.a.c(str)));
            if (i0Var4.f32408t.f15070b != null) {
                i0Var4.f32413z.s(!u9.i0.z(r6, r0));
            }
            i0Var4.C();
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
                    this.f16961k0 |= 1;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16961k0 |= 2;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16961k0 |= 4;
                }
                return true;
            case 3:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16961k0 |= 8;
                }
                return true;
            case 4:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16961k0 |= 16;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16961k0 |= 32;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16961k0 |= 64;
                }
                return true;
            case 7:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16961k0 |= 128;
                }
                return true;
            case 8:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16961k0 |= 256;
                }
                return true;
            case 9:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16961k0 |= 512;
                }
                return true;
            case 10:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16961k0 |= 1024;
                }
                return true;
            case 11:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16961k0 |= 2048;
                }
                return true;
            case 12:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16961k0 |= 4096;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // i9.g1
    public final void n0(u9.i0 i0Var) {
        this.W = i0Var;
        synchronized (this) {
            this.f16961k0 |= 8192;
        }
        o(211);
        f0();
    }
}
