package ed;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: AdjustedCornerSize.java */
/* loaded from: classes2.dex */
public final class b implements c {

    /* renamed from: a, reason: collision with root package name */
    public final c f12787a;

    /* renamed from: b, reason: collision with root package name */
    public final float f12788b;

    public b(float f10, @NonNull c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f12787a;
            f10 += ((b) cVar).f12788b;
        }
        this.f12787a = cVar;
        this.f12788b = f10;
    }

    @Override // ed.c
    public final float a(@NonNull RectF rectF) {
        return Math.max(0.0f, this.f12787a.a(rectF) + this.f12788b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f12787a.equals(bVar.f12787a) && this.f12788b == bVar.f12788b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f12787a, Float.valueOf(this.f12788b)});
    }
}
