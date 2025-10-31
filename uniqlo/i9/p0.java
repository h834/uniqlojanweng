package i9;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import m9.b;

/* compiled from: LibPaymentCellNewCardBindingImpl.java */
/* loaded from: classes.dex */
public final class p0 extends o0 implements b.a {

    @NonNull
    public final ConstraintLayout E;
    public final m9.b F;
    public long G;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p0(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.G = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.E = constraintLayout;
        constraintLayout.setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new m9.b(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        Drawable drawable;
        int i10;
        String str;
        boolean z11;
        long j11;
        h1.n nVar;
        h1.n nVar2;
        long j12;
        long j13;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        p9.t tVar = this.D;
        if ((j10 & 15) != 0) {
            if (tVar != null) {
                nVar2 = tVar.K;
            } else {
                nVar2 = null;
            }
            k0(0, nVar2);
            if (nVar2 != null) {
                z10 = nVar2.f15069b;
            } else {
                z10 = false;
            }
            if ((j10 & 13) != 0) {
                if (z10) {
                    j12 = j10 | 32 | 128;
                    j13 = 512;
                } else {
                    j12 = j10 | 16 | 64;
                    j13 = 256;
                }
                j10 = j12 | j13;
            }
            if ((j10 & 15) != 0) {
                if (z10) {
                    j10 |= 2048;
                } else {
                    j10 |= 1024;
                }
            }
            if ((j10 & 13) != 0) {
                if (z10) {
                    i10 = h1.v.I(this.C, R.color.lib_payment_primary_black_900);
                } else {
                    i10 = h1.v.I(this.C, R.color.lib_payment_tertiary_gray_150);
                }
                if (z10) {
                    str = this.C.getResources().getString(R.string.text_uqpay_regist_new_payment_method);
                } else {
                    str = this.C.getResources().getString(R.string.text_uqpay_payment_method_limit);
                }
                if (z10) {
                    drawable = j.a.a(this.C.getContext(), R.drawable.lib_payment_ic_common_add);
                } else {
                    drawable = j.a.a(this.C.getContext(), R.drawable.lib_payment_ic_common_add_disabled);
                }
                if ((2048 & j10) != 0) {
                    if (tVar != null) {
                        nVar = tVar.J;
                    } else {
                        nVar = null;
                    }
                    k0(1, nVar);
                    if (nVar != null) {
                        z11 = nVar.f15069b;
                        j11 = 15 & j10;
                        if (j11 != 0 || !z10) {
                            z11 = false;
                        }
                        if ((8 & j10) != 0) {
                            this.E.setOnClickListener(this.F);
                        }
                        if (j11 != 0) {
                            this.E.setEnabled(z11);
                        }
                        if ((j10 & 13) != 0) {
                            TextView textView = this.C;
                            if (drawable != null) {
                                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                            }
                            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
                            textView.setCompoundDrawablesRelative(drawable, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                            i1.i.c(this.C, str);
                            this.C.setTextColor(i10);
                            return;
                        }
                        return;
                    }
                }
                z11 = false;
                j11 = 15 & j10;
                if (j11 != 0) {
                }
                z11 = false;
                if ((8 & j10) != 0) {
                }
                if (j11 != 0) {
                }
                if ((j10 & 13) != 0) {
                }
            }
        } else {
            z10 = false;
        }
        drawable = null;
        i10 = 0;
        str = null;
        if ((2048 & j10) != 0) {
        }
        z11 = false;
        j11 = 15 & j10;
        if (j11 != 0) {
        }
        z11 = false;
        if ((8 & j10) != 0) {
        }
        if (j11 != 0) {
        }
        if ((j10 & 13) != 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.G = 8L;
        }
        f0();
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10;
        p9.t tVar = this.D;
        if (tVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            tVar.getClass();
            if (!aj.t.U()) {
                tVar.f27329v.c(y9.g.f36739a);
            }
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
                this.G |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.G |= 1;
        }
        return true;
    }

    @Override // i9.o0
    public final void n0(p9.t tVar) {
        this.D = tVar;
        synchronized (this) {
            this.G |= 4;
        }
        o(211);
        f0();
    }
}
