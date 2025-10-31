package ij;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellHomeCategoryGroupBindingImpl.java */
/* loaded from: classes2.dex */
public final class s3 extends r3 {
    public static final SparseIntArray F;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.category_group_Layout, 3);
        sparseIntArray.put(R.id.items_layout, 4);
        sparseIntArray.put(R.id.subCategoriesContainer, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s3(@NonNull View view, h1.f fVar) {
        super(fVar, view, r1, r3);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, F);
        ImageView imageView = (ImageView) b02[2];
        TextView textView = (TextView) b02[1];
        this.E = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((LinearLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        Drawable drawable;
        Typeface typeface;
        int i10;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        long j13 = j10 & 5;
        if (j13 != 0) {
            boolean i02 = h1.v.i0(null);
            if (j13 != 0) {
                if (i02) {
                    j11 = j10 | 16;
                    j12 = 64;
                } else {
                    j11 = j10 | 8;
                    j12 = 32;
                }
                j10 = j11 | j12;
            }
            Context context = this.C.getContext();
            if (i02) {
                i10 = R.drawable.ic_accordion_collapse_24;
            } else {
                i10 = R.drawable.ic_accordion_expand_24;
            }
            drawable = j.a.a(context, i10);
            typeface = Typeface.defaultFromStyle(i02 ? 1 : 0);
        } else {
            drawable = null;
            typeface = null;
        }
        long j14 = 6 & j10;
        if ((j10 & 5) != 0) {
            this.C.setImageDrawable(drawable);
            this.D.setTypeface(typeface);
        }
        if (j14 != 0) {
            i1.i.c(this.D, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.E != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.E = 4L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
