package i9;

import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import m9.b;
import r9.i;

/* compiled from: LibPaymentFragmentOnboardingContentBindingImpl.java */
/* loaded from: classes.dex */
public final class b2 extends a2 implements b.a {
    public static final SparseIntArray P;

    @NonNull
    public final AppCompatTextView K;
    public final m9.b L;
    public final m9.b M;
    public final m9.b N;
    public long O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.horizontal_guideline, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b2(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, r8, r9, r10, r11);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, P);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) b02[1];
        FrameLayout frameLayout = (FrameLayout) b02[4];
        AppCompatButton appCompatButton = (AppCompatButton) b02[3];
        AppCompatTextView appCompatTextView = (AppCompatTextView) b02[2];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) b02[5];
        this.O = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) b02[6];
        this.K = appCompatTextView3;
        appCompatTextView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new m9.b(this, 2);
        this.M = new m9.b(this, 3);
        this.N = new m9.b(this, 1);
        Z();
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x018a, code lost:
    
        if (r0 != false) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b0  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z11;
        boolean z12;
        h1.n nVar;
        int i18;
        boolean z13;
        boolean z14;
        boolean z15;
        int i19;
        int i20;
        long j11;
        int i21;
        long j12;
        long j13;
        h1.n nVar2;
        h1.n nVar3;
        boolean z16;
        int i22;
        int i23;
        int i24;
        boolean z17;
        int i25;
        int i26;
        int i27;
        int i28;
        synchronized (this) {
            j10 = this.O;
            this.O = 0L;
        }
        r9.b bVar = this.H;
        r9.d dVar = this.I;
        if ((63 & j10) != 0) {
            if ((j10 & 40) != 0) {
                if (bVar != null) {
                    i10 = bVar.getButtonTopText();
                    i12 = bVar.getAnimation();
                    i23 = bVar.getButtonBottomText();
                    int buttonTopBackgroundColor = bVar.getButtonTopBackgroundColor();
                    int buttonBottomTextColor = bVar.getButtonBottomTextColor();
                    i24 = bVar.getDesc();
                    i27 = buttonTopBackgroundColor;
                    i28 = buttonBottomTextColor;
                    i25 = bVar.getButtonBottomBackgroundColor();
                    i26 = bVar.getButtonTopTextColor();
                } else {
                    i10 = 0;
                    i25 = 0;
                    i12 = 0;
                    i26 = 0;
                    i27 = 0;
                    i28 = 0;
                    i23 = 0;
                    i24 = 0;
                }
                i14 = j0.a.getColor(this.f15082e.getContext(), i27);
                i15 = j0.a.getColor(this.f15082e.getContext(), i28);
                i11 = j0.a.getColor(this.f15082e.getContext(), i25);
                i13 = j0.a.getColor(this.f15082e.getContext(), i26);
            } else {
                i10 = 0;
                i11 = 0;
                i12 = 0;
                i13 = 0;
                i14 = 0;
                i15 = 0;
                i23 = 0;
                i24 = 0;
            }
            long j14 = j10 & 58;
            if (j14 != 0) {
                if (bVar != null) {
                    z17 = bVar.isLastPage();
                } else {
                    z17 = false;
                }
                if (j14 != 0) {
                    j10 = z17 ? j10 | 8192 : j10 | 4096;
                }
            } else {
                z17 = false;
            }
            long j15 = j10 & 61;
            if (j15 != 0) {
                if (bVar != null) {
                    z10 = bVar.getUseCheckBox();
                } else {
                    z10 = false;
                }
                if (j15 != 0) {
                    if (z10) {
                        j10 |= 2048;
                    } else {
                        j10 |= 1024;
                    }
                }
                i16 = i23;
                i17 = i24;
                z11 = z17;
            } else {
                i16 = i23;
                i17 = i24;
                z11 = z17;
                z10 = false;
            }
        } else {
            z10 = false;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
            i17 = 0;
            z11 = false;
        }
        long j16 = j10 & 52;
        if (j16 != 0) {
            if (dVar != null) {
                nVar = dVar.f29507s;
            } else {
                nVar = null;
            }
            k0(2, nVar);
            if (nVar != null) {
                z12 = nVar.f15069b;
            } else {
                z12 = false;
            }
            if (j16 != 0) {
                if (z12) {
                    j10 |= 512;
                } else {
                    j10 |= 256;
                }
            }
            if (z12) {
                i22 = 0;
            } else {
                i22 = 4;
            }
            i18 = i22;
        } else {
            z12 = false;
            nVar = null;
            i18 = 0;
        }
        if ((j10 & 10240) != 0) {
            if ((j10 & 8192) != 0) {
                if (dVar != null) {
                    nVar3 = dVar.f29507s;
                } else {
                    nVar3 = null;
                }
                k0(1, nVar3);
                if (nVar3 != null) {
                    z16 = nVar3.f15069b;
                } else {
                    z16 = false;
                }
                z14 = !z16;
            } else {
                z14 = false;
            }
            if ((j10 & 2048) != 0) {
                if (dVar != null) {
                    nVar = dVar.f29507s;
                }
                k0(2, nVar);
                if (nVar != null) {
                    z12 = nVar.f15069b;
                }
                if ((j10 & 52) != 0) {
                    if (z12) {
                        j10 |= 512;
                    } else {
                        j10 |= 256;
                    }
                }
                z13 = true ^ z12;
            } else {
                z13 = false;
            }
        } else {
            z13 = false;
            z14 = false;
        }
        long j17 = j10 & 61;
        if (j17 != 0) {
            if (!z10) {
                z13 = false;
            }
            if (j17 != 0) {
                if (z13) {
                    j10 |= 131072;
                } else {
                    j10 |= 65536;
                }
            }
        } else {
            z13 = false;
        }
        if ((j10 & 58) != 0) {
            z15 = z11;
        } else {
            z15 = z11;
        }
        z14 = false;
        if ((j10 & 131072) != 0) {
            if (dVar != null) {
                nVar2 = dVar.f29508t;
                i19 = 0;
            } else {
                i19 = 0;
                nVar2 = null;
            }
            k0(i19, nVar2);
            if (nVar2 != null) {
                i20 = nVar2.f15069b;
                j11 = j10 & 61;
                int i29 = i20;
                if (j11 == 0) {
                    if (!z13) {
                        i29 = i19;
                    }
                    if (j11 != 0) {
                        if (i29 != 0) {
                            j12 = j10 | 128;
                            j13 = 32768;
                        } else {
                            j12 = j10 | 64;
                            j13 = 16384;
                        }
                        j10 = j12 | j13;
                    }
                    if (i29 != 0) {
                        i21 = i19;
                    } else {
                        i21 = 8;
                    }
                    if (i29 == 0) {
                        i19 = 4;
                    }
                } else {
                    i21 = i19;
                }
                if ((40 & j10) != 0) {
                    this.C.setAnimation(i12);
                    i1.j.b(this.D, this.L, z15);
                    this.E.setBackground(new ColorDrawable(i14));
                    this.E.setText(i10);
                    this.E.setTextColor(i13);
                    this.F.setText(i17);
                    this.G.setBackground(new ColorDrawable(i11));
                    this.G.setText(i16);
                    this.G.setTextColor(i15);
                }
                if ((j10 & 61) != 0) {
                    this.E.setVisibility(i19);
                    this.K.setVisibility(i21);
                }
                if ((58 & j10) != 0) {
                    i1.j.b(this.E, this.N, z14);
                }
                if ((32 & j10) != 0) {
                    this.G.setOnClickListener(this.M);
                }
                if ((j10 & 52) == 0) {
                    this.G.setVisibility(i18);
                    return;
                }
                return;
            }
        } else {
            i19 = 0;
        }
        i20 = i19;
        j11 = j10 & 61;
        int i292 = i20;
        if (j11 == 0) {
        }
        if ((40 & j10) != 0) {
        }
        if ((j10 & 61) != 0) {
        }
        if ((58 & j10) != 0) {
        }
        if ((32 & j10) != 0) {
        }
        if ((j10 & 52) == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.O != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.O = 32L;
        }
        f0();
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        boolean z11 = true;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    r9.b onBoarding = this.H;
                    r9.d dVar = this.I;
                    if (dVar == null) {
                        z11 = false;
                    }
                    if (z11) {
                        dVar.getClass();
                        Intrinsics.checkNotNullParameter(onBoarding, "onBoarding");
                        vt.a.f33658a.a("onBottomButtonClicked :", new Object[0]);
                        if (onBoarding == r9.b.LAST) {
                            i.b bVar = dVar.f29504p;
                            if (bVar != null) {
                                bVar.A();
                                return;
                            } else {
                                Intrinsics.k("listener");
                                throw null;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            r9.d dVar2 = this.I;
            if (dVar2 != null) {
                z10 = true;
            }
            if (z10) {
                dVar2.getClass();
                new Handler().postDelayed(new androidx.activity.e(dVar2, 13), 300L);
                return;
            }
            return;
        }
        r9.d dVar3 = this.I;
        if (dVar3 != null) {
            z10 = true;
        }
        if (z10) {
            dVar3.f29506r.c(y9.g.f36739a);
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
                    this.O |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.O |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.O |= 1;
        }
        return true;
    }

    @Override // i9.a2
    public final void n0(r9.b bVar) {
        this.H = bVar;
        synchronized (this) {
            this.O |= 8;
        }
        o(140);
        f0();
    }

    @Override // i9.a2
    public final void o0(r9.d dVar) {
        this.I = dVar;
        synchronized (this) {
            this.O |= 16;
        }
        o(208);
        f0();
    }
}
