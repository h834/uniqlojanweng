package ij;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CellFavoriteSelectionBindingImpl.java */
/* loaded from: classes2.dex */
public final class n2 extends m2 {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.size_list, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n2(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[2], (ImageView) r0[1], (RecyclerView) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, H);
        this.G = -1L;
        this.C.setTag(null);
        ((LinearLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        pk.c cVar = this.F;
        long j11 = j10 & 5;
        if (j11 != 0 && cVar != null) {
            String str3 = cVar.f27552c;
            Context context = this.f15082e.getContext();
            Intrinsics.checkNotNullParameter(context, "context");
            str = a0.f.h(context.getString(R.string.text_color_colon), cVar.f27550a.f27544e);
            str2 = str3;
        } else {
            str = null;
            str2 = null;
        }
        if (j11 != 0) {
            i1.i.c(this.C, str);
            lj.b.l(this.D, str2, false, lj.m0.THUMBNAIL, false, false, null);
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
            this.G = 4L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.m2
    public final void n0(pk.c cVar) {
        this.F = cVar;
        synchronized (this) {
            this.G |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.m2
    public final void o0(pk.k kVar) {
    }
}
