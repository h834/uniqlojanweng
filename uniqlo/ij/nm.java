package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import mj.c;
import rj.a;

/* compiled from: FragmentMemberBindingImpl.java */
/* loaded from: classes2.dex */
public final class nm extends mm implements c.a {

    /* renamed from: d0, reason: collision with root package name */
    public static final v.f f17033d0;
    public static final SparseIntArray e0;

    @NonNull
    public final ConstraintLayout U;
    public final qv V;
    public final ow W;

    @NonNull
    public final TextView X;

    @NonNull
    public final TextView Y;
    public final mj.c Z;

    /* renamed from: a0, reason: collision with root package name */
    public final mj.c f17034a0;

    /* renamed from: b0, reason: collision with root package name */
    public final mj.c f17035b0;

    /* renamed from: c0, reason: collision with root package name */
    public long f17036c0;

    static {
        v.f fVar = new v.f(19);
        f17033d0 = fVar;
        fVar.a(1, new int[]{10, 11}, new int[]{R.layout.view_member_ticker_information_bar, R.layout.view_member_barcode_card}, new String[]{"view_member_ticker_information_bar", "view_member_barcode_card"});
        fVar.a(2, new int[]{9}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        fVar.a(6, new int[]{12, 13}, new int[]{R.layout.lib_payment_promotion, R.layout.view_membership_personalized_store_banner}, new String[]{"lib_payment_promotion", "view_membership_personalized_store_banner"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        e0 = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 14);
        sparseIntArray.put(R.id.collapsing_toolbar, 15);
        sparseIntArray.put(R.id.app_toolbar, 16);
        sparseIntArray.put(R.id.member_icons, 17);
        sparseIntArray.put(R.id.member_item, 18);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nm(@NonNull View view, h1.f fVar) {
        super(fVar, view, r4, r5, r6, (CoordinatorLayout) r16[0], (RecyclerView) r16[17], (RecyclerView) r16[18], (uv) r16[13], (ProgressBar) r16[4], (is) r16[12], (TextView) r16[5], (sv) r16[10]);
        Object[] b02 = h1.v.b0(fVar, view, 19, f17033d0, e0);
        FrameLayout frameLayout = (FrameLayout) b02[2];
        Toolbar toolbar = (Toolbar) b02[16];
        FrameLayout frameLayout2 = (FrameLayout) b02[3];
        this.f17036c0 = -1L;
        this.C.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[1];
        this.U = constraintLayout;
        constraintLayout.setTag(null);
        qv qvVar = (qv) b02[11];
        this.V = qvVar;
        if (qvVar != null) {
            qvVar.f15088s = this;
        }
        ow owVar = (ow) b02[9];
        this.W = owVar;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        ((LinearLayout) b02[6]).setTag(null);
        TextView textView = (TextView) b02[7];
        this.X = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) b02[8];
        this.Y = textView2;
        textView2.setTag(null);
        uv uvVar = this.I;
        if (uvVar != null) {
            uvVar.f15088s = this;
        }
        this.J.setTag(null);
        is isVar = this.K;
        if (isVar != null) {
            isVar.f15088s = this;
        }
        this.L.setTag(null);
        sv svVar = this.M;
        if (svVar != null) {
            svVar.f15088s = this;
        }
        view.setTag(R.id.dataBinding, this);
        this.Z = new mj.c(this, 3);
        this.f17034a0 = new mj.c(this, 2);
        this.f17035b0 = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0146  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        int i11;
        int i12;
        boolean z10;
        String str;
        long j11;
        int i13;
        boolean z11;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        long j12;
        int i19;
        h1.n nVar;
        boolean z12;
        long j13;
        long j14;
        boolean z13;
        long j15;
        long j16;
        a.b bVar;
        h1.o<String> oVar;
        h1.o<String> oVar2;
        String str2;
        boolean z14;
        long j17;
        h1.o<Integer> oVar3;
        Integer num;
        h1.o<Boolean> oVar4;
        Boolean bool;
        boolean z15;
        long j18;
        synchronized (this) {
            j10 = this.f17036c0;
            this.f17036c0 = 0L;
        }
        Integer num2 = this.P;
        gl.j jVar = this.N;
        Boolean bool2 = this.Q;
        gl.c cVar = this.S;
        Integer num3 = this.O;
        int i20 = 8;
        if ((34010 & j10) != 0) {
            long j19 = j10 & 33794;
            if (j19 != 0) {
                if (jVar != null) {
                    oVar4 = jVar.Q;
                } else {
                    oVar4 = null;
                }
                k0(1, oVar4);
                if (oVar4 != null) {
                    bool = oVar4.f15070b;
                } else {
                    bool = null;
                }
                if (h1.v.i0(bool)) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (j19 != 0) {
                    if (z15) {
                        j18 = 524288;
                    } else {
                        j18 = 262144;
                    }
                    j10 |= j18;
                }
                if (!z15) {
                    i11 = 8;
                    if ((j10 & 33800) == 0) {
                        if (jVar != null) {
                            oVar3 = jVar.S;
                        } else {
                            oVar3 = null;
                        }
                        k0(3, oVar3);
                        if (oVar3 != null) {
                            num = oVar3.f15070b;
                        } else {
                            num = null;
                        }
                        i12 = h1.v.h0(num);
                    } else {
                        i12 = 0;
                    }
                    j16 = j10 & 33808;
                    if (j16 != 0) {
                        if (jVar != null) {
                            oVar2 = jVar.K;
                        } else {
                            oVar2 = null;
                        }
                        k0(4, oVar2);
                        if (oVar2 != null) {
                            str2 = oVar2.f15070b;
                        } else {
                            str2 = null;
                        }
                        if (str2 != null) {
                            z14 = str2.isEmpty();
                        } else {
                            z14 = false;
                        }
                        if (j16 != 0) {
                            if (z14) {
                                j17 = 8388608;
                            } else {
                                j17 = 4194304;
                            }
                            j10 |= j17;
                        }
                        if (z14) {
                            i10 = 8;
                            if ((j10 & 33856) != 0) {
                                if (jVar != null) {
                                    oVar = jVar.G;
                                } else {
                                    oVar = null;
                                }
                                k0(6, oVar);
                                if (oVar != null) {
                                    str = oVar.f15070b;
                                    if ((j10 & 33920) != 0) {
                                        if (jVar != null) {
                                            bVar = jVar.f29714f;
                                        } else {
                                            bVar = null;
                                        }
                                        k0(7, bVar);
                                        if (bVar != null) {
                                            z10 = bVar.f15069b;
                                        }
                                    }
                                    z10 = false;
                                }
                            }
                            str = null;
                            if ((j10 & 33920) != 0) {
                            }
                            z10 = false;
                        }
                    }
                    i10 = 0;
                    if ((j10 & 33856) != 0) {
                    }
                    str = null;
                    if ((j10 & 33920) != 0) {
                    }
                    z10 = false;
                }
            }
            i11 = 0;
            if ((j10 & 33800) == 0) {
            }
            j16 = j10 & 33808;
            if (j16 != 0) {
            }
            i10 = 0;
            if ((j10 & 33856) != 0) {
            }
            str = null;
            if ((j10 & 33920) != 0) {
            }
            z10 = false;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = 0;
            z10 = false;
            str = null;
        }
        if ((j10 & 35844) != 0) {
            boolean i02 = h1.v.i0(bool2);
            long j20 = j10 & 34816;
            if (j20 != 0) {
                if (i02) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (j20 != 0) {
                    if (z13) {
                        j15 = 33554432;
                    } else {
                        j15 = 16777216;
                    }
                    j10 |= j15;
                }
                if (!z13) {
                    i13 = 8;
                    z11 = true ^ i02;
                    j11 = 0;
                    if ((j10 & 34816) != 0) {
                        if (z11) {
                            j14 = 2097152;
                        } else {
                            j14 = 1048576;
                        }
                        j10 |= j14;
                    }
                    if ((j10 & 35844) != 0) {
                        if (z11) {
                            j10 |= 134217728;
                        } else {
                            j10 |= 67108864;
                        }
                    }
                    if ((j10 & 34816) == 0 && !z11) {
                        i14 = 8;
                    } else {
                        i14 = 0;
                    }
                }
            }
            i13 = 0;
            z11 = true ^ i02;
            j11 = 0;
            if ((j10 & 34816) != 0) {
            }
            if ((j10 & 35844) != 0) {
            }
            if ((j10 & 34816) == 0) {
            }
            i14 = 0;
        } else {
            j11 = 0;
            i13 = 0;
            z11 = false;
            i14 = 0;
        }
        if ((j10 & 36864) != j11 && cVar != null) {
            i15 = cVar.getTitleRes();
        } else {
            i15 = 0;
        }
        long j21 = j10 & 134217728;
        if (j21 != j11) {
            if (jVar != null) {
                i17 = i12;
                nVar = jVar.R;
                i16 = i10;
            } else {
                i17 = i12;
                i16 = i10;
                nVar = null;
            }
            k0(2, nVar);
            if (nVar != null) {
                z12 = nVar.f15069b;
            } else {
                z12 = false;
            }
            if (j21 != j11) {
                if (z12) {
                    j13 = 131072;
                } else {
                    j13 = 65536;
                }
                j10 |= j13;
            }
            if (!z12) {
                i18 = 4;
                j12 = j10 & 35844;
                if (j12 == 0) {
                    if (z11) {
                        i20 = i18;
                    }
                    i19 = i20;
                } else {
                    i19 = 0;
                }
                if ((j10 & 34816) != 0) {
                    this.E.setVisibility(i13);
                    this.V.p0(bool2);
                    this.L.setVisibility(i14);
                }
                if ((32768 & j10) != 0) {
                    this.U.setOnClickListener(this.f17035b0);
                    this.X.setOnClickListener(this.f17034a0);
                    this.Y.setOnClickListener(this.Z);
                }
                if ((33280 & j10) != 0) {
                    this.V.n0(num2);
                }
                if ((49152 & j10) != 0) {
                    this.V.o0(num3);
                }
                if ((33792 & j10) != 0) {
                    this.V.q0(jVar);
                    this.I.n0(jVar);
                    this.K.n0(jVar);
                    this.M.n0(jVar);
                }
                if ((33920 & j10) != 0) {
                    this.W.n0(Boolean.valueOf(z10));
                }
                if ((33856 & j10) != 0) {
                    i1.i.c(this.X, str);
                }
                if ((j10 & 36864) != 0) {
                    this.Y.setText(i15);
                }
                if ((j10 & 33794) != 0) {
                    this.I.f15082e.setVisibility(i11);
                }
                if (j12 != 0) {
                    this.J.setVisibility(i19);
                }
                if ((j10 & 33808) != 0) {
                    this.K.f15082e.setVisibility(i16);
                }
                if ((j10 & 33800) != 0) {
                    this.L.setText(i17);
                }
                this.W.D();
                this.M.D();
                this.V.D();
                this.K.D();
                this.I.D();
            }
        } else {
            i16 = i10;
            i17 = i12;
        }
        i18 = 0;
        j12 = j10 & 35844;
        if (j12 == 0) {
        }
        if ((j10 & 34816) != 0) {
        }
        if ((32768 & j10) != 0) {
        }
        if ((33280 & j10) != 0) {
        }
        if ((49152 & j10) != 0) {
        }
        if ((33792 & j10) != 0) {
        }
        if ((33920 & j10) != 0) {
        }
        if ((33856 & j10) != 0) {
        }
        if ((j10 & 36864) != 0) {
        }
        if ((j10 & 33794) != 0) {
        }
        if (j12 != 0) {
        }
        if ((j10 & 33808) != 0) {
        }
        if ((j10 & 33800) != 0) {
        }
        this.W.D();
        this.M.D();
        this.V.D();
        this.K.D();
        this.I.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.f17036c0 != 0) {
                return true;
            }
            if (this.W.X() || this.M.X() || this.V.X() || this.K.X() || this.I.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.f17036c0 = 32768L;
        }
        this.W.Z();
        this.M.Z();
        this.V.Z();
        this.K.Z();
        this.I.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        boolean z11 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    gl.j jVar = this.N;
                    gl.c cVar = this.S;
                    if (jVar != null) {
                        z11 = true;
                    }
                    if (z11) {
                        jVar.y(cVar);
                        return;
                    }
                    return;
                }
                return;
            }
            gl.c cVar2 = this.R;
            gl.j jVar2 = this.N;
            if (jVar2 != null) {
                z11 = true;
            }
            if (z11) {
                jVar2.y(cVar2);
                return;
            }
            return;
        }
        gl.j jVar3 = this.N;
        Boolean bool = this.Q;
        if (jVar3 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (bool.booleanValue()) {
                jVar3.getClass();
                return;
            }
            hj.a.b(jVar3.f14890t, "Membership", "Click", "BrightnessButton", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
            hj.j.t(jVar3.f14889s, "membership", "click_menu", "brightness_button", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
            h1.n nVar = jVar3.R;
            jVar3.E.c(Boolean.valueOf(nVar.f15069b));
            boolean z12 = nVar.f15069b;
            h1.o<Integer> oVar = jVar3.S;
            if (z12) {
                oVar.s(Integer.valueOf(R.string.text_brighten_display));
                nVar.s(false);
            } else {
                oVar.s(Integer.valueOf(R.string.text_brighten));
                nVar.s(true);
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
                    this.f17036c0 |= 1;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f17036c0 |= 2;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f17036c0 |= 4;
                }
                return true;
            case 3:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f17036c0 |= 8;
                }
                return true;
            case 4:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f17036c0 |= 16;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f17036c0 |= 32;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f17036c0 |= 64;
                }
                return true;
            case 7:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f17036c0 |= 128;
                }
                return true;
            case 8:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f17036c0 |= 256;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // ij.mm
    public final void n0(Integer num) {
        this.P = num;
        synchronized (this) {
            this.f17036c0 |= 512;
        }
        o(12);
        f0();
    }

    @Override // ij.mm
    public final void o0(Integer num) {
        this.O = num;
        synchronized (this) {
            this.f17036c0 |= 16384;
        }
        o(13);
        f0();
    }

    @Override // ij.mm
    public final void p0(Boolean bool) {
        this.Q = bool;
        synchronized (this) {
            this.f17036c0 |= 2048;
        }
        o(99);
        f0();
    }

    @Override // ij.mm
    public final void q0(gl.c cVar) {
        this.S = cVar;
        synchronized (this) {
            this.f17036c0 |= 4096;
        }
        o(142);
        f0();
    }

    @Override // ij.mm
    public final void r0(gl.c cVar) {
        this.R = cVar;
        synchronized (this) {
            this.f17036c0 |= 8192;
        }
        o(204);
        f0();
    }

    @Override // ij.mm
    public final void s0(gl.j jVar) {
        this.N = jVar;
        synchronized (this) {
            this.f17036c0 |= 1024;
        }
        o(211);
        f0();
    }
}
