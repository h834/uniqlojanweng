package ep;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimilarProductTableBodyDrawable.kt */
/* loaded from: classes2.dex */
public final class o extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final int f13365a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13366b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Paint f13367c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Paint f13368d;

    public o(@NotNull Context context, int i10, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13365a = i10;
        this.f13366b = i11;
        Paint paint = new Paint(1);
        paint.setColor(j0.a.getColor(context, R.color.tertiary_gray_150));
        paint.setStyle(Paint.Style.STROKE);
        Float valueOf = Float.valueOf(1.0f);
        paint.setStrokeWidth(lj.k.b(valueOf));
        this.f13367c = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(j0.a.getColor(context, R.color.primary_white));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(lj.k.b(valueOf));
        this.f13368d = paint2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NotNull Canvas canvas) {
        boolean z10;
        Paint paint;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        boolean z11 = true;
        int i10 = this.f13365a;
        if (i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (i10 != this.f13366b) {
            z11 = false;
        }
        Paint paint2 = this.f13367c;
        if (z10) {
            canvas.drawLine(0.0f, 0.0f, 0.0f, getBounds().bottom, paint2);
        }
        float f10 = getBounds().right;
        float f11 = getBounds().right;
        float f12 = getBounds().bottom;
        if (!z10 && !z11) {
            paint = this.f13368d;
        } else {
            paint = paint2;
        }
        canvas.drawLine(f10, 0.0f, f11, f12, paint);
        canvas.drawLine(0.0f, getBounds().bottom, getBounds().right, getBounds().bottom, paint2);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
