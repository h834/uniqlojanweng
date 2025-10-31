package ij;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import net.cachapa.expandablelayout.ExpandableLayout;

/* compiled from: CellRecommendStoreHeaderBindingImpl.java */
/* loaded from: classes2.dex */
public final class oe extends ne {
    public static final SparseIntArray J;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.title_border, 3);
        sparseIntArray.put(R.id.items_layout, 4);
        sparseIntArray.put(R.id.content, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oe(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, J);
        h1.x xVar = new h1.x((ViewStub) b02[5]);
        ExpandableLayout expandableLayout = (ExpandableLayout) b02[4];
        TextView textView = (TextView) b02[1];
        ImageView imageView = (ImageView) b02[2];
        this.I = -1L;
        this.C.f15103d = this;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        Context context;
        int i10;
        long j11;
        Resources resources;
        int i11;
        long j12;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        Boolean bool = this.H;
        Boolean bool2 = this.G;
        long j13 = j10 & 5;
        Drawable drawable = null;
        if (j13 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j13 != 0) {
                if (i02) {
                    j12 = 16;
                } else {
                    j12 = 8;
                }
                j10 |= j12;
            }
            if (i02) {
                resources = this.E.getResources();
                i11 = R.string.text_recently_used_store;
            } else {
                resources = this.E.getResources();
                i11 = R.string.text_store_inventory_purhcase_recommend_store;
            }
            str = resources.getString(i11);
        } else {
            str = null;
        }
        long j14 = j10 & 6;
        if (j14 != 0) {
            boolean i03 = h1.v.i0(bool2);
            if (j14 != 0) {
                if (i03) {
                    j11 = 64;
                } else {
                    j11 = 32;
                }
                j10 |= j11;
            }
            if (i03) {
                context = this.F.getContext();
                i10 = R.drawable.ic_baseline_expand_less_24;
            } else {
                context = this.F.getContext();
                i10 = R.drawable.ic_baseline_expand_more_24;
            }
            drawable = j.a.a(context, i10);
        }
        if ((j10 & 5) != 0) {
            i1.i.c(this.E, str);
        }
        if ((j10 & 6) != 0) {
            this.F.setImageDrawable(drawable);
        }
        h1.v vVar = this.C.f15101b;
        if (vVar != null) {
            vVar.D();
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 4L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.ne
    public final void n0(Boolean bool) {
        this.G = bool;
        synchronized (this) {
            this.I |= 2;
        }
        o(73);
        f0();
    }

    @Override // ij.ne
    public final void o0(Boolean bool) {
        this.H = bool;
        synchronized (this) {
            this.I |= 1;
        }
        o(98);
        f0();
    }
}
