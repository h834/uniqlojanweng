package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import mj.c;
import mj.f;

/* compiled from: CellCartBindingImpl.java */
/* loaded from: classes2.dex */
public final class v0 extends u0 implements c.a, f.a {
    public static final SparseIntArray R;

    @NonNull
    public final ProgressBar M;

    @NonNull
    public final ProgressBar N;
    public final mj.c O;
    public final mj.f P;
    public long Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R.id.item_image, 10);
        sparseIntArray.put(R.id.divider, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v0(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, (TextView) r14[2], (TextView) r14[3], (TextView) r14[6], (TextView) r14[5], (Spinner) r14[7]);
        Object[] b02 = h1.v.b0(fVar, view, 12, null, R);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        TextView textView = (TextView) b02[4];
        Button button = (Button) b02[9];
        this.Q = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        ProgressBar progressBar = (ProgressBar) b02[1];
        this.M = progressBar;
        progressBar.setTag(null);
        ProgressBar progressBar2 = (ProgressBar) b02[8];
        this.N = progressBar2;
        progressBar2.setTag(null);
        this.J.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.O = new mj.c(this, 2);
        this.P = new mj.f(this);
        Z();
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        if (r12 != false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00b2  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        long j11;
        List<Integer> list;
        long j12;
        zj.a aVar;
        double d5;
        String str6;
        String str7;
        h1.n nVar;
        boolean z10;
        long j13;
        h1.n nVar2;
        boolean z11;
        long j14;
        synchronized (this) {
            j10 = this.Q;
            this.Q = 0L;
        }
        yj.l lVar = this.L;
        yj.k kVar = this.K;
        int i11 = 0;
        if ((23 & j10) != 0) {
            long j15 = j10 & 21;
            int i12 = 4;
            if (j15 != 0) {
                if (lVar != null) {
                    nVar2 = lVar.f37590f;
                } else {
                    nVar2 = null;
                }
                k0(0, nVar2);
                if (nVar2 != null) {
                    z11 = nVar2.f15069b;
                } else {
                    z11 = false;
                }
                if (j15 != 0) {
                    if (z11) {
                        j14 = 64;
                    } else {
                        j14 = 32;
                    }
                    j10 |= j14;
                }
                if (!z11) {
                    i10 = 4;
                    j12 = j10 & 22;
                    if (j12 != 0) {
                        if (lVar != null) {
                            nVar = lVar.f37591i;
                        } else {
                            nVar = null;
                        }
                        k0(1, nVar);
                        if (nVar != null) {
                            z10 = nVar.f15069b;
                        } else {
                            z10 = false;
                        }
                        if (j12 != 0) {
                            if (z10) {
                                j13 = 256;
                            } else {
                                j13 = 128;
                            }
                            j10 |= j13;
                        }
                    }
                    i12 = 0;
                    if ((j10 & 20) == 0) {
                        if (lVar != null) {
                            aVar = lVar.f37588d;
                        } else {
                            aVar = null;
                        }
                        if (aVar != null) {
                            d5 = aVar.f38498f;
                            str2 = aVar.f38495c;
                            str7 = aVar.f38496d;
                            str3 = aVar.f38494b;
                            str6 = aVar.f38497e;
                        } else {
                            d5 = 0.0d;
                            str6 = null;
                            str2 = null;
                            str3 = null;
                            str7 = null;
                        }
                        str4 = Double.toString(d5);
                        str5 = this.D.getResources().getString(R.string.cart_color, str7);
                        str = this.I.getResources().getString(R.string.cart_size, str6);
                        i11 = i12;
                        j11 = 24 & j10;
                        if (j11 == 0 && kVar != null) {
                            list = kVar.f37587r;
                        } else {
                            list = null;
                        }
                        if ((20 & j10) != 0) {
                            i1.i.c(this.D, str5);
                            i1.i.c(this.F, str3);
                            i1.i.c(this.G, str2);
                            i1.i.c(this.H, str4);
                            i1.i.c(this.I, str);
                        }
                        if ((16 & j10) != 0) {
                            this.E.setOnClickListener(this.O);
                            Spinner spinner = this.J;
                            mj.f fVar = this.P;
                            if (fVar == null) {
                                spinner.setOnItemSelectedListener(null);
                            } else {
                                spinner.setOnItemSelectedListener(new i1.b(fVar));
                            }
                        }
                        if ((21 & j10) != 0) {
                            this.M.setVisibility(i10);
                        }
                        if ((j10 & 22) != 0) {
                            this.N.setVisibility(i11);
                        }
                        if (j11 == 0) {
                            Spinner spinner2 = this.J;
                            if (list != null) {
                                SpinnerAdapter adapter = spinner2.getAdapter();
                                if (adapter instanceof i1.g) {
                                    ((i1.g) adapter).c(list);
                                    return;
                                } else {
                                    spinner2.setAdapter((SpinnerAdapter) new i1.g(spinner2.getContext(), list));
                                    return;
                                }
                            }
                            spinner2.setAdapter((SpinnerAdapter) null);
                            return;
                        }
                        return;
                    }
                    i11 = i12;
                }
            }
            i10 = 0;
            j12 = j10 & 22;
            if (j12 != 0) {
            }
            i12 = 0;
            if ((j10 & 20) == 0) {
            }
        } else {
            i10 = 0;
        }
        str = null;
        str2 = null;
        str3 = null;
        str4 = null;
        str5 = null;
        j11 = 24 & j10;
        if (j11 == 0) {
        }
        list = null;
        if ((20 & j10) != 0) {
        }
        if ((16 & j10) != 0) {
        }
        if ((21 & j10) != 0) {
        }
        if ((j10 & 22) != 0) {
        }
        if (j11 == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.Q != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.Q = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        yj.l loadingItemViewModel = this.L;
        yj.k kVar = this.K;
        if (kVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            kVar.getClass();
            Intrinsics.checkNotNullParameter(loadingItemViewModel, "loadingItemViewModel");
            loadingItemViewModel.f37590f.s(true);
            dr.f fVar = dr.f.f12276a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            fVar.getClass();
            kr.b bVar = sr.a.f31336b;
            Objects.requireNonNull(timeUnit, "unit is null");
            Objects.requireNonNull(bVar, "scheduler is null");
            dr.d dVar = new dr.d(fVar, timeUnit, bVar);
            Intrinsics.checkNotNullExpressionValue(dVar, "delay(...)");
            or.a.a(or.c.j(dVar, null, new yj.i(kVar, loadingItemViewModel), 1), kVar.f29715i);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.Q |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 1;
        }
        return true;
    }

    @Override // ij.u0
    public final void n0(yj.l lVar) {
        this.L = lVar;
        synchronized (this) {
            this.Q |= 4;
        }
        o(113);
        f0();
    }

    @Override // ij.u0
    public final void o0(yj.k kVar) {
        this.K = kVar;
        synchronized (this) {
            this.Q |= 8;
        }
        o(207);
        f0();
    }
}
