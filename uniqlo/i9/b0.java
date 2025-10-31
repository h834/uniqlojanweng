package i9;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import m9.b;

/* compiled from: LibPaymentCellCardListBindingImpl.java */
/* loaded from: classes.dex */
public final class b0 extends a0 implements b.a {
    public static final SparseIntArray P;

    @NonNull
    public final ConstraintLayout M;
    public final m9.b N;
    public long O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.container, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b0(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, (TextView) r0[4], (TextView) r0[3], (TextView) r0[1], (ImageView) r0[7], (View) r0[6]);
        Object[] b02 = h1.v.b0(fVar, view, 9, null, P);
        TextView textView = (TextView) b02[2];
        ImageView imageView = (ImageView) b02[5];
        this.O = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.M = constraintLayout;
        constraintLayout.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.N = new m9.b(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        int i10;
        String str2;
        int i11;
        boolean z10;
        boolean z11;
        String str3;
        boolean z12;
        Drawable drawable;
        Drawable drawable2;
        float f10;
        long j11;
        boolean z13;
        Drawable drawable3;
        Drawable drawable4;
        boolean z14;
        float f11;
        char c10;
        String str4;
        Integer num;
        long j12;
        long j13;
        Drawable drawable5;
        Drawable drawable6;
        h1.n nVar;
        int i12;
        h1.n nVar2;
        boolean z15;
        int i13;
        Context context;
        int i14;
        long j14;
        long j15;
        Boolean bool;
        v9.a aVar;
        Resources resources;
        int i15;
        long j16;
        long j17;
        synchronized (this) {
            j10 = this.O;
            this.O = 0L;
        }
        n9.f card = this.K;
        p9.t tVar = this.J;
        boolean z16 = this.L;
        long j18 = j10 & 36;
        if (j18 != 0) {
            if (card != null) {
                z11 = card.c(false);
                aVar = card.f24304f;
                str3 = card.a();
                z10 = card.f24301c;
                bool = card.f24306p;
            } else {
                z10 = false;
                z11 = false;
                bool = null;
                aVar = null;
                str3 = null;
            }
            boolean i02 = h1.v.i0(bool);
            if (j18 != 0) {
                if (i02) {
                    j16 = j10 | 512;
                    j17 = 32768;
                } else {
                    j16 = j10 | 256;
                    j17 = 16384;
                }
                j10 = j16 | j17;
            }
            if (aVar != null) {
                i10 = aVar.getImageRes();
                str2 = aVar.getDisplayName();
            } else {
                i10 = 0;
                str2 = null;
            }
            if (i02) {
                i11 = h1.v.I(this.G, R.color.lib_payment_secondary_teal);
            } else {
                i11 = h1.v.I(this.G, R.color.lib_payment_error_red);
            }
            if (i02) {
                resources = this.G.getResources();
                i15 = R.string.text_uqpay_identification;
            } else {
                resources = this.G.getResources();
                i15 = R.string.text_uqpay_no_identification;
            }
            str = resources.getString(i15);
        } else {
            str = null;
            i10 = 0;
            str2 = null;
            i11 = 0;
            z10 = false;
            z11 = false;
            str3 = null;
        }
        if ((j10 & 43) != 0) {
            long j19 = j10 & 41;
            if (j19 != 0) {
                if (tVar != null) {
                    nVar2 = tVar.f27328t;
                    i12 = 0;
                } else {
                    i12 = 0;
                    nVar2 = null;
                }
                k0(i12, nVar2);
                if (nVar2 != null) {
                    z15 = nVar2.f15069b;
                } else {
                    z15 = false;
                }
                if (j19 != 0) {
                    if (z15) {
                        j14 = j10 | 128;
                        j15 = 2048;
                    } else {
                        j14 = j10 | 64;
                        j15 = 1024;
                    }
                    j10 = j14 | j15;
                }
                Context context2 = this.H.getContext();
                if (z15) {
                    i13 = R.drawable.lib_payment_background_white_oval;
                } else {
                    i13 = R.drawable.lib_payment_background_teal_oval;
                }
                drawable6 = j.a.a(context2, i13);
                if (z15) {
                    context = this.H.getContext();
                    i14 = R.drawable.lib_payment_ic_privacy;
                } else {
                    context = this.H.getContext();
                    i14 = R.drawable.lib_payment_ic_common_check_teal;
                }
                drawable5 = j.a.a(context, i14);
            } else {
                drawable5 = null;
                drawable6 = null;
            }
            if ((j10 & 42) != 0) {
                if (tVar != null) {
                    nVar = tVar.J;
                } else {
                    nVar = null;
                }
                k0(1, nVar);
                if (nVar != null) {
                    Drawable drawable7 = drawable6;
                    drawable = drawable5;
                    z12 = nVar.f15069b;
                    drawable2 = drawable7;
                }
            }
            drawable2 = drawable6;
            drawable = drawable5;
            z12 = false;
        } else {
            z12 = false;
            drawable = null;
            drawable2 = null;
        }
        long j20 = j10 & 48;
        float f12 = 0.0f;
        if (j20 != 0) {
            if (j20 != 0) {
                if (z16) {
                    j13 = 8192;
                } else {
                    j13 = 4096;
                }
                j10 |= j13;
            }
            if (z16) {
                j12 = j10;
            } else {
                j12 = j10;
                f12 = this.M.getResources().getDimension(R.dimen.lib_payment_card_list_elevation);
            }
            f10 = f12;
            j10 = j12;
        } else {
            f10 = 0.0f;
        }
        if ((j10 & 36) != 0) {
            drawable3 = drawable;
            i1.i.c(this.C, str2);
            this.D.setImageResource(i10);
            TextView textView = this.E;
            Intrinsics.checkNotNullParameter(textView, "<this>");
            Intrinsics.checkNotNullParameter(card, "card");
            String str5 = "";
            if (card.b() == null) {
                j11 = j10;
                z13 = z12;
                drawable4 = drawable2;
                z14 = z16;
                f11 = f10;
            } else {
                Context context3 = textView.getContext();
                Integer b9 = card.b();
                Intrinsics.c(b9);
                int intValue = b9.intValue();
                z13 = z12;
                drawable4 = drawable2;
                Object[] objArr = new Object[1];
                Integer num2 = card.f24324q;
                if (num2 != null && (num = card.f24325r) != null) {
                    z14 = z16;
                    StringBuilder sb2 = new StringBuilder();
                    j11 = j10;
                    f11 = f10;
                    String format = String.format("%02d", Arrays.copyOf(new Object[]{num}, 1));
                    Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                    sb2.append(format);
                    sb2.append('/');
                    c10 = 0;
                    String format2 = String.format("%02d", Arrays.copyOf(new Object[]{num2}, 1));
                    Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
                    sb2.append(format2);
                    str4 = sb2.toString();
                } else {
                    j11 = j10;
                    z14 = z16;
                    f11 = f10;
                    c10 = 0;
                    str4 = "";
                }
                objArr[c10] = str4;
                str5 = context3.getString(intValue, objArr);
            }
            textView.setText(str5);
            l9.c.a(this.E, z11, null, null);
            i1.i.c(this.F, str3);
            i1.i.c(this.G, str);
            this.G.setTextColor(i11);
            l9.c.a(this.H, z10, null, null);
        } else {
            j11 = j10;
            z13 = z12;
            drawable3 = drawable;
            drawable4 = drawable2;
            z14 = z16;
            f11 = f10;
        }
        if ((j11 & 48) != 0) {
            if (h1.v.f15074v >= 21) {
                this.M.setElevation(f11);
            }
            l9.c.a(this.I, z14, null, null);
        }
        if ((j11 & 42) != 0) {
            boolean z17 = z13;
            this.M.setFocusable(z17);
            i1.j.b(this.M, this.N, z17);
        }
        if ((j11 & 41) != 0) {
            this.H.setBackground(drawable4);
            this.H.setImageDrawable(drawable3);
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
        boolean z10;
        p9.t tVar = this.J;
        n9.f fVar = this.K;
        if (tVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            tVar.A(fVar);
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

    @Override // i9.a0
    public final void n0(n9.f fVar) {
        this.K = fVar;
        synchronized (this) {
            this.O |= 4;
        }
        o(17);
        f0();
    }

    @Override // i9.a0
    public final void o0(boolean z10) {
        this.L = z10;
        synchronized (this) {
            this.O |= 16;
        }
        o(164);
        f0();
    }

    @Override // i9.a0
    public final void p0(p9.t tVar) {
        this.J = tVar;
        synchronized (this) {
            this.O |= 8;
        }
        o(211);
        f0();
    }
}
