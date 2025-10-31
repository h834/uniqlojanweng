package b6;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ShapeData.java */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f6630a;

    /* renamed from: b, reason: collision with root package name */
    public PointF f6631b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f6632c;

    public l(PointF pointF, boolean z10, List<z5.a> list) {
        this.f6631b = pointF;
        this.f6632c = z10;
        this.f6630a = new ArrayList(list);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShapeData{numCurves=");
        sb2.append(this.f6630a.size());
        sb2.append("closed=");
        return a0.f.l(sb2, this.f6632c, '}');
    }

    public l() {
        this.f6630a = new ArrayList();
    }
}
