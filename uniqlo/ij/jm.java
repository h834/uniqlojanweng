package ij;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import kotlin.jvm.internal.Intrinsics;
import mj.c;
import mj.k;
import rj.a;

/* compiled from: FragmentLoginBindingImpl.java */
/* loaded from: classes2.dex */
public final class jm extends im implements c.a, k.a {
    public static final v.f Y;
    public static final SparseIntArray Z;
    public final ow P;
    public final mj.c Q;
    public final mj.k R;
    public final mj.c S;
    public final mj.k T;
    public final mj.c U;
    public final mj.c V;
    public final mj.c W;
    public long X;

    static {
        v.f fVar = new v.f(23);
        Y = fVar;
        fVar.a(1, new int[]{11}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        Z = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 12);
        sparseIntArray.put(R.id.guidelineLeft, 13);
        sparseIntArray.put(R.id.guidelineRight, 14);
        sparseIntArray.put(R.id.emailIdLabelText, 15);
        sparseIntArray.put(R.id.mandatoryAsteriskEmail, 16);
        sparseIntArray.put(R.id.emailIdErrorText, 17);
        sparseIntArray.put(R.id.passwordLabelText, 18);
        sparseIntArray.put(R.id.mandatoryAsteriskPw, 19);
        sparseIntArray.put(R.id.passwordErrorText, 20);
        sparseIntArray.put(R.id.divider, 21);
        sparseIntArray.put(R.id.welcomeCouponText, 22);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jm(@NonNull View view, h1.f fVar) {
        super(fVar, view, r4, r5, r6, r7, r8, r17, r18, r19, r20, r21, r22);
        Object[] b02 = h1.v.b0(fVar, view, 23, Y, Z);
        AppBarLayout appBarLayout = (AppBarLayout) b02[1];
        TextView textView = (TextView) b02[7];
        TextView textView2 = (TextView) b02[2];
        EditText editText = (EditText) b02[4];
        EditText editText2 = (EditText) b02[5];
        Button button = (Button) b02[9];
        TextView textView3 = (TextView) b02[3];
        Button button2 = (Button) b02[10];
        TextView textView4 = (TextView) b02[8];
        ImageButton imageButton = (ImageButton) b02[6];
        Toolbar toolbar = (Toolbar) b02[12];
        this.X = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        ((CoordinatorLayout) b02[0]).setTag(null);
        ow owVar = (ow) b02[11];
        this.P = owVar;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.Q = new mj.c(this, 7);
        this.R = new mj.k(this, 2);
        this.S = new mj.c(this, 5);
        this.T = new mj.k(this, 1);
        this.U = new mj.c(this, 4);
        this.V = new mj.c(this, 6);
        this.W = new mj.c(this, 3);
        Z();
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (r13 != false) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0102  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        Drawable drawable;
        int i10;
        int i11;
        int i12;
        String str;
        boolean z10;
        int i13;
        boolean z11;
        int i14;
        String str2;
        long j11;
        h1.n nVar;
        boolean z12;
        Context context;
        int i15;
        long j12;
        a.b bVar;
        h1.n nVar2;
        boolean z13;
        long j13;
        h1.n nVar3;
        int i16;
        long j14;
        h1.n nVar4;
        boolean z14;
        long j15;
        long j16;
        synchronized (this) {
            j10 = this.X;
            this.X = 0L;
        }
        ml.d dVar = this.N;
        if ((127 & j10) != 0) {
            long j17 = j10 & 97;
            int i17 = 8;
            if (j17 != 0) {
                if (dVar != null) {
                    nVar4 = dVar.f23316v;
                } else {
                    nVar4 = null;
                }
                k0(0, nVar4);
                if (nVar4 != null) {
                    z14 = nVar4.f15069b;
                } else {
                    z14 = false;
                }
                if (j17 != 0) {
                    if (z14) {
                        j15 = j10 | 4096 | 16384;
                        j16 = 262144;
                    } else {
                        j15 = j10 | 2048 | 8192;
                        j16 = 131072;
                    }
                    j10 = j15 | j16;
                }
                EditText editText = this.G;
                if (z14) {
                    i10 = h1.v.I(editText, R.color.error_red);
                } else {
                    i10 = h1.v.I(editText, R.color.login_edittext_focus_bgtint);
                }
                if (z14) {
                    i12 = h1.v.I(this.F, R.color.error_red);
                } else {
                    i12 = h1.v.I(this.F, R.color.login_edittext_focus_bgtint);
                }
                if (z14) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
            } else {
                i10 = 0;
                i11 = 0;
                i12 = 0;
            }
            long j18 = j10 & 98;
            if (j18 != 0) {
                if (dVar != null) {
                    nVar3 = dVar.f23318x;
                } else {
                    nVar3 = null;
                }
                k0(1, nVar3);
                if (nVar3 != null) {
                    z10 = nVar3.f15069b;
                } else {
                    z10 = false;
                }
                if (j18 != 0) {
                    if (z10) {
                        j14 = 1024;
                    } else {
                        j14 = 512;
                    }
                    j10 |= j14;
                }
                Button button = this.H;
                if (z10) {
                    i16 = R.color.primary_black;
                } else {
                    i16 = R.color.tertiary_gray_150;
                }
                i13 = h1.v.I(button, i16);
            } else {
                z10 = false;
                i13 = 0;
            }
            if ((j10 & 96) != 0 && dVar != null) {
                str2 = dVar.z();
            } else {
                str2 = null;
            }
            long j19 = j10 & 100;
            if (j19 != 0) {
                if (dVar != null) {
                    nVar2 = dVar.f23317w;
                } else {
                    nVar2 = null;
                }
                k0(2, nVar2);
                if (nVar2 != null) {
                    z13 = nVar2.f15069b;
                } else {
                    z13 = false;
                }
                if (j19 != 0) {
                    if (z13) {
                        j13 = 256;
                    } else {
                        j13 = 128;
                    }
                    j10 |= j13;
                }
            }
            i17 = 0;
            if ((j10 & 104) != 0) {
                if (dVar != null) {
                    bVar = dVar.f29714f;
                } else {
                    bVar = null;
                }
                k0(3, bVar);
                if (bVar != null) {
                    z11 = bVar.f15069b;
                    j11 = j10 & 112;
                    if (j11 == 0) {
                        if (dVar != null) {
                            nVar = dVar.u;
                        } else {
                            nVar = null;
                        }
                        k0(4, nVar);
                        if (nVar != null) {
                            z12 = nVar.f15069b;
                        } else {
                            z12 = false;
                        }
                        if (j11 != 0) {
                            if (z12) {
                                j12 = 65536;
                            } else {
                                j12 = 32768;
                            }
                            j10 |= j12;
                        }
                        if (z12) {
                            context = this.L.getContext();
                            i15 = R.drawable.ic_password_shown;
                        } else {
                            context = this.L.getContext();
                            i15 = R.drawable.ic_password_hidden;
                        }
                        drawable = j.a.a(context, i15);
                        str = str2;
                        i14 = i17;
                    } else {
                        str = str2;
                        i14 = i17;
                        drawable = null;
                    }
                }
            }
            z11 = false;
            j11 = j10 & 112;
            if (j11 == 0) {
            }
        } else {
            drawable = null;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            str = null;
            z10 = false;
            i13 = 0;
            z11 = false;
            i14 = 0;
        }
        if ((j10 & 64) != 0) {
            this.D.setOnClickListener(this.U);
            i1.i.d(this.F, this.T, null);
            i1.i.d(this.G, this.R, null);
            this.H.setOnClickListener(this.V);
            this.J.setOnClickListener(this.Q);
            this.K.setOnClickListener(this.S);
            this.L.setOnClickListener(this.W);
        }
        if ((j10 & 100) != 0) {
            this.E.setVisibility(i14);
        }
        if ((j10 & 97) != 0) {
            if (h1.v.f15074v >= 21) {
                this.F.setBackgroundTintList(ColorStateList.valueOf(i12));
                this.G.setBackgroundTintList(ColorStateList.valueOf(i10));
            }
            this.I.setVisibility(i11);
        }
        if ((98 & j10) != 0) {
            this.H.setBackground(new ColorDrawable(i13));
            this.H.setEnabled(z10);
        }
        if ((104 & j10) != 0) {
            this.P.n0(Boolean.valueOf(z11));
        }
        if ((96 & j10) != 0) {
            i1.i.c(this.K, str);
        }
        if ((j10 & 112) != 0) {
            this.L.setImageDrawable(drawable);
        }
        this.P.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.X != 0) {
                return true;
            }
            if (this.P.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.X = 64L;
        }
        this.P.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        boolean z11 = false;
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 5) {
                    if (i10 != 6) {
                        if (i10 == 7) {
                            ml.d dVar = this.N;
                            if (dVar != null) {
                                z11 = true;
                            }
                            if (z11) {
                                dVar.f23319y.c(an.o1.f1589a);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    ml.d dVar2 = this.N;
                    if (dVar2 != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        dVar2.f23316v.s(false);
                        if (!Intrinsics.a(dVar2.f23314s, "") && !Intrinsics.a(dVar2.f23315t, "")) {
                            z11 = true;
                        }
                        if (z11) {
                            dVar2.f23311p.O1(dVar2.f23314s, dVar2.f23315t);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ml.d dVar3 = this.N;
                if (dVar3 != null) {
                    z11 = true;
                }
                if (z11) {
                    dVar3.A.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            ml.d dVar4 = this.N;
            if (dVar4 != null) {
                z11 = true;
            }
            if (z11) {
                dVar4.f23320z.c(an.o1.f1589a);
                return;
            }
            return;
        }
        ml.d dVar5 = this.N;
        if (dVar5 != null) {
            z11 = true;
        }
        if (z11) {
            dVar5.u.s(!r4.f15069b);
        }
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
                            this.X |= 16;
                        }
                        return true;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.X |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.X |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.X |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 1;
        }
        return true;
    }

    @Override // mj.k.a
    public final void e(int i10, CharSequence query) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                ml.d dVar = this.N;
                if (dVar != null) {
                    z10 = true;
                }
                if (z10) {
                    dVar.getClass();
                    Intrinsics.checkNotNullParameter(query, "query");
                    dVar.f23315t = query.toString();
                    dVar.x();
                    return;
                }
                return;
            }
            return;
        }
        ml.d dVar2 = this.N;
        if (dVar2 != null) {
            z10 = true;
        }
        if (z10) {
            dVar2.getClass();
            Intrinsics.checkNotNullParameter(query, "query");
            dVar2.f23314s = query.toString();
            dVar2.x();
        }
    }

    @Override // ij.im
    public final void n0(ml.d dVar) {
        this.N = dVar;
        synchronized (this) {
            this.X |= 32;
        }
        o(207);
        f0();
    }
}
