package ij;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellProductStoreInventoryHeaderItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class md extends ld implements c.a {
    public static final SparseIntArray I;
    public final mj.c F;
    public final mj.c G;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.store_inventory_section_header, 3);
        sparseIntArray.put(R.id.divider, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public md(@NonNull View view, h1.f fVar) {
        super(view, r5, r3, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, I);
        TextView textView = (TextView) b02[1];
        ImageView imageView = (ImageView) b02[2];
        this.H = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new mj.c(this, 1);
        this.G = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        h1.n nVar;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        wl.i1 i1Var = this.E;
        long j11 = 7 & j10;
        if (j11 != 0) {
            if (i1Var != null) {
                nVar = i1Var.f34627w2;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
                if ((j10 & 4) != 0) {
                    TextView textView = this.C;
                    mj.c clickListener = this.F;
                    int i10 = fo.t0.f14230b1;
                    Intrinsics.checkNotNullParameter(textView, "textView");
                    Intrinsics.checkNotNullParameter(clickListener, "clickListener");
                    Context context = textView.getContext();
                    String string = context.getString(R.string.text_order_and_pick_receive_soon_at_store_message_01);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = context.getString(R.string.text_order_and_pick_receive_soon_at_store_link);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String n10 = a0.f.n(new Object[]{string2}, 1, string, "format(...)");
                    fo.s0 s0Var = new fo.s0(clickListener);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n10);
                    int x10 = kotlin.text.r.x(n10, string2, 0, false, 6);
                    int length = string2.length() + x10;
                    if (x10 >= 0) {
                        spannableStringBuilder.setSpan(s0Var, x10, length, 33);
                    }
                    textView.setText(spannableStringBuilder);
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                    this.D.setOnClickListener(this.G);
                }
                if (j11 == 0) {
                    lj.b.w(this.C, z10, null, null);
                    return;
                }
                return;
            }
        }
        z10 = false;
        if ((j10 & 4) != 0) {
        }
        if (j11 == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                wl.i1 i1Var = this.E;
                if (i1Var != null) {
                    z10 = true;
                }
                if (z10) {
                    i1Var.f34598q0.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            return;
        }
        wl.i1 i1Var2 = this.E;
        if (i1Var2 != null) {
            z10 = true;
        }
        if (z10) {
            i1Var2.getClass();
            i1Var2.V.c(new fo.q());
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 1;
        }
        return true;
    }

    @Override // ij.ld
    public final void n0(wl.i1 i1Var) {
        this.E = i1Var;
        synchronized (this) {
            this.H |= 2;
        }
        o(149);
        f0();
    }
}
