package a6;

import android.graphics.PointF;
import java.util.List;
import x5.l;

/* compiled from: AnimatableSplitDimensionPathValue.java */
/* loaded from: classes.dex */
public final class f implements h<PointF, PointF> {

    /* renamed from: a, reason: collision with root package name */
    public final b f324a;

    /* renamed from: b, reason: collision with root package name */
    public final b f325b;

    public f(b bVar, b bVar2) {
        this.f324a = bVar;
        this.f325b = bVar2;
    }

    @Override // a6.h
    public final x5.a<PointF, PointF> b() {
        return new l((x5.c) this.f324a.b(), (x5.c) this.f325b.b());
    }

    @Override // a6.h
    public final List<h6.a<PointF>> i() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // a6.h
    public final boolean k() {
        if (this.f324a.k() && this.f325b.k()) {
            return true;
        }
        return false;
    }
}
