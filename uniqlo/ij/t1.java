package ij;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import kk.a;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellCouponPromotionItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class t1 extends s1 implements c.a {
    public static final SparseIntArray H;

    @NonNull
    public final ConstraintLayout E;
    public final mj.c F;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.imageView2, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t1(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r0[1], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, H);
        this.G = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.E = constraintLayout;
        constraintLayout.setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        a.b bVar;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        wl.i1 i1Var = this.D;
        long j11 = 3 & j10;
        Date date = null;
        if (j11 != 0) {
            if (i1Var != null) {
                bVar = i1Var.f34619u3;
                if (bVar == null) {
                    Intrinsics.k("couponPromotionItem");
                    throw null;
                }
            } else {
                bVar = null;
            }
            if (bVar != null) {
                date = bVar.f21421d;
            }
        }
        if ((j10 & 2) != 0) {
            this.E.setOnClickListener(this.F);
        }
        if (j11 != 0) {
            TextView textView = this.C;
            Intrinsics.checkNotNullParameter(textView, "<this>");
            if (date == null) {
                textView.setText("");
                return;
            }
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd", lj.i.b(context));
            simpleDateFormat.setTimeZone(lj.p0.a());
            String format = simpleDateFormat.format(date);
            String string = textView.getContext().getString(R.string.text_coupon_have_expiration_date);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Intrinsics.c(format);
            textView.setText(kotlin.text.n.n(string, "%s", format));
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
            this.G = 2L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        wl.i1 i1Var = this.D;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            a.b bVar = i1Var.f34619u3;
            if (bVar != null) {
                i1Var.f34614t3.c(bVar.f21418a);
            } else {
                Intrinsics.k("couponPromotionItem");
                throw null;
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.s1
    public final void n0(wl.i1 i1Var) {
        this.D = i1Var;
        synchronized (this) {
            this.G |= 1;
        }
        o(207);
        f0();
    }
}
